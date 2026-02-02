package com.kingdee.eas.custom.budgetmanaement.backfacade;

import org.apache.log4j.Logger;
import javax.ejb.*;

import java.math.BigDecimal;
import java.rmi.RemoteException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import com.kingdee.bos.*;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.metadata.IMetaDataPK;
import com.kingdee.bos.metadata.rule.RuleExecutor;
import com.kingdee.bos.metadata.MetaDataPK;
//import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.framework.ejb.AbstractEntityControllerBean;
import com.kingdee.bos.framework.ejb.AbstractBizControllerBean;
//import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.IObjectCollection;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.service.ServiceContext;
import com.kingdee.bos.service.IServiceContext;
import com.kingdee.eas.custom.bills.IncomeCalculateFactory;
import com.kingdee.eas.custom.bills.IncomeDistributionCollection;
import com.kingdee.eas.custom.bills.IncomeDistributionEntryInfo;
import com.kingdee.eas.custom.bills.IncomeDistributionFactory;
import com.kingdee.eas.custom.bills.IncomeDistributionInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.TenantContractRevCalEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractRevCalEntryInfo;
import com.kingdee.eas.custom.businessbills.incomeType;
import com.kingdee.eas.fi.gl.VoucherCollection;
import com.kingdee.eas.fi.gl.VoucherFactory;
import com.kingdee.eas.tm.im.basedata.IncomeType;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.jdbc.rowset.IRowSet;


class MyAmount{
	 MyAmount(BigDecimal  _value,String _source){
		value=_value;
		source=_source;
	 }
      public BigDecimal value;
      public String source;
	
} 


public class budgetMidDataFacadeControllerBean extends AbstractbudgetMidDataFacadeControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.budgetmanaement.backfacade.budgetMidDataFacadeControllerBean");
    protected void _incomeChecker(Context ctx)throws BOSException
    {
    	String tableName=" CT_bdg_MidData";
    	String currentPeriod=new SimpleDateFormat("yyyy-MM").format(new Date());
        String sqlClear="delete from "+tableName;
        
        DbUtil.execute(ctx, sqlClear);
    	
    	
    TenantContractCollection tc = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection(" where isLast=1");
    for(int i=0;i<tc.size();i++)	
    {
    	HashMap<String,MyAmount> oneContractCha=new HashMap<String,MyAmount>();
    	HashMap<String,MyAmount> oneContractCon=new HashMap<String,MyAmount>();
    	HashMap<String,MyAmount> oneContractInt=new HashMap<String,MyAmount>();
    	Set<String> periodSet=new HashSet<String>();

    	TenantContractInfo ti = tc.get(i);
    	String contractNumber=ti.getNumber();
    	 TenantContractRevCalEntryCollection trc = ti.getRevCalEntry();
    	//遍历合同收入分布分录
   	  for(int j=0;j<trc.size();j++)
	  {
   		TenantContractRevCalEntryInfo trci = trc.get(j);
   		String source="合同";
   		String period=trci.getPeriod();
   		if(!periodSet.contains(period)){
   		periodSet.add(period);
   		}
   		
   		oneContractCha.put(trci.getPeriod(),new MyAmount(trci.getNoTaxHandFeeBud(),source));
   		oneContractCon.put(trci.getPeriod(),new MyAmount(trci.getNoTaxConsultFeeBud(),source));
   		oneContractInt.put(trci.getPeriod(),new MyAmount(trci.getNoTaxAccrualBud(),source));
	  }
    	 
    	 
    	//遍历收入分布的分录
    	IncomeDistributionCollection ic = IncomeDistributionFactory .getLocalInstance(ctx).getIncomeDistributionCollection("where bizNumber.id='"+ti.getId()+"'");
    	IncomeDistributionInfo ii=null;
		if(ic.size()>0) {
        ii=ic.get(0);
        }
    	  if(ii!=null&&ii.getEntrys().size()>0)
    	  {
    		  String source="收入分布";
    		   for(int j=0;j<ii.getEntrys().size();j++)
    		   {
    			  IncomeDistributionEntryInfo idei = ii.getEntrys().get(j);
    			  String onePeriod=idei.getPeriod();
    			  
    		   		if(!periodSet.contains(onePeriod)){
    		   	   		periodSet.add(onePeriod);
    		   	   		}
    		   		
    			 BigDecimal amount = idei.getDistributionSum();
    			  if(idei.getIncomeType().equals(incomeType.CONSULTINGFEES))  //咨询费
    			  {
    				  oneContractCon.put(onePeriod, new MyAmount(amount,source));
    			  }
    			  else if(idei.getIncomeType().equals(incomeType.POUNDAGE)){   //手续费
    				  oneContractCha.put(onePeriod, new MyAmount(amount,source));
    			  }  
    			  else if(idei.getIncomeType().equals(incomeType.INTERESTINCOME)){  //利息
    				  oneContractInt.put(onePeriod, new MyAmount(amount,source));
    			  }
    			   
    		   }
    		  
    	  }
    	  
    	 //遍历总账科目余额
    	  

    	  for(String key :periodSet)
    	  {
    		     String startPeriod=key.substring(0,3)+"01";
    		  
    		      if(currentPeriod.compareTo(key)<0)
    		      {
    		    	  continue;
    		      }
    		    String sql= "select * from (SELECT fdebitfor, fcreditfor, fcreditfor - fdebitfor AS result, AcctCode , AcctDesc, CentCode, CentDesc FROM (  "+
    		     "SELECT b.FPERIOD, c.fnumber AS EntCode, c.fname_l2 AS EntDesc, av.FNUMBER AS AcctCode, av.FNAME_l2 AS AcctDesc , CASE WHEN hcc.FNUMBER IS NULL THEN '<NONE>' ELSE hcc.FNUMBER END AS CentCode , CASE WHEN hcc.fname_l2 IS NULL THEN '<NONE>' ELSE hcc.fname_l2 END AS CentDesc , CASE WHEN ha.fnumber IS NULL THEN '<NONE>' ELSE ha.fnumber END AS DeptCode , CASE WHEN ha.fname_l2 IS NULL THEN '<NONE>' ELSE ha.fname_l2 END AS DeptDesc , CASE WHEN hm.FNUMBER IS NULL THEN '<NONE>' ELSE hm.FNUMBER END AS ProdCode , CASE WHEN hm.fname_l2 IS NULL THEN '<NONE>' ELSE hm.fname_l2 END AS ProdDesc , CASE WHEN hcus.FNUMBER IS NULL THEN '<NONE>' ELSE hcus.FNUMBER END AS CustCode , CASE WHEN hcus.FNAME_l2 IS NULL THEN '<NONE>' ELSE hcus.FNAME_l2 END AS CustDesc , CASE WHEN hs.FNUMBER IS NULL THEN '<NONE>' ELSE hs.FNUMBER END AS SuppCode , CASE WHEN hs.fname_l2 IS NULL THEN '<NONE>' ELSE hs.fname_l2 END AS SuppDesc , CASE WHEN hga.FNUMBER IS NULL THEN '<NONE>' ELSE hga.FNUMBER END AS IcpCode , CASE WHEN hga.FNAME_l2 IS NULL THEN '<NONE>' ELSE hga.FNAME_l2 END AS IcpDesc , CASE WHEN hc.FNUMBER IS NULL THEN '<NONE>' ELSE hc.FNUMBER END AS CompCode , CASE WHEN hc.FNAME_l2 IS NULL THEN '<NONE>' ELSE hc.FNAME_l2 END AS CompDesc, bb.fnumber AS CurrCode, bb.fname_l2 AS CurrDesc, bs.FBeginBalanceLocal AS BookAmtBeg, b.FYearDebitLocal AS BookAmtDR , b.FYearCreditLocal AS BookAmtCR, b.FEndBalanceLocal AS BookAmtBal, b.FYearPnLLocal AS BookAmtPlBal, bs.FBeginBalanceFor AS CurrAmtBeg, b.FYearDebitFor AS CurrAmtDR , b.FYearCreditFor AS CurrAmtCR, b.FEndBalanceFor AS CurrAmtBal, b.FYearPnLFor AS CurrAmtPlBal, b.fdebitfor AS fdebitfor, b.fcreditfor AS fcreditfor   "+
    		     "FROM T_GL_ASSISTBALANCE_5F b  "+
    		     "LEFT JOIN T_GL_ASSISTBALANCE_5F bs ON b.forgunitid = bs.forgunitid AND b.faccountid = bs.faccountid AND b.FAssistGrpId = bs.FAssistGrpId AND b.fcurrencyid = bs.fcurrencyid   "+
    		     "AND bs.FPERIOD = '"+startPeriod+"'  "+
    		     "INNER JOIN T_BD_AccountView av ON av.FID = b.FAccountID AND av.FIsLeaf = 1 INNER JOIN T_BD_AssistantHG hg ON hg.FID = b.FAssistGrpId  "+
    		     "INNER JOIN T_ORG_COMPANY C ON C.FID = b.FORGUNITID  "+
    		     "NNER JOIN T_BD_CURRENCY bb ON bb.fid = b.FCURRENCYID  "+
    		     "LEFT JOIN T_ORG_COMPANY hc ON hc.fid = hg.FCOMPANYORGID   "+
    		     "LEFT JOIN T_ORG_COSTCENTER ha ON ha.FID = hg.FCOSTORGID  "+
    		     "EFT JOIN T_BD_GeneralAsstActType hcc ON hcc.fid = hg.FGeneralAssActType1ID  "+
    		     "LEFT JOIN T_BD_MATERIAL hm ON hm.FID = hg.FMATERIALID   "+
    		     "LEFT JOIN t_bd_supplier hs ON hs.fid = hg.FPROVIDERID  "+
    		     "LEFT JOIN t_bd_customer hcus ON hcus.fid = hg.FCUSTOMERID  "+
    		     "LEFT JOIN T_BD_GeneralAsstActType hga ON hga.fid = hg.FGeneralAssActType8ID  "+
    		     "UNION ALL "+
    		     "SELECT b.FPERIOD, c.fnumber AS EntCode, c.fname_l2 AS EntDesc, av.FNUMBER AS AcctCode, av.FNAME_l2 AS AcctDesc , N'<NONE>' AS CentCode, N'<NONE>' AS CentDesc, '<NONE>' AS DeptCode, '<NONE>' AS DeptDesc, '<NONE>' AS ProdCode , N'<NONE>' AS ProdDesc, N'<NONE>' AS CustCode, N'<NONE>' AS CustDesc, N'<NONE>' AS SuppCode, '<NONE>' AS SuppDesc , N'<NONE>' AS IcpCode, '<NONE>' AS IcpDesc, N'<NONE>' AS CompCode, N'<NONE>' AS CompDesc, bb.fnumber AS CurrCode , bb.fname_l2 AS CurrDesc, bs.FBeginBalanceLocal AS BookAmtBeg, b.FYearDebitLocal AS BookAmtDR, b.FYearCreditLocal AS BookAmtCR, b.FEndBalanceLocal AS BookAmtBal , b.FYearPnLLocal AS BookAmtPlBal, bs.FBeginBalanceFor AS CurrAmtBeg, b.FYearDebitFor AS CurrAmtDR, b.FYearCreditFor AS CurrAmtCR, b.FEndBalanceFor AS CurrAmtBal , b.FYearPnLFor AS CurrAmtPlBal, b.fdebitfor AS fdebitfor, b.fcreditfor AS fcreditfor  "+
    		     "FROM T_GL_ACCOUNTBALANCE_5F b  "+
    		     "LEFT JOIN t_gl_accountbalance_5F bs ON b.forgunitid = bs.forgunitid AND b.faccountid = bs.faccountid AND b.fcurrencyid = bs.fcurrencyid "+
    		     "AND bs.FPERIOD = '"+startPeriod+"' "+
    		     "INNER JOIN T_BD_AccountView av ON av.FID = b.FAccountID AND av.FCAA IS NULL AND av.FIsLeaf = 1  "+
    		     "INNER JOIN T_ORG_COMPANY C ON C.FID = b.FORGUNITID  "+
    		     "NNER JOIN T_BD_CURRENCY bb ON bb.fid = b.FCURRENCYID ) A  "+
    		     "WHERE A.FPERIOD ='" +key+"'"+
    		     "ND A.AcctCode IN ( '6001001001', '6001001002', '6001001003', '6001002001', '6001002002', '6001003001', '6001003003' )  "+
    		     "ROUP BY AcctCode, AcctDesc, CentCode, CentDesc, fdebitfor, fcreditfor) a where a.CentCode = '"+contractNumber+"' ";
    		     				
    	 		IRowSet rs= DbUtil.executeQuery(ctx,sql);
    	 		try{
    		   while(rs.next())
    		   {
    			   String type=rs.getString("AcctDesc");
    			  BigDecimal amount=rs.getBigDecimal("RESULT");
    			  String source="总账";
    			   if(type.equals("手续费收入")){
    				   
    					  oneContractCha.put(key, new MyAmount(amount,source));
    			   }else
    			   if(type.equals("咨询费收入")){
    					  oneContractCon.put(key, new MyAmount(amount,source));
    				   
    			   }else
        			   if(type.equals("利息收入")){
        				  oneContractInt.put(key, new MyAmount(amount,source));  
        				   
        			   }
    			   
    		   }
    		  
    	 		}catch(Exception e){}
    	  }
    	  
    	  
    	  //将整理汇总后数据存入中间表？
    	
    	  String colNames="cfcontractNumber,cfmoneyType,cfperiod,cfamount,cfsource";
    	  for(String key :periodSet){
    		  if(oneContractInt.containsKey(key))
    		  {
    			  String sql=" insert into "+tableName+"("+colNames+") values('"+contractNumber+"','利息','"+key+"','"+oneContractInt.get(key).value+"','"+oneContractInt.get(key).source+"');";
    			  
    			  DbUtil.execute(ctx,sql);
    		  }
    		  if(oneContractCha.containsKey(key))
    		  {
    			  String sql=" insert into "+tableName+"("+colNames+") values('"+contractNumber+"','手续费','"+key+"','"+oneContractCha.get(key).value+"','"+oneContractCha.get(key).source+"');";
      			
    			  DbUtil.execute(ctx,sql);
    		  }
    		  if(oneContractCon.containsKey(key))
    		  {
    			  String sql=" insert into "+tableName+"("+colNames+") values('"+contractNumber+"','咨询费','"+key+"','"+oneContractCon.get(key).value+"','"+oneContractCon.get(key).source+"');";
      			
    			  DbUtil.execute(ctx,sql);
    		  }
    		  
    		  
    	  }
    	
    	  
    	  
    	  
    }//合同遍历结束
    
    	
    }
    protected void _incomeHandle(Context ctx)throws BOSException
    {
    	
    	String startDateStr=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    	
    	String sqlCheck="/*dialect*/ select fnumber,cftype, convert(varchar(10),fcreatetime,23) day from CT_BIL_IncomeCalculate where fcreatetime>='2019-11-01' group by fnumber,cftype, convert(varchar(10),fcreatetime,23) having count(*)>1";
    	IRowSet rows = DbUtil.executeQuery(ctx,sqlCheck);
    	
    	ArrayList<IObjectPK> ids=new ArrayList<IObjectPK>();
    	String idsStr="";
    	try{
    	while(rows.next())
    	{
    		String number=rows.getString("fnumber");
    		String type=rows.getString("cftype");
    		String day=rows.getString("day");
    		
    		
    		sqlCheck="/*dialect*/  select fid from CT_BIL_IncomeCalculate where fnumber='"+number+"' and cftype='"+type+"' and convert(varchar(10),fcreatetime,23)='"+day+"' order by fcreatetime desc";
    		IRowSet detailRows= DbUtil.executeQuery(ctx,sqlCheck);
    		
    		int count=0;
    		while(detailRows.next()){
    			if(count>0)
    			{
    				ids.add(new ObjectUuidPK(detailRows.getString("fid")));
    				if(idsStr.equals("")){
    					idsStr+=detailRows.getString("fid");
    				}
    				else{
    					idsStr+=(","+detailRows.getString("fid"));
    				}
    			}
    			count++;
    		}	
    	}
    	}catch(Exception e){}
    	
    	
    	String title="到天收入分布后台事务定时清理";
    	String rs="未执行";
    	
    	
    	try{
    	if(ids.size()>0){   
    	System.out.println("需删除收入测算日分布表"+ids.size()+"条");
    	IncomeCalculateFactory.getLocalInstance(ctx).delete((IObjectPK[]) ids.toArray());
    	   rs=ids.size()+"条收入测算日分布表删除成功";
    	}
    	else{
    		rs="没有需要删除的收入测算日分布表";
    	}
    	}catch(Exception e){
    		rs="删除失败:"+e.getLocalizedMessage();
    	}
		
    	String endDateStr=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());

    	//TODO 	要记录日志 title,type(固定值),startDateStr,endDateStr,person(留空),idsStr,rs
    	
    
    }
}