package com.kingdee.eas.custom.businessbills;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.kingdee.bos.Context;
import com.kingdee.eas.basedata.master.cssp.CustomerInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitCollection;
import com.kingdee.eas.basedata.org.CompanyOrgUnitFactory;
import com.kingdee.eas.custom.basedata.TenBizTypeCollection;
import com.kingdee.eas.custom.basedata.TenBizTypeFactory;
import com.kingdee.eas.custom.util.EleasingFacadeUtil;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.jdbc.rowset.IRowSet;
//服务端调用
public class ContractInitUtil {

	
	public void importContract(Context ctx)throws Exception{
			
		 IRowSet rs = DbUtil.executeQuery(ctx, "select * from t_init_Contract order by 业务合同编号");
		int contractRow=0;
		int rentRow=0;
		
		while(rs.next()){
	   rentRow=0;
		String companyStr=rs.getString("公司简称");
		String statusStr=rs.getString("业务状态");
		String billnoStr=rs.getString("业务合同编号");
		String tenantStr=rs.getString("承租人");
		String bizTypeStr=rs.getString("业务类型");
		String startDateStr=rs.getString("起租日");
		String principalStr=rs.getString("本金总额");
		String initialPaymentStr=rs.getString("首付款");
		String depositStr=rs.getString("保证金");
		String hirePurchaseStr=rs.getString("留购价款");
		String consultStr=rs.getString("咨询费");
		String chargeStr=rs.getString("手续费");
		
		TenantContractInfo tinfo=new TenantContractInfo();
	
		//初始化，检查合同是否存在，编码判定
		TenantContractCollection tc = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("where number='"+billnoStr+"'");
		if(tc.size()>0)
		{
			continue;
		}
		


        CustomerInfo ci= (CustomerInfo) EleasingFacadeUtil.sysBasedata(ctx, null, tenantStr, 0,false,null);
        EleasingFacadeUtil.sysBasedata(ctx, null, tenantStr, 1,false,null);//同时也同步到供应商
        tinfo.setTenant(ci);
		
        CompanyOrgUnitCollection coc=CompanyOrgUnitFactory.getLocalInstance(ctx).getCompanyOrgUnitCollection("where name='"+companyStr+"'");
        if(coc.size()>0){
       	 tinfo.setCompany(coc.get(0)); 
        }
        else{
       	 
       	 throw new Exception((contractRow+1)+"行无法识别的公司名称"+companyStr);
        }
        
        
        if(statusStr.equals("起租")){
          tinfo.setStatus(tenantStatus.start);
        }
        else{
          tinfo.setStatus(tenantStatus.sign);
        }
        
        tinfo.setNumber(billnoStr);
        
        
        TenBizTypeCollection btc=TenBizTypeFactory.getLocalInstance(ctx).getTenBizTypeCollection("where name='"+bizTypeStr+"'");
        if(btc.size()>0){
          	 tinfo.setBizTypeDisplay(btc.get(0)); 
          	tinfo.setTenBizType(btc.get(0));
           }
           else{
          	 
          	 throw new Exception((contractRow+1)+"行无法识别的业务类型名称"+companyStr);
           }
		
		
		
    	  Date startDate=new Date();
    	  try{
    		  
    		  startDate=new SimpleDateFormat("yyyy-MM-dd").parse(startDateStr);
    		tinfo.setStartDate(startDate);
    	  }
    	  catch(Exception e){
    		  throw new Exception((contractRow+1)+"行起租日格式有误"+startDateStr);
    	  }
		   try{
    	  tinfo.setInitialPayment(new BigDecimal(initialPaymentStr));
    	  tinfo.setDeposit(new BigDecimal(depositStr));
		  tinfo.setHirePurchase(new BigDecimal(hirePurchaseStr));
		  tinfo.setConsult(new BigDecimal(consultStr));
		  tinfo.setCharge(new BigDecimal(chargeStr));
		
		   }catch(Exception e){
			   throw new Exception((contractRow+1)+"行金额格式有误");
		  }
		
		   //其他字段
			tinfo.setSourceSys("");
			tinfo.setIsImport(true);
		    tinfo.setIsLast(true);
		    tinfo.setInterestState(interestState.start);
		
		
		   IRowSet rs2 = DbUtil.executeQuery(ctx, "select * from t_init_ContractRent where 业务合同编号 ='"+billnoStr+"'");
		   while(rs2.next()){
			  TenantContractEntryInfo tei=new TenantContractEntryInfo(); 
			   
				String issueStr=rs.getString("租金期次");
				String taxRateStr=rs.getString("税率");
				String appDateStr=rs.getString("应收日期");
				String appRentStr=rs.getString("应收租金");
				String appPrincipalStr=rs.getString("应收本金");
				String appInterestStr=rs.getString("应收利息");
			   
				tei.setIssue(issueStr);
				
				
		    	  try{
		    		  
		    		  Date appDate = new SimpleDateFormat("yyyy-MM-dd").parse(appDateStr);
		    		  tei.setAppDate(appDate);
		    	  }
		    	  catch(Exception e){
		    		  throw new Exception((contractRow+1)+"行合同"+(rentRow+1)+"条明细应收日期格式有误"+appDateStr);
		    	  }
		    	 
		    	 try{
		    	 tei.setTaxRateStr(new BigDecimal(taxRateStr.replace("%", "")));
		       tei.setAppRent(new BigDecimal(appRentStr));
		       tei.setAppPrincipal(new BigDecimal(appPrincipalStr));
		       tei.setAppInterest(new BigDecimal(appInterestStr));
		    	 }catch(Exception e){
		    		 
		    		 throw new Exception((contractRow+1)+"行合同"+(rentRow+1)+"条金额格式有误"); 
		    	 }
			   
			  tinfo.getEntrys().add(tei); 
			  rentRow++;
		   }
		   
		   TenantContractFactory.getLocalInstance(ctx).save(tinfo);
		
		   contractRow++;
		}//循环结束
		
		DbUtil.execute(ctx,"delete from t_init_Contract");
		DbUtil.execute(ctx,"delete from t_init_ContractRent");
	}
	
	
	public void importContractRent(Context ctx)throws Exception{
		
		
		 IRowSet rs = DbUtil.executeQuery(ctx, "select * from t_init_ContractRent order by 业务合同编号");
			int contractRow=0;
			int rentRow=0;
			
			while(rs.next()){
		   rentRow=0;
			String companyStr=rs.getString("公司简称");
			String statusStr=rs.getString("业务状态");
			String billnoStr=rs.getString("业务合同编号");
			String tenantStr=rs.getString("承租人");
			String bizTypeStr=rs.getString("业务类型");
			String startDateStr=rs.getString("起租日");
			String principalStr=rs.getString("本金总额");
			String initialPaymentStr=rs.getString("首付款");
			String depositStr=rs.getString("保证金");
			String hirePurchaseStr=rs.getString("留购价款");
			String consultStr=rs.getString("咨询费");
			String chargeStr=rs.getString("手续费");
			}
		
		
	}
	
	
}
