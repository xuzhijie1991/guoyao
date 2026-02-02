package com.kingdee.eas.custom.businessbills.app;

import org.apache.log4j.Logger;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import com.kingdee.bos.*;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.framework.CoreBaseInfo;
/**
 * 销项开票单
 * @author kingdee
 * @description 用于预算报表中保证金期初抵扣变为期末抵扣统一批量保存生成新的现金流数据
 */
public class SalesInvoiceBillControllerBean extends AbstractSalesInvoiceBillControllerBean{
	/**
	 * 串号
	 */
	private static final long serialVersionUID = -4307180984838005554L;
	/*
	 * 日志对象
	 */
    private static Logger logger =  Logger.getLogger("com.kingdee.eas.custom.businessbills.app.SalesInvoiceBillControllerBean");
    /*
     * 线程池
     */
    private static ExecutorService executor  = Executors.newCachedThreadPool(); 
    
    
    /*
     * 提交保存操作(non-Javadoc)-入口
     * @see com.kingdee.eas.framework.app.DataBaseControllerBean#_submit(com.kingdee.bos.Context, com.kingdee.bos.dao.IObjectValue)
     */
    @Override
    public IObjectPK submit(Context ctx, CoreBaseInfo model)throws BOSException, EASBizException {
    /*	try {
    		funSIngle(ctx);
    	} catch (Exception e) {
    		e.printStackTrace();
    	}
    	//不进行实际的保存，只是进行批量保存合同
*/    	return super.submit(ctx, model);
    }
    /**
     * 执行方法-多线程形式
     * @param ctx
     * @throws Exception
     */
    public void fun(final Context ctx) throws Exception {
    	//线程执行
    	executor.submit(new Runnable(){
    		public void run() {
    			try {
    				TenantContractCollection contractCollection = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("where isLast = 1 and startDate < '2020-10-31 00:00:00'");
    				for (int i = 0; i < contractCollection.size(); i++) {
    					TenantContractInfo info = TenantContractFactory.getLocalInstance(ctx).getTenantContractInfo("select *,company.*,tenant.*,bizTypeDisplay.*,entrys.*,Assentrys.*,Assentrys.costType.*  where id = '"+contractCollection.get(i).getId()+"' and isLast = 1");
    					System.out.println("----------------执行第"+i+"条数据------------------");
    					TenantContractFactory.getRemoteInstance().save(info);
    					/*
    					 * 不进行收入重算-后面操作可按需放开
    					 */
    					//IncomeCalculateCollection calculateCollection = IncomeCalculateFactory.getLocalInstance(ctx).getIncomeCalculateCollection("where number = '"+info.getNumber()+"'");
    					/*if(calculateCollection.size()<=0&&info.getCashEntry().size()>0){
							try {
								//IncomeDisUtil.incomeCount(info, ctx);
							} catch (Exception e) {
								e.printStackTrace();
							}
						}*/
    				}
    			}catch(Exception e) {
    				e.printStackTrace();
    				throw new RuntimeException(e.getMessage());
    			}
    		}
    	});
    }
    
    /**
     * 执行方法-单线程
     * @param ctx
     * @throws Exception
     */
    public void funSIngle(final Context ctx) throws Exception {
    		TenantContractCollection contractCollection = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("where isLast = 1 and startDate < '2020-10-31 00:00:00'");
    		for (int i = 0; i < contractCollection.size(); i++) {
    				TenantContractInfo info = TenantContractFactory.getLocalInstance(ctx).getTenantContractInfo("select *,company.*,tenant.*,bizTypeDisplay.*,entrys.*,Assentrys.*,Assentrys.costType.*  where id = '"+contractCollection.get(i).getId()+"' and isLast = 1");
    				System.out.println("----------------执行第"+i+"条数据------------------");
    				TenantContractFactory.getLocalInstance(ctx).save(info);
    		}
    }
}