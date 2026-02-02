package com.kingdee.eas.custom.businessbills.app;

import org.apache.log4j.Logger;

import icepdf.my;

import javax.ejb.*;
import java.rmi.RemoteException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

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

import com.kingdee.eas.framework.app.CoreBillBaseControllerBean;
import com.kingdee.eas.framework.SystemEnum;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.framework.ObjectBaseCollection;
import java.lang.String;
import java.math.BigDecimal;
import java.math.RoundingMode;

import com.kingdee.eas.framework.CoreBillBaseCollection;
import com.kingdee.eas.base.codingrule.CodingRuleCollection;
import com.kingdee.eas.base.codingrule.CodingRuleFactory;
import com.kingdee.eas.base.codingrule.CodingRuleInfo;
import com.kingdee.eas.base.codingrule.CodingRuleManagerFactory;
import com.kingdee.eas.custom.businessbills.ChangeManageAssEntryCollection;
import com.kingdee.eas.custom.businessbills.ChangeManageAssEntryInfo;
import com.kingdee.eas.custom.businessbills.ChangeManageEntryCollection;
import com.kingdee.eas.custom.businessbills.ChangeManageEntryInfo;
import com.kingdee.eas.custom.businessbills.ChangeManageFactory;
import com.kingdee.eas.custom.businessbills.ChangeManageInfo;
import com.kingdee.eas.custom.businessbills.ChangeManageOtherEntryInfo;
import com.kingdee.eas.custom.businessbills.ContractChangeTypeEnum;
import com.kingdee.eas.custom.businessbills.InterfaceLogInfo;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntry;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCashEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.TenantContractOtherEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractRevCalEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractRevCalEntryInfo;
import com.kingdee.eas.custom.businessbills.changeType;
import com.kingdee.eas.custom.businessbills.interestState;
import com.kingdee.eas.custom.businessbills.tenantStatus;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.custom.businessbills.ChangeManageCollection;
import com.kingdee.eas.custom.util.MyMsg;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class ChangeManageControllerBean extends AbstractChangeManageControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.businessbills.app.ChangeManageControllerBean");
    
    
    
    @Override
    protected IObjectPK _save(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	// TODO Auto-generated method stub
        ChangeManageInfo ci=(ChangeManageInfo)model;
    	
    	if(ci.getNumber()==null||ci.getNumber().equals(""))
    	{
    		
    		
    		CodingRuleCollection codingCollection = CodingRuleFactory.getLocalInstance(ctx).getCodingRuleCollection("where isEnabled='1' and businessObjectID='"+ci.getBOSType().toString()+"'");//编码规则id
    		if(codingCollection.size()>0){
    		String number= CodingRuleManagerFactory.getLocalInstance(ctx).getNumber(ci,codingCollection.get(0));
    		ci.setNumber(number);
    		}
    	}
       
    	IObjectPK pk=super._save(ctx, ci);
    	updateContract(ctx,ci);
    	return pk;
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
    		 
    	 }
    	}
    	else{
    	 if(b==null){
    		 rs=a;
    	
    	 }else{
    		 rs=a.subtract(b);
    		 if(rs.compareTo(BigDecimal.ZERO)==0){
    			
    		 }
    		 else{
    		
    		 }
    	 }	
    		
    	}
    	
    	return rs;
    }
    
    protected void updateContract(Context ctx, ChangeManageInfo ci)throws BOSException{
    	//需要同步更新新合同信息以及生成旧合同备份
    	
    
    	
    	TenantContractInfo toSaveNew =null;
    	IObjectPK oldpk = null;
    	
    	if(!ci.isIsStart()){ //非起租

    	
    	if(ci.getContract()==null){
    		
    		throw new BOSException("该变更单的没有变更源");
    	}
    	
    	String id=ci.getContract().getId().toString();
    	TenantContractCollection tc=TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("select *,entrys.*,AssEntrys.*,AssEntrys.costType.*,OtherEntrys.*,RevCalEntry.*,CashEntry.*  where id='"+id+"'");
    	
    	if(tc.size()<=0){
    		
    		throw new BOSException("该变更单的变更源单，ID:"+id+" 已经不存在");
    	}
    	toSaveNew=tc.get(0) ;
    	
	    TenantContractInfo toSaveOld = (TenantContractInfo)toSaveNew.clone();
    	
    	//先保存备份的旧数据单据，拿到该单ID
    	//清空原有ID
	    //以防ID重复，自己建
	    toSaveOld.setId(BOSUuid.create(toSaveOld.getBOSType()));
	    for(int i=0;i<toSaveOld.getEntrys().size();i++){
	    	toSaveOld.getEntrys().get(i).setId(BOSUuid.create(new TenantContractEntryInfo().getBOSType()));
    	}
    	for(int i=0;i<toSaveOld.getAssEntrys().size();i++){
    		toSaveOld.getAssEntrys().get(i).setId(BOSUuid.create(new TenantContractAssEntryInfo().getBOSType()));   		
    	}
    	for(int i=0;i<toSaveOld.getOtherEntrys().size();i++){
    		toSaveOld.getOtherEntrys().get(i).setId(BOSUuid.create(new TenantContractOtherEntryInfo().getBOSType()));
       	}
    	for(int i=0;i<toSaveOld.getCashEntry().size();i++){
    		toSaveOld.getCashEntry().get(i).setId(BOSUuid.create(new TenantContractCashEntryInfo().getBOSType()));
       	}
    	for(int i=0;i<toSaveOld.getRevCalEntry().size();i++){
    		toSaveOld.getRevCalEntry().get(i).setId(BOSUuid.create(new TenantContractRevCalEntryInfo().getBOSType()));
      	}
    	
       //需要往新数据的旧单据上传的
    	String changeType="";
    	
    	changeType=ci.getDescription();
    	
    	
    	
    	
    	
    	try{
    		toSaveOld.setIsLast(false);
    		oldpk =TenantContractFactory.getLocalInstance(ctx).addnew(toSaveOld);
    	}catch(Exception e){
    		throw new BOSException(" 保存历史记录失败"+MyMsg.beginMark+e.getMessage()+MyMsg.endMark);
    	}
    	
         
    	//开始封装新数据单据，但是ID还是旧单
    	
    	toSaveNew.setCU(ci.getCU());
    	//决定保存新数据单据的时候是否需要重算收入分布
    	if(!ci.isNeedCalIncome())
    	{
    	   toSaveNew.put("needCalIncome",false);	
    	
    	}
     	else{
     	  
    	}
    	
    	if(ci.isIsIncomeEdited()){
           toSaveNew.setIsCalculateIn(true);
    	}
    	else{
    	   toSaveNew.setIsCalculateIn(false);
    	}
    	
    	toSaveNew.setSrcId(oldpk==null?null:oldpk.toString());
    	toSaveNew.setChangeType(changeType);
    	
    	
    	}
    	else{  //起租，不需要保存旧数据备份单，也不需要在提交的toSaveNew中携带srcId与changeType
    		
    		
        	if(ci.getContract()==null){
        		
        		toSaveNew=new TenantContractInfo();
        		toSaveNew.setId(BOSUuid.create(toSaveNew.getBOSType()));
        		toSaveNew.setSourceSys(ci.getSourceSys());
            	toSaveNew.setStatus(tenantStatus.start);//强制指定为起租
            	toSaveNew.setIsLast(true);
            	toSaveNew.setTenBizType(ci.getBizTypeAfter());
            	toSaveNew.setNumber(ci.getOldId());//起租合同编码暂时储存在这个字段里
            	toSaveNew.setInterestState(interestState.start);
        	}
        	else{
        	String id=ci.getContract().getId().toString();
        	TenantContractCollection tc=TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("select *,entrys.*,AssEntrys.*,AssEntrys.costType.*,OtherEntrys.*,RevCalEntry.*,CashEntry.*  where id='"+id+"'");
        	
        	if(tc.size()<=0){
        		
        		throw new BOSException("该变更单的变更源单，ID:"+id+" 已经不存在");
        	}
        	toSaveNew=tc.get(0) ;
        	toSaveNew.setStatus(tenantStatus.start);//强制指定为起租
        	}
    		

    	}
    	
    	
    	toSaveNew.setVersion(ci.getVersionAfter());
    	
    	//凭证关注字段
    	toSaveNew.setBizTypeDisplay(ci.getBizTypeAfter());
    	
    	toSaveNew.setStartDate(ci.getStartDateAfter());
    	
    	toSaveNew.setEndDate(ci.getEndDateAfter());
    	
    	toSaveNew.setEuipment(ci.getEquipmentAfter());
    	
    	toSaveNew.setDeposit(ci.getDepositAfter());
    	
    	toSaveNew.setInitialPayment(ci.getInitialPaymentAfter());
    	
    	toSaveNew.setHirePurchase(ci.getHirePurchaseAfter());
    	
    	toSaveNew.setCharge(ci.getChargeAfter());
    	
    	toSaveNew.setConsult(ci.getConsultAfter());
    	
    	toSaveNew.setRebate(ci.getRebateAfter());
    	
    	toSaveNew.setOtherAmount(ci.getOtherAmountAfter());
    	
    	toSaveNew.setOtherOut(ci.getOtherOutAfter());
    	
    	toSaveNew.setPremiumIn(ci.getInsuranceLesseeAfter());
    	
    	toSaveNew.setPremiumOut(ci.getInsuranceLessorAfter());
    	
    	toSaveNew.setTotalRent(ci.getTotalRentAfter());
    	
    	toSaveNew.setTotalInterest(ci.getTotalInterestAfter());
    	
    	toSaveNew.setTotalInterestNoTax(ci.getNoTaxTotalInterestAfter());
    	
    	//非凭证关注字段
    	
    	toSaveNew.setCompany(ci.getCompany());
    	
    	toSaveNew.setDept(ci.getDepart());
    	
    	toSaveNew.setDepartment(ci.getBizDepart());
    	
    	toSaveNew.setSubDepartment(ci.getSubBizDepart());
    	
    	toSaveNew.setTenant(ci.getTenant());
    	
    	toSaveNew.setTenantStr(ci.getTenantStr());
    	
    	toSaveNew.setNetfinancing(ci.getNetfinancing());
    	
    	toSaveNew.setProjectName(ci.getProjectName());
    	
    	toSaveNew.setPayType(ci.getPeriodType());
    	
    	toSaveNew.setAlsoRentInt(ci.getAlsoRentInt());
    	
    	toSaveNew.setInvType(ci.getInvType());
    	
    	toSaveNew.setAddress(ci.getAddress());
    	
    	toSaveNew.setTaxerTyper(ci.getTaxPayerType());
    	
    	toSaveNew.setTaxCoding(ci.getTaxCoding());
    	
    	toSaveNew.setCardBank(ci.getCardBank());
    	
    	toSaveNew.setOpenBank(ci.getOpenBank());
    	
    	toSaveNew.setTelephone(ci.getTelephone());
    	
    	toSaveNew.setAdjustInterestTime(ci.getAdjustInterestTime());
    	
    	toSaveNew.setAdjustInterestTime_ele(ci.getAdjustInterestTime_ele());
    	
    	toSaveNew.setAdjustInterestWay(ci.getAdjustInterestWay());
    	
    	toSaveNew.setAdjustInterestWay_ele(ci.getAdjustInterestWay_ele());
    	
    	toSaveNew.setInterestRate(ci.getInterestRate());
    	
    	toSaveNew.setInterestRate_ele(ci.getInterestRate_ele());
    	
    	toSaveNew.setIRR(ci.getIRR());
    	
    	toSaveNew.setIRR_ele(ci.getIRR_ele());
    	
    	toSaveNew.setXIRR(ci.getXIRR());
    	
    	toSaveNew.setXIRR_ele(ci.getXIRR_ele());
    	
    	toSaveNew.setDepartStr(ci.getDepartStr());
    	
    	toSaveNew.setBizDepartStr(ci.getBizDepartStr());
    	
    	toSaveNew.setSubBizDepartStr(ci.getSubBizDepartStr());
    	
    	toSaveNew.setIndustryG1(ci.getIndustryG1());
    	
    	toSaveNew.setIndustryG2(ci.getIndustryG2());
    	
    	toSaveNew.setIndustryG3(ci.getIndustryG3());
    	
    	toSaveNew.setIsNotShare(ci.isIsShare());
    	
    	toSaveNew.setEleasingId(ci.getEleasingId());
    	
    	toSaveNew.setIsElectronicInvoice(ci.isIsElectronicInvoice());
    	
    	toSaveNew.setIsImport(ci.isIsImport());
    	
    	toSaveNew.setProject(ci.getProject());
    	
    	toSaveNew.setProjectNumber(ci.getProjectNumber());
    	
    	toSaveNew.setIsXW(ci.isIsXW());
    	
    	toSaveNew.setReceDate(ci.getReceDate());
    	
    	toSaveNew.setInterestState(ci.getInterestState());
    	
    	toSaveNew.setProvince(ci.getProvince());
    	//开始封装分录
    	//租金计划分录，要匹配关联
    	 TenantContractEntryCollection ntec=new TenantContractEntryCollection();
    	 TenantContractEntryCollection tec= toSaveNew.getEntrys();
    	 ChangeManageEntryCollection cc=ci.getEntrys();
    	 for(int i=0;i<cc.size();i++)
    	 {
    		 ChangeManageEntryInfo cei=cc.get(i);
    		 String key=cei.getIssueAfter();//匹配
    		 if(key==null||key.equals("")){
    		    continue;	 
    		 }
    		 else{
    			 TenantContractEntryInfo ntei=new TenantContractEntryInfo();
              for(int j=0;j<tec.size();j++)
              {
                if(key.equals(tec.get(j).getIssue())){
                	ntei=tec.get(j);//匹配到了源单
                	break;
                }          	  
              }
              //
              ntei.setIssue(key);
              ntei.setAppDate(cei.getRentDateAfter());
              ntei.setAppRent(cei.getRentAfter());
              ntei.setAppPrincipal(cei.getPrincipalAfter());
              ntei.setAppInterest(cei.getInterestAfter());
              ntei.setAmountAdj(cei.getAmountAdjAfter());
              ntei.setRatioAdj(cei.getRatioAdjAfter());
              ntei.setTaxRate(cei.getTaxRateInfo());
              ntei.setTaxRateStr(cei.getTaxRateAfter());
              ntei.setNoTaxInterest(cei.getNoTaxInterestAfter());
              
              ntei.setNotRent(getDiff(ntei.getAppRent(), ntei.getRevRent()));
              
              ntei.setEleasingId(cei.getPlanIdAfter());
              
              ntec.add(ntei);
      		 }
       	 }
    	 toSaveNew.getEntrys().clear();
    	 for(int i=0;i<ntec.size();i++){
    		 toSaveNew.getEntrys().add(ntec.get(i));
    	 }
    	
    	
    	//资金计划分录，要关联匹配
    	 TenantContractAssEntryCollection ntaec=new TenantContractAssEntryCollection();
    	 TenantContractAssEntryCollection taec= toSaveNew.getAssEntrys();
    	 ChangeManageAssEntryCollection cac=ci.getAssEntrys();
    	 for(int i=0;i<cac.size();i++)
    	 {
    		 ChangeManageAssEntryInfo caei=cac.get(i);
    		
    		 String key=caei.getCostTypeAfter()==null?null:caei.getCostTypeAfter().getNumber();
    		 String key1=caei.getAppIdAfter()==null?"":caei.getAppIdAfter();
    		 String key2=caei.getPlanIdAfter()==null?"":caei.getPlanIdAfter();
    		 
    		 if(key==null||key.equals("")){
    		    continue;	 
    		 }
    		 else{
    			 TenantContractAssEntryInfo ntaei=new TenantContractAssEntryInfo();
              for(int j=0;j<taec.size();j++)
              {
                   String k1=taec.get(j).getId()==null?"":taec.get(j).getId().toString();
            	   String k2=taec.get(j).getEleasingId()==null?"":taec.get(j).getEleasingId();
            	  if((k1.equals(key1)&&!k1.equals(""))||(k2.equals(key2)&&!k2.equals(""))){
                	ntaei=taec.get(j);//匹配到了源单
                	break;
                }          	  
              }
              //
              ntaei.setCostType(caei.getCostTypeAfter());
              ntaei.setPlanDate(caei.getPlanDateAfter());
              ntaei.setRevObject(caei.getRevObjectAfter());
              ntaei.setPayWay(caei.getPayWayAfter());
              ntaei.setTaxRate(caei.getTaxRateInfoAfter());
              ntaei.setTaxAmount(caei.getAmountAfter());
              ntaei.setNotCancelAmount(getDiff(ntaei.getTaxAmount(), ntaei.getCancelAmount()));
              ntaei.setTaxRateStr(caei.getTaxRateAfter());
              ntaei.setEleasingId(caei.getPlanIdAfter());
             
              ntaei.setSuperId(caei.getSuperIdAfter());
              ntaei.setBeginEnd(caei.getBeginEndAfter());
              ntaec.add(ntaei);
    		 
    		 }
    		 
    		 
    	 }
    	 toSaveNew.getAssEntrys().clear();
    	 for(int i=0;i<ntaec.size();i++){
    		 toSaveNew.getAssEntrys().add(ntaec.get(i));
    	 }
    	 
    	
    	//租金变更记录分录，在保存时会自动重算，这里无需处理
    	//现金流分录，保存时自动重算，无需处理
    	 
    	
    	//收入测算分录，因为没有关联关系，直接清空覆盖
    	 TenantContractRevCalEntryCollection trec= toSaveNew.getRevCalEntry();
    	 trec.clear();
    	 for(int i=0;i<ci.getOtherEntrys().size();i++){
    		 ChangeManageOtherEntryInfo coe=ci.getOtherEntrys().get(i);
    		 TenantContractRevCalEntryInfo trei=new TenantContractRevCalEntryInfo();
    		 trei.setId(BOSUuid.create(trei.getBOSType()));
    		 trei.setPeriod(coe.getPeriod());
    		 trei.setNoTaxInterest(coe.getNoTaxInterest());
    		 trei.setNoTaxHandFee(coe.getNoTaxCharge());
    		 trei.setNoTaxConsultFee(coe.getNoTaxConsult());
    		 trei.setNoTaxAccrualBud(coe.getNoTaxInterestPlan());
    		 
    		 trei.setNoTaxHandFeeBud(coe.getNoTaxChargePlan());
    		 trei.setNoTaxConsultFeeBud(coe.getNoTaxConsultPlan());
    		 
    		 trec.add(trei);
    	 }
    	 
    	
    	IObjectPK newpk = null;	
    	toSaveNew.put(ci.getDescription(),"changeType");
    	try{
    		newpk=	TenantContractFactory.getLocalInstance(ctx).save(toSaveNew);
        	}catch(Exception e){
             throw new BOSException(" 更新合同新数据失败"+MyMsg.beginMark+e.getMessage()+MyMsg.endMark);		
        	}
    	if(ci.isIsStart()){
    		
    		oldpk=newpk;
    	}
    	
    	ci.setOldId(oldpk==null?null:oldpk.toString());
    	ci.setNewId(newpk==null?null:newpk.toString());
    	
    	SelectorItemCollection sc=new SelectorItemCollection();
    	sc.add("oldId");
    	sc.add("newId");
    	if(ci.isIsStart()){
    	ci.setContract(toSaveNew);
    	sc.add("contract");	
    	}
    	
    	
    	try{
    	ChangeManageFactory.getLocalInstance(ctx).updatePartial(ci, sc);
    	}catch(Exception e){
         throw new BOSException(" 更新变更单新旧ID失败"+MyMsg.beginMark+e.getMessage()+MyMsg.endMark);		
    	}
    }
    
    
    
    @Override
    protected IObjectPK _genChangeMange(Context ctx, IObjectValue _tinfo,ContractChangeTypeEnum changeType,String srcId,String logId,boolean needCalIncome) throws BOSException {
    	// TODO Auto-generated method stub
    //通过tinfo生成合同变更差异 ，tinfo中是未保存的新合同信息，tinfo必定有id
    //如果是同起租调用起租变更，tinfo可能不存在ID，tinfo中是未保存合同信息	
     //以防ID重复，分录ID全部自己生成
    	Boolean isStart=false;//默认非起租
    	
    	Boolean isSpecialChange=false;
    	//boolean needCalIncome=true;
    	String adjTaxId=null;
    	String adjInterestId=null;
    	
    	TenantContractInfo ninfo=(TenantContractInfo)_tinfo;
    	
    	String changeTypeStr=null; //专门用于记录外部调用，传入变更类型的情况
        String changeTypeLocal=null; //本单据进行逻辑判断得出的变更类型
           
           //从合同里带出变更类型
           if(ninfo.getChangeType()!=null)
           {
           	changeTypeLocal=ninfo.getChangeType();
           }    
          
           
    	if(changeType==null){
    		
    	}
    	else if(changeType.equals(ContractChangeTypeEnum.start)){
    		isStart=true;
    		changeTypeStr="合同起租";
    	}
    	else if(changeType.equals(ContractChangeTypeEnum.change)){
    		
    	}
    	else if(changeType.equals(ContractChangeTypeEnum.spChange)){
    		isSpecialChange=true;
    	}
           //来自调息单
    	else if(changeType.equals(ContractChangeTypeEnum.interestChange))
         {
            adjInterestId=srcId;  	     
           	changeTypeStr="调息变更";
           }
           //来自调税单
    	else if(changeType.equals(ContractChangeTypeEnum.taxRateChange))
           {
    		adjTaxId=srcId;
           	changeTypeStr="税率变更";
           }
           //手动变更
    	else if(changeType.equals(ContractChangeTypeEnum.rentChange))
           {
           	changeTypeStr="手动变更";
           }
           
    	else if(changeType.equals(ContractChangeTypeEnum.rebateShare)){
           	changeTypeStr="返利分摊";
           }
    	
    		
        /*
        if(ninfo.containsKey("isStart")){  //判断是否起租 
       	   
       	   Object obj=ninfo.get("isStart");
       	   if(obj instanceof Boolean){
       		   isStart=(Boolean)obj;
       	   }
       	}
        if(ninfo.containsKey("isSpecialChange")){  //判断是否特殊变更
        	   
        	   Object obj=ninfo.get("isSpecialChange");
        	   if(obj instanceof Boolean){
        		   isSpecialChange=(Boolean)obj;
        	   }
        }*/
    	
        
        
        
        
        TenantContractInfo oinfo=ninfo;
    	if(!isStart){  //如果是变更，oinfo是原来的合同数据
    	 if(ninfo.getId()==null)
    	{
    		throw new BOSException("变更合同没有ID");
    		
    	}
    	   
    	   TenantContractCollection tc=TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("select *,entrys.*,entrys.taxRate.*,tenBizType.*,AssEntrys.*,AssEntrys.costType.*,AssEntrys.taxRate.* where id='"+ninfo.getId()+"'");
    	 if(tc.size()<=0) 
    	 {
    		 throw new BOSException("变更前合同ID"+ninfo.getId()+"不存在"); 
    	 }
    	 oinfo=tc.get(0);//获取变更前的合同信息
    	 }
    	
    	else{   //如果是起租
       	 if(ninfo.getId()==null)
     	{   //传入id为空，新增直接起租的情况,oinfo和ninfo是同一实体
       		
       		oinfo= ninfo;
     	}
       	 else{  //传入id，eleasing导入或者列表界面起租现有单据时逻辑
     	   TenantContractCollection tc=TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("select *,entrys.*,entrys.taxRate.*,tenBizType.*,bizTypeDisplay.*,AssEntrys.*,AssEntrys.costType.*,AssEntrys.taxRate.* where id='"+ninfo.getId()+"'");
     	 if(tc.size()<=0) 
     	 {
     		 throw new BOSException("起租合同ID"+ninfo.getId()+"不存在"); 
     	 }
     	 oinfo=tc.get(0);//获取起租前的合同信息	 //理论上和ninfo应该一致，但是eleasing传入有可能差异
       	 }	
    	}
	
    	
    	
    	//开始封装 变更单
    	ChangeManageInfo ci=new ChangeManageInfo();
    	ci.setId(BOSUuid.create(ci.getBOSType()));
    	Date bizDate=new Date();
    	//ci.setBizDate(bizDate);
    	
    	ci.setCU(oinfo.getCU());
    	ci.setLogId(logId);

    	
    	//凭证关注字段
    	if(isStart){  //起租，可能没有id
    	ci.setOldId(oinfo.getNumber());
    	if(oinfo.getId()==null){
    	ci.setContract(null);	
    	}
    	else{
    	ci.setContract(oinfo);
    	}
    	
    	ci.setBizDate(bizDate);	
    	}
    	else{
    	ci.setContract(oinfo);  	
    	ci.setBizDate(ninfo.getChangeDate());
    	}
    	
        ci.setIsStart(isStart);
        ci.setNeedCalIncome(needCalIncome);
      	ci.setAdjInterestId(adjInterestId);
        ci.setAdjTaxId(adjTaxId);
        
    	ci.setVersionBefore(oinfo.getVersion()==null?BigDecimal.ONE:oinfo.getVersion());
    	if(!isStart){
    	ci.setVersionAfter(oinfo.getVersion()==null?BigDecimal.ONE:oinfo.getVersion().add(new BigDecimal(0.1)));
    	}
    	else{
    	ci.setVersionAfter(oinfo.getVersion()==null?BigDecimal.ONE:oinfo.getVersion());	 //起租不更新版本号
    	}
    	
        ci.setBizTypeBefore(oinfo.getBizTypeDisplay()==null?"":oinfo.getBizTypeDisplay().getName());
        ci.setBizTypeAfter(ninfo.getBizTypeDisplay());
        
        ci.setStartDateBefore(oinfo.getStartDate());
        ci.setStartDateAfter(ninfo.getStartDate());
        
        ci.setEndDateBefore(oinfo.getEndDate());
        ci.setEndDateAfter(ninfo.getEndDate());
       	
        //设备款
    	ci.setEquipmentBefore(oinfo.getEuipment());
    	ci.setEquipmentAfter(ninfo.getEuipment());
    	ci.setEquipment(getDiff(ninfo.getEuipment(),oinfo.getEuipment()));
    	
        //保证金
    	ci.setDepositBefore(oinfo.getDeposit());
    	ci.setDepositAfter(ninfo.getDeposit());
    	ci.setDeposit(getDiff(ninfo.getDeposit(),oinfo.getDeposit()));
    	
    	//首付款
    	ci.setInitialPaymentBefore(oinfo.getInitialPayment());
    	ci.setInitialPaymentAfter(ninfo.getInitialPayment());
    	ci.setInitialPayment(getDiff(ninfo.getInitialPayment(),oinfo.getInitialPayment()));
    	
    	//留购价
    	ci.setHirePurchaseBefore(oinfo.getHirePurchase());
    	ci.setHirePurchaseAfter(ninfo.getHirePurchase());
    	ci.setHirePurchase(getDiff(ninfo.getHirePurchase(),oinfo.getHirePurchase()));
    	
    	//手续费
    	ci.setChargeBefore(oinfo.getCharge());
    	ci.setChargeAfter(ninfo.getCharge());
    	ci.setCharge(getDiff(ninfo.getCharge(),oinfo.getCharge()));
    	
    	//咨询费
    	ci.setConsultBefore(oinfo.getConsult());
    	ci.setConsultAfter(ninfo.getConsult());
    	ci.setConsult(getDiff(ninfo.getConsult(),oinfo.getConsult()));
    	
    	//返利收入
    	ci.setRebateBefore(oinfo.getRebate());
    	ci.setRebateAfter(ninfo.getRebate());
    	ci.setRebate(getDiff(ninfo.getRebate(),oinfo.getRebate()));
    	
    	//其他收入
    	ci.setOtherAmountBefore(oinfo.getOtherAmount());
    	ci.setOtherAmountAfter(ninfo.getOtherAmount());
    	ci.setOtherAmount(getDiff(ninfo.getOtherAmount(),oinfo.getOtherAmount()));
    	
    	//其他支出
    	ci.setOtherOutBefore(oinfo.getOtherOut());
    	ci.setOtherOutAfter(ninfo.getOtherOut());
    	ci.setOtherOut(getDiff(ninfo.getOtherOut(),oinfo.getOtherOut()));
    	
    	//保险费收入
    	ci.setInsuranceLesseeBefore(oinfo.getPremiumIn());
    	ci.setInsuranceLesseeAfter(ninfo.getPremiumIn());
    	ci.setInsuranceLessee(getDiff(ninfo.getPremiumIn(),oinfo.getPremiumIn()));
    	
    	//保险费支出
    	ci.setInsuranceLessorBefore(oinfo.getPremiumOut());
    	ci.setInsuranceLessorAfter(ninfo.getPremiumOut());
    	ci.setInsuranceLessor(getDiff(ninfo.getPremiumOut(),oinfo.getPremiumOut()));
    	
  
        
    	ci.setTotalRentBefore(oinfo.getTotalRent());
    	ci.setTotalInterestBefore(oinfo.getTotalInterest());
    	ci.setNoTaxTotalRentBefore(oinfo.getTotalInterestNoTax());
        
        
    	
    	
    	//非凭证关注字段
    	ci.setCompany(ninfo.getCompany());
    	
    	ci.setDepart(ninfo.getDept());//弃用字段
    	
    	ci.setDepartStr(ninfo.getDepartStr());
    	
    	ci.setTenant(ninfo.getTenant());
    	
    	ci.setTenantStr(ninfo.getTenantStr());
    	
    	ci.setNetfinancing(ninfo.getNetfinancing());
    	
    	ci.setBizDepart(ninfo.getDepartment());//弃用字段
    	
    	ci.setBizDepartStr(ninfo.getBizDepartStr());
    	
    	ci.setSubBizDepart(ninfo.getSubDepartment());//弃用字段
        
        ci.setSubBizDepartStr(ninfo.getSubBizDepartStr());
    	
    	ci.setProjectName(ninfo.getProjectName());
        
        
        ci.setPeriodType(ninfo.getPayType());
        
        ci.setAlsoRentInt(ninfo.getAlsoRentInt());
        
        ci.setInvType(ninfo.getInvType());
        
        ci.setAddress(ninfo.getAddress());
        
        ci.setTaxPayerType(ninfo.getTaxerTyper());
        
        ci.setTaxCoding(ninfo.getTaxCoding());
        
        ci.setTelephone(ninfo.getTelephone());
        
        ci.setCardBank(ninfo.getCardBank());
        
        ci.setOpenBank(ninfo.getOpenBank());
        
        ci.setSourceSys(ninfo.getSourceSys());
        
        ci.setAdjustInterestTime(ninfo.getAdjustInterestTime());
        ci.setAdjustInterestTime_ele(ninfo.getAdjustInterestTime_ele());
        
        ci.setAdjustInterestWay(ninfo.getAdjustInterestWay());
        ci.setAdjustInterestWay_ele(ninfo.getAdjustInterestWay_ele());
        
        ci.setInterestRate(ninfo.getInterestRate());
        ci.setInterestRate_ele(ninfo.getInterestRate_ele());
        
        ci.setIRR(ninfo.getIRR());
        ci.setIRR_ele(ninfo.getIRR_ele());
        
        ci.setXIRR(ninfo.getXIRR());
        ci.setXIRR_ele(ninfo.getXIRR_ele());
        
        ci.setIndustryG1(ninfo.getIndustryG1());
        ci.setIndustryG2(ninfo.getIndustryG2());
        ci.setIndustryG3(ninfo.getIndustryG3());
        
        ci.setIsShare(ninfo.isIsNotShare());
        ci.setIsIncomeEdited(ninfo.isIsCalculateIn());
        
        ci.setIsElectronicInvoice(ninfo.isIsElectronicInvoice());
        ci.setEleasingId(ninfo.getEleasingId());
        ci.setIsImport(ninfo.isIsImport());
        ci.setProjectNumber(ninfo.getProjectNumber());
        ci.setProject(ninfo.getProject());
        
        ci.setIsXW(ninfo.isIsXW());
        
        ci.setReceDate(ninfo.getReceDate());
        
        ci.setProvince(ninfo.getProvince());
        //计息状态
        ci.setInterestState(ninfo.getInterestState());
       
        boolean hasRentChange=false;//判断是否有租金的变化：金额的变化，租金，本金，利息，日期的变化，租金日
        boolean hasVoucherChange=false;//判断是否有需要记录凭证的变化，凭证关注字段变化，租金序列和资金序列的变化
        
     
 
 
        //表头封装完毕
        
        
        //开始封装分录
        BigDecimal totalRent=BigDecimal.ZERO;
        BigDecimal totalInterest=BigDecimal.ZERO;
        BigDecimal totalInterestNoTax=BigDecimal.ZERO;
        
        
        //租金序列分录开始
        ci.getEntrys().clear();
      
		TenantContractEntryCollection newEc=ninfo.getEntrys();
		TenantContractEntryCollection oldEc=oinfo.getEntrys();
          
		List<TenantContractEntryInfo> oldList=new ArrayList<TenantContractEntryInfo>();
		List<TenantContractEntryInfo> newList=new ArrayList<TenantContractEntryInfo>();
		for(int i=0;i<oldEc.size();i++)
		{
			oldList.add(oldEc.get(i));
		}
		for(int i=0;i<newEc.size();i++)
		{
			newList.add(newEc.get(i));
		}
		//先处理旧租金明细
		for(int i=0;i<oldList.size();i++)
		{
			ChangeManageEntryInfo ce=new ChangeManageEntryInfo();
			ce.setId(BOSUuid.create(ce.getBOSType()));
			
			TenantContractEntryInfo  oldEntry=oldList.get(i);
			String key=oldEntry.getIssue(); //期次作为严格的匹配依据
			int index=-1;
			for(int j=0;j<newList.size();j++){ //循环匹配
				if(key.equals(newList.get(j).getIssue())){
					index=j;break;
				}
			}
			if(index==-1) //未匹配行，删去的租金明细
			{
				hasRentChange=true;//如果出现不能匹配的行，必定有租金变化
				hasVoucherChange=true;
				ce.setRentBefore(oldList.get(i).getAppRent());
			
				ce.setPrincipalBefore(oldList.get(i).getAppPrincipal());
				
				ce.setInterestBefore(oldList.get(i).getAppInterest());
				
				ce.setIssueBefore(oldList.get(i).getIssue());
				
				ce.setRentDateBefore(oldList.get(i).getAppDate());
		
				ce.setPlanIdBefore(oldList.get(i).getEleasingId());
				
				ce.setAmountAdjBefore(oldList.get(i).getAmountAdj());
				
				ce.setRatioAdjBefore(oldList.get(i).getRatioAdj());
				
				//if(oldList.get(i).getTaxRate()==null){
				//	throw new BOSException("第"+oldList.get(i).getIssue()==null?"":oldList.get(i).getIssue()+"期租金没有填写税率");
				//}
				//BigDecimal rate=oldList.get(i).getTaxRate().getTax();
				BigDecimal rate=oldList.get(i).getTaxRateStr();
				
				ce.setTaxRate(rate);
				ce.setTaxRateInfo(oldList.get(i).getTaxRate());
				if(rate==null||rate.compareTo(BigDecimal.ZERO)<0)
				{
					throw new BOSException("第"+oldList.get(i).getIssue()==null?"":oldList.get(i).getIssue()+"期租金税率无效");
				}
				BigDecimal noTaxInterest=oldList.get(i).getAppInterest()==null?BigDecimal.ZERO:oldList.get(i).getAppInterest().multiply(new BigDecimal(100)).divide(new BigDecimal(100).add(rate),2,RoundingMode.HALF_EVEN);
				
				ce.setNoTaxInterestBefore(noTaxInterest);
				
				ce.setRevAmount(oldList.get(i).getRevRent());
				ce.setPutPayAmount(oldList.get(i).getPutPayAmount());
				ce.setMarginAmount(oldList.get(i).getMarginAmount());
				ce.setParent(ci);

				
			}
			else{   //匹配上的租金明细
				
	
				
				ce.setRentAfter(newList.get(index).getAppRent());
				ce.setRentBefore(oldList.get(i).getAppRent());
				if(ce.getRentAfter().setScale(2,RoundingMode.HALF_EVEN).compareTo(ce.getRentBefore().setScale(2,RoundingMode.HALF_EVEN))!=0){
					hasRentChange=true;
					hasVoucherChange=true;
				}
				
				ce.setPrincipalAfter(newList.get(index).getAppPrincipal());
				ce.setPrincipalBefore(oldList.get(i).getAppPrincipal());
				
				if(ce.getPrincipalAfter().setScale(2,RoundingMode.HALF_EVEN).compareTo(ce.getPrincipalBefore().setScale(2,RoundingMode.HALF_EVEN))!=0){
					hasRentChange=true;
					hasVoucherChange=true;
				}
				ce.setInterestAfter(newList.get(index).getAppInterest());
				ce.setInterestBefore(oldList.get(i).getAppInterest());
				
				if(ce.getInterestAfter().setScale(2,RoundingMode.HALF_EVEN).compareTo(ce.getInterestBefore().setScale(2,RoundingMode.HALF_EVEN))!=0){
					hasRentChange=true;
					hasVoucherChange=true;
				}
				
				ce.setIssueAfter(newList.get(index).getIssue());
				ce.setIssueBefore(oldList.get(i).getIssue());
				ce.setRentDateAfter(newList.get(index).getAppDate());
				ce.setRentDateBefore(oldList.get(i).getAppDate());
				
				if(ce.getRentDateAfter()==null||ce.getRentDateBefore()==null){
					hasRentChange=true;
					hasVoucherChange=true;
				}
				else{
				if(ce.getRentDateAfter().compareTo(ce.getRentDateBefore())!=0){
					hasRentChange=true;
					hasVoucherChange=true;
				}
				}
				
				ce.setPlanIdBefore(oldList.get(i).getEleasingId());
				ce.setPlanIdAfter(newList.get(index).getEleasingId());
				
				ce.setAmountAdjBefore(oldList.get(i).getAmountAdj());
				ce.setAmountAdjAfter(newList.get(index).getAmountAdj());
				ce.setRatioAdjBefore(oldList.get(i).getRatioAdj());
				ce.setRatioAdjAfter(newList.get(index).getRatioAdj());
				
				//if(oldList.get(i).getTaxRate()==null){
				//	throw new BOSException("第"+oldList.get(i).getIssue()==null?"":oldList.get(i).getIssue()+"期租金没有填写税率");
				//}
				//BigDecimal rateBefore=oldList.get(i).getTaxRate().getTax();
				BigDecimal rateBefore=oldList.get(i).getTaxRateStr();
        		ce.setTaxRate(rateBefore);
				//ce.setTaxRateInfo(oldList.get(i).getTaxRate());
				
				if(rateBefore==null||rateBefore.compareTo(BigDecimal.ZERO)<0)
				{
					throw new BOSException("第"+oldList.get(i).getIssue()==null?"":oldList.get(i).getIssue()+"期租金税率无效");
				}
				BigDecimal noTaxInterest=oldList.get(i).getAppInterest()==null?BigDecimal.ZERO:oldList.get(i).getAppInterest().multiply(new BigDecimal(100)).divide(new BigDecimal(100).add(rateBefore),2,RoundingMode.HALF_EVEN);
                ce.setNoTaxInterestBefore(noTaxInterest);
                
                // BigDecimal rateAfter=newList.get(index).getTaxRate().getTax();
                BigDecimal rateAfter=newList.get(index).getTaxRateStr();
                
        		//ce.setTaxRate(rate);
				ce.setTaxRateInfo(newList.get(index).getTaxRate());
				
				if(rateAfter==null||rateAfter.compareTo(BigDecimal.ZERO)<0)
				{
					throw new BOSException("第"+newList.get(index).getIssue()==null?"":newList.get(index).getIssue()+"期租金税率无效");
				}
				
				noTaxInterest=newList.get(index).getAppInterest()==null?BigDecimal.ZERO:newList.get(index).getAppInterest().multiply(new BigDecimal(100)).divide(new BigDecimal(100).add(rateAfter),2,RoundingMode.HALF_EVEN);
                ce.setNoTaxInterestAfter(noTaxInterest);
                ce.setTaxRateAfter(rateAfter);
                
                totalRent=totalRent.add(ce.getRentAfter()==null?BigDecimal.ZERO:ce.getRentAfter());
                totalInterest=totalInterest.add(ce.getInterestAfter()==null?BigDecimal.ZERO:ce.getInterestAfter());
                totalInterestNoTax=totalInterestNoTax.add(ce.getNoTaxInterestAfter()==null?BigDecimal.ZERO:ce.getNoTaxInterestAfter());
                
                if((ce.getTaxRateAfter()==null?BigDecimal.ZERO:ce.getTaxRateAfter()).compareTo(ce.getTaxRate()==null?BigDecimal.ZERO:ce.getTaxRate())!=0){
                	hasVoucherChange=true;
                }
                
                ce.setRevAmount(oldList.get(i).getRevRent());
                ce.setPutPayAmount(oldList.get(i).getPutPayAmount());
                ce.setMarginAmount(oldList.get(i).getMarginAmount());
                ce.setParent(ci);
    			newList.remove(index);
				
			 
			}
			
			
			ci.getEntrys().add(ce);
		}
		//如果新租金明细还有未被匹配的，则为新增明细
		if(newList.size()>0){
			for(int i=0;i<newList.size();i++)
			{
				hasRentChange=true;//如果出现不能匹配的行，必定有租金变化
				hasVoucherChange=true;
				ChangeManageEntryInfo ce=new ChangeManageEntryInfo();
				ce.setId(BOSUuid.create(ce.getBOSType()));
				
				ce.setRentAfter(newList.get(i).getAppRent());
				
				ce.setPrincipalAfter(newList.get(i).getAppPrincipal());
			
				ce.setInterestAfter(newList.get(i).getAppInterest());
			
				ce.setIssueAfter(newList.get(i).getIssue());;
				ce.setRentDateAfter(newList.get(i).getAppDate());
	
				
				ce.setPlanIdAfter(newList.get(i).getEleasingId());
				
				//BigDecimal rate=newList.get(i).getTaxRate().getTax();
				BigDecimal rate=newList.get(i).getTaxRateStr();
				
				//if(rate==null){
				//	throw new BOSException("第"+newList.get(i).getIssue()==null?"":newList.get(i).getIssue()+"期租金没有填写税率");
				//}
	
				if(rate==null||rate.compareTo(BigDecimal.ZERO)<0)
				{
					throw new BOSException("第"+newList.get(i).getIssue()==null?"":newList.get(i).getIssue()+"期租金税率无效");
				}
				//ce.setTaxRate(BigDecimal.ZERO);
				ce.setTaxRateAfter(rate);
				ce.setTaxRateInfo(newList.get(i).getTaxRate());
				
				BigDecimal noTaxInterest=newList.get(i).getAppInterest()==null?BigDecimal.ZERO:newList.get(i).getAppInterest().multiply(new BigDecimal(100)).divide(new BigDecimal(100).add(rate),2,RoundingMode.HALF_EVEN);
				
				ce.setNoTaxInterestAfter(noTaxInterest);
				
				ce.setAmountAdjAfter(newList.get(i).getAmountAdj());
				ce.setRatioAdjAfter(newList.get(i).getRatioAdj());
				
				ce.setRevAmount(newList.get(i).getRevRent());
				ce.setPutPayAmount(newList.get(i).getPutPayAmount());
				ce.setMarginAmount(newList.get(i).getMarginAmount());
				
				ce.setParent(ci);
                totalRent=totalRent.add(ce.getRentAfter()==null?BigDecimal.ZERO:ce.getRentAfter());
                totalInterest=totalInterest.add(ce.getInterestAfter()==null?BigDecimal.ZERO:ce.getInterestAfter());
                totalInterestNoTax=totalInterestNoTax.add(ce.getNoTaxInterestAfter()==null?BigDecimal.ZERO:ce.getNoTaxInterestAfter());

				ci.getEntrys().add(ce);
			}
			
		}
		//租金序列分录结束
        
		
		//处理表头的租金几个合计值
		ci.setTotalRentAfter(totalRent);
		ci.setTotalInterestAfter(totalInterest);
		ci.setNoTaxTotalInterestAfter(totalInterestNoTax);
		
		ci.setTotalRent(getDiff(ci.getTotalRentAfter(), ci.getTotalRentBefore()));
		ci.setTotalInterest(getDiff(ci.getTotalInterestAfter(), ci.getTotalInterestBefore()));
    	ci.setNoTaxTotalInterest(getDiff(ci.getNoTaxTotalInterestAfter(), ci.getNoTaxTotalRentBefore()));
	     
        
        //资金计划分录开始
        ci.getAssEntrys().clear();
        
		TenantContractAssEntryCollection newAc=ninfo.getAssEntrys();
		TenantContractAssEntryCollection oldAc=oinfo.getAssEntrys();
          
		List<TenantContractAssEntryInfo> oldAssList=new ArrayList<TenantContractAssEntryInfo>();
		List<TenantContractAssEntryInfo> newAssList=new ArrayList<TenantContractAssEntryInfo>();
		for(int i=0;i<oldAc.size();i++)
		{
			oldAssList.add(oldAc.get(i));
		}
		for(int i=0;i<newAc.size();i++)
		{
			newAssList.add(newAc.get(i));
		}
		//先处理旧资金计划
		
		
		for(int i=0;i<oldAssList.size();i++)
		{
			ChangeManageAssEntryInfo cae=new ChangeManageAssEntryInfo();
			cae.setId(BOSUuid.create(cae.getBOSType()));
			
			TenantContractAssEntryInfo  oldAssEntry=oldAssList.get(i);
			String key1=oldAssEntry.getId()==null?"":oldAssEntry.getId().toString();
			String key2=oldAssEntry.getEleasingId()==null?"":oldAssEntry.getEleasingId();
			int index=-1;
			for(int j=0;j<newAssList.size();j++){ //循环匹配
				String k1=newAssList.get(j).getId()==null?"":newAssList.get(j).getId().toString();
				String k2=newAssList.get(j).getEleasingId()==null?"":newAssList.get(j).getEleasingId();
			
				if((k1.equals(key1)&&!k1.equals(""))||(k2.equals(key2)&&!k2.equals("")))
				{
				index=j;break;
				}
			}
			if(index==-1) //未匹配行，删去的资金明细
			{
				hasVoucherChange=true;
				cae.setCostTypeBefore(oldAssEntry.getCostType());
				cae.setPlanIdBefore(oldAssEntry.getEleasingId());
				cae.setAppIdBefore(oldAssEntry.getId()==null?"":oldAssEntry.getId().toString());
				cae.setAmountBefore(oldAssEntry.getTaxAmount());
				cae.setPlanDateBefore(oldAssEntry.getPlanDate());
				cae.setRevObjectBefore(oldAssEntry.getRevObject());
				cae.setPayWayBefore(oldAssEntry.getPayWay());
			    cae.setTaxRateInfoBefore(oldAssEntry.getTaxRate());
			    //cae.setTaxRateBefore(oldAssEntry.getTaxRate()==null?BigDecimal.ZERO:oldAssEntry.getTaxRate().getTax());
			    cae.setTaxRateBefore(oldAssEntry.getTaxRateStr());
			    
			    cae.setSuperIdBefore(oldAssEntry.getSuperId());
			    cae.setBeginEndBefore(oldAssEntry.getBeginEnd());
			    cae.setRevAmount(oldAssEntry.getCancelAmount());
	            cae.setPutPayAmount(oldAssEntry.getPutPayAmount());
	            cae.setMarginAmount(oldAssEntry.getMarginAmount());
			    cae.setRevDate(oldAssEntry.getActualDate());
			    cae.setIsPre(oldAssEntry.isIsPre());
				cae.setParent(ci);

				
			}
			else{   //匹配上的资金明细
				TenantContractAssEntryInfo  newAssEntry=newAssList.get(index);
				cae.setCostTypeBefore(oldAssEntry.getCostType());
				cae.setPlanIdBefore(oldAssEntry.getEleasingId());
				cae.setAppIdBefore(oldAssEntry.getId()==null?"":oldAssEntry.getId().toString());
				cae.setAmountBefore(oldAssEntry.getTaxAmount());
				
				cae.setPlanDateBefore(oldAssEntry.getPlanDate());
				cae.setRevObjectBefore(oldAssEntry.getRevObject());
				cae.setPayWayBefore(oldAssEntry.getPayWay());
			    cae.setTaxRateInfoBefore(oldAssEntry.getTaxRate());
			    //cae.setTaxRateBefore(oldAssEntry.getTaxRate()==null?BigDecimal.ZERO:oldAssEntry.getTaxRate().getTax());
			    cae.setTaxRateBefore(oldAssEntry.getTaxRateStr());
			    
			    cae.setRevAmount(oldAssEntry.getCancelAmount());
	            cae.setPutPayAmount(oldAssEntry.getPutPayAmount());
	            cae.setMarginAmount(oldAssEntry.getMarginAmount());
			    cae.setRevDate(oldAssEntry.getActualDate());
			    cae.setCostTypeAfter(newAssEntry.getCostType());
				cae.setPlanIdAfter(newAssEntry.getEleasingId());
				cae.setAppIdAfter(newAssEntry.getId()==null?"":newAssEntry.getId().toString());
				cae.setAmountAfter(newAssEntry.getTaxAmount());
				
				cae.setPlanDateAfter(newAssEntry.getPlanDate());
				cae.setRevObjectAfter(newAssEntry.getRevObject());
				cae.setPayWayAfter(newAssEntry.getPayWay());
			    cae.setTaxRateInfoAfter(newAssEntry.getTaxRate());
			    //cae.setTaxRateAfter(newAssEntry.getTaxRate()==null?BigDecimal.ZERO:newAssEntry.getTaxRate().getTax());
			    cae.setTaxRateAfter(newAssEntry.getTaxRateStr());
	            cae.setIsPre(newAssEntry.isIsPre());
	            if(cae.getAmountAfter().setScale(2,RoundingMode.HALF_EVEN).compareTo(cae.getAmountBefore().setScale(2,RoundingMode.HALF_EVEN))!=0){
	            	hasVoucherChange=true;
	            }	
	            
				if(cae.getPlanDateAfter()==null||cae.getPlanDateBefore()==null){
				
					hasVoucherChange=true;
				}
				else{
				if(cae.getPlanDateAfter().compareTo(cae.getPlanDateBefore())!=0){
			
					hasVoucherChange=true;
				}
				}
			    
				
				cae.setSuperIdAfter(newAssEntry.getSuperId());
				cae.setSuperIdBefore(oldAssEntry.getSuperId());
                cae.setBeginEndAfter(newAssEntry.getBeginEnd());
				cae.setBeginEndBefore(oldAssEntry.getBeginEnd());
    			newAssList.remove(index);
				
			 
			}
			
			
			ci.getAssEntrys().add(cae);
		}
		//如果新资金明细还有未被匹配的，则为新增明细
		if(newAssList.size()>0){
			for(int i=0;i<newAssList.size();i++)
			{
				hasVoucherChange=true;
				ChangeManageAssEntryInfo cae=new ChangeManageAssEntryInfo();
				cae.setId(BOSUuid.create(cae.getBOSType()));
				
				TenantContractAssEntryInfo  newAssEntry=newAssList.get(i);

				
				
				 
				  cae.setCostTypeAfter(newAssEntry.getCostType());
					cae.setPlanIdAfter(newAssEntry.getEleasingId());
					cae.setAppIdAfter(newAssEntry.getId()==null?"":newAssEntry.getId().toString());
					cae.setAmountAfter(newAssEntry.getTaxAmount());
					
					cae.setPlanDateAfter(newAssEntry.getPlanDate());
					cae.setRevObjectAfter(newAssEntry.getRevObject());
					cae.setPayWayAfter(newAssEntry.getPayWay());
				    cae.setTaxRateInfoAfter(newAssEntry.getTaxRate());
				    //cae.setTaxRateAfter(newAssEntry.getTaxRate()==null?BigDecimal.ZERO:newAssEntry.getTaxRate().getTax());
				    cae.setTaxRateAfter(newAssEntry.getTaxRateStr());
				    cae.setRevAmount(newAssEntry.getActualAmount());
		            cae.setPutPayAmount(newAssEntry.getPutPayAmount());
		            cae.setMarginAmount(newAssEntry.getMarginAmount());
				    cae.setRevDate(newAssEntry.getActualDate());
				    cae.setSuperIdAfter(newAssEntry.getSuperId());
				    cae.setBeginEndAfter(newAssEntry.getBeginEnd());
				    cae.setIsPre(newAssEntry.isIsPre());
				    cae.setParent(ci);
				   

				ci.getAssEntrys().add(cae);
			}
			
		}
		

		//资金计划封装完毕
        
        //收入测算分录开始
        ci.getOtherEntrys().clear();
        
		TenantContractRevCalEntryCollection newRc=ninfo.getRevCalEntry();
		for(int i=0;i<newRc.size();i++)
		{
			ChangeManageOtherEntryInfo coe=new ChangeManageOtherEntryInfo();
			coe.setId(BOSUuid.create(coe.getBOSType()));
			
			coe.setPeriod(newRc.get(i).getPeriod());
			
			coe.setNoTaxInterest(newRc.get(i).getNoTaxInterest());
			
			coe.setNoTaxCharge(newRc.get(i).getNoTaxHandFee());
			
			coe.setNoTaxConsult(newRc.get(i).getNoTaxConsultFee());
			
			coe.setNoTaxInterestPlan(newRc.get(i).getNoTaxAccrualBud());
			
			coe.setNoTaxChargePlan(newRc.get(i).getNoTaxHandFeeBud());
			
			coe.setNoTaxConsultPlan(newRc.get(i).getNoTaxConsultFeeBud());
			
			coe.setParent(ci);
			
			ci.getOtherEntrys().add(coe);
			
		}
		
		
		
        IObjectPK pk=null;
    	
        
        
        //重新根据逻辑判定得出正确的变更类型
        if(hasRentChange){
        	
        	changeTypeLocal="租金变更";	
        }
        else{
        	if(hasVoucherChange){
        	changeTypeLocal="资金变更";	
        	}else{
        	changeTypeLocal="其他变更";
        	}
        }
        
        //如果外部传入变更类型，强行指定为外部传入的变更，否则使用本身判定出来的变更类型
        if(changeTypeStr!=null)
        { 
        ci.setDescription(changeTypeStr);
        }
        else{
        ci.setDescription(changeTypeLocal);	
        }
        
        if(isSpecialChange){//如果传入特殊变更，无条件指定为特殊变更
        	 ci.setDescription("手工变更");
        }
    	Boolean haveRebateAllocation=ci.isIsShare();	// 是否有返利分摊
        boolean isOtherChanges=false;//判断是否是其他变更
        if("其他变更".equals(changeTypeLocal)&& !"返利分摊".equals(changeTypeStr)){
    		isOtherChanges=true;
    	}
        
    	if(isOtherChanges && haveRebateAllocation){
    		// 已经做过返利分摊的合同，不能还原咨询费和返利收入，需要保持返利分摊后状态
        	//咨询费
        	ci.setConsultBefore(oinfo.getConsult());
        	ci.setConsultAfter(oinfo.getConsult());
        	ci.setConsult(getDiff(oinfo.getConsult(),oinfo.getConsult()));
        	System.out.println(oinfo.getConsult());
        	System.out.println(ninfo.getConsult());

        	//返利收入
        	ci.setRebateBefore(oinfo.getRebate());
        	ci.setRebateAfter(oinfo.getRebate());
        	ci.setRebate(getDiff(oinfo.getRebate(),oinfo.getRebate()));
    	}
        
        try{
        	pk= ChangeManageFactory.getLocalInstance(ctx).save(ci);
        }catch(Exception e){
        	if(isStart){
        		throw new BOSException("保存合同起租单失败"+e.getMessage());	
        	}
        	else{
        	throw new BOSException("保存合同变更单失败"+e.getMessage());
        	}
        }
    	return pk;
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}