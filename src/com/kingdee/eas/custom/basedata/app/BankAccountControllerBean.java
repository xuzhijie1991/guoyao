package com.kingdee.eas.custom.basedata.app;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.businessbills.IncomeDisUtil;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.util.IncomeDisUtilNew;

public class BankAccountControllerBean extends AbstractBankAccountControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.basedata.app.BankAccountControllerBean");
    private static ExecutorService executor  = Executors.newCachedThreadPool(); 
    
//    @Override
//    protected IObjectPK _submit(Context ctx, IObjectValue model)
//    		throws BOSException, EASBizException {
//    	try {
//			fun(ctx);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//    	return null;
//    }
    //不会被执行了
    public void fun(final Context ctx) throws Exception {
    	
    		executor.submit(new Runnable(){
    			public void run() {
    				try {
    					String id = "";
    			    	 TenantContractCollection collection = new TenantContractCollection();
    			    	// TODO Auto-generated method stub
    			    	TenantContractCollection contractCollection = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("where isLast = 1");
    			    	for (int i = 0; i < contractCollection.size(); i++) {
    			    		//int y = 1/0;
    						id = contractCollection.get(i).getId().toString();
    						TenantContractInfo info = TenantContractFactory.getLocalInstance(ctx).getTenantContractInfo("select *,company.*,tenant.*,bizTypeDisplay.*,entrys.*," +
    								"Assentrys.*,Assentrys.costType.*  where id = '"+contractCollection.get(i).getId()+"' and isLast = 1");
    						//info.getEuipment();
    						System.out.println("----------------执行第"+i+"条数据------------------");
    						//TenantContractFactory.getRemoteInstance().save(info);
    						//IncomeCalculateCollection calculateCollection = IncomeCalculateFactory.getLocalInstance(ctx).getIncomeCalculateCollection("where number = '"+info.getNumber()+"'");
    						if(/*calculateCollection.size()<=0&&*/info.getCashEntry().size()>0){
    							try {
    								//IncomeDisUtil.incomeCount(info, ctx);
    								IncomeDisUtilNew util=new IncomeDisUtilNew(ctx,info);	
    							    util.incomeCount();
    							} catch (Exception e) {
    								// TODO Auto-generated catch block
    								e.printStackTrace();
    							}
    						}
    					}
    				}catch(Exception e) {
    					e.printStackTrace();
    					throw new RuntimeException(e.getMessage());
    				}
    			}
    		});
	}
    
}