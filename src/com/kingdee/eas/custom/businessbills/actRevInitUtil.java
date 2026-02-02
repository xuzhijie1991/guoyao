package com.kingdee.eas.custom.businessbills;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.kingdee.bos.Context;
import com.kingdee.eas.basedata.master.cssp.SupplierInfo;
import com.kingdee.eas.custom.basedata.MoneyTypeCollection;
import com.kingdee.eas.custom.basedata.MoneyTypeFactory;
import com.kingdee.eas.custom.basedata.MoneyTypeInfo;
import com.kingdee.eas.custom.util.EleasingFacadeUtil.BaseDataNoFoundException;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.jdbc.rowset.IRowSet;

public class actRevInitUtil {

	
    private  MoneyTypeInfo getCostType(Context ctx,String number,String payWayStr,boolean needCreate)throws Exception{
    	
    	MoneyTypeCollection mc=MoneyTypeFactory.getLocalInstance(ctx).getMoneyTypeCollection("select *,costType.* where number='"+number+"' and payWayStr='"+payWayStr+"'");
    	if(mc.size()<=0){
return null;
    		
    		
    	}
    	else{
    		return mc.get(0);
    	}
    }
	
	
	
	
	public void importActRev(Context ctx)throws Exception{
			
			 IRowSet rs = DbUtil.executeQuery(ctx, "select * from t_init_ContractAssEntry order by 业务合同编号");
				int row=0;
				int rentRow=0;
				
				String lastBillNo="";
				TenantContractInfo tinfo=null;
				
				while(rs.next()){
			   rentRow=0;
		
				String billnoStr=rs.getString("业务合同编号");
				String costTypeNumber=rs.getString("款项类型编码");
				String costTypeName=rs.getString("款项类型名称");
				String payWay=rs.getString("收付方向");
				String revObjNumber=rs.getString("收付对象名称");
				String revObjName=rs.getString("收付对象编号");
				String planDate=rs.getString("计划日期");
				String appAmount=rs.getString("计划金额");
				String revAmount=rs.getString("已核销金额");
				String eleasingPlanId=rs.getString("资金计划ID");
				
				
				
				if(tinfo==null||!lastBillNo.equals(billnoStr))
				{
			          if(tinfo!=null){
			        	 	TenantContractFactory.getLocalInstance(ctx).save(tinfo);	
	                 }else if(lastBillNo.equals(billnoStr)){
	                	 continue;
	                 }
					
					TenantContractCollection tc = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("where isLast='1' and number='"+billnoStr+"'");
				    if(tc.size()>0){
				    	tinfo=tc.get(0);
				    }
				    else{
				    	throw new Exception("合同号"+billnoStr+"不存在"); 
				    }
					lastBillNo=tinfo.getNumber();
				}
				else{
					TenantContractAssEntryInfo taei=new TenantContractAssEntryInfo();
	
					//以eleasingPlanId作为判断，检查有没有重复
					
					TenantContractAssEntryCollection taec=TenantContractAssEntryFactory.getLocalInstance(ctx).getTenantContractAssEntryCollection("select *,parent.* where eleasingId='"+eleasingPlanId+"' and parent.isLast='1' and parent.number='"+billnoStr+"'");
					if(taec.size()>0){
						continue;
					}
					
			      	  MoneyTypeInfo mi=getCostType(ctx, costTypeNumber,payWay,true);
			    	  taei.setCostType(mi.getCostType());
			    	  taei.setBeginEnd(mi.getBeforeOrAfter());
			    	  taei.setPayWay(mi.getPayWay());
			    	  
			    	  if(revObjName!=null&&!revObjName.equals(""))
			    	  {
			    		  
			    	         //SupplierInfo si=(SupplierInfo)sysBasedata(ctx, revObjectId, revObjName, 1,true);
			    	         //sysBasedata(ctx, revObjectId, revObjName, 0,true);//同时也同步到客户

			    		 //s taei.setRevObject(si);

			    	  }
			    	  
			
					//taei
					
					
					
					taei.setEleasingId(eleasingPlanId);
					
					
					
					
				    tinfo.getAssEntrys().add(taei);
				}
                  row++;
				}//循环结束
				
				//保存最后一张单据
		          if(tinfo!=null){
                  	TenantContractFactory.getLocalInstance(ctx).save(tinfo);
                  }
			
			
  }
	
		
		
	
	
}
