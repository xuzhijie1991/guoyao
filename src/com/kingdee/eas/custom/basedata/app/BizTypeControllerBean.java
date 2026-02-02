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

import com.kingdee.eas.framework.app.DataBaseControllerBean;
import com.kingdee.eas.custom.basedata.BizTypeCollection;
import com.kingdee.eas.custom.basedata.BizTypeFactory;
import com.kingdee.eas.custom.basedata.PayFundCollection;
import com.kingdee.eas.custom.basedata.PayFundFactory;
import com.kingdee.eas.custom.basedata.PayFundInfo;
import com.kingdee.eas.custom.basedata.SettlementTypeCollection;
import com.kingdee.eas.custom.basedata.SettlementTypeFactory;
import com.kingdee.eas.custom.basedata.SettlementTypeInfo;
import com.kingdee.eas.custom.basedata.TenBizTypeCollection;
import com.kingdee.eas.custom.basedata.TenBizTypeFactory;
import com.kingdee.eas.custom.basedata.TenBizTypeInfo;
import com.kingdee.eas.framework.ObjectBaseCollection;
import com.kingdee.eas.custom.basedata.BizTypeInfo;
import com.kingdee.eas.custom.businessbills.EleasingFacadeFactory;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import java.lang.String;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.DataBaseCollection;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class BizTypeControllerBean extends AbstractBizTypeControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.basedata.app.BizTypeControllerBean");
    
    @Override
    protected IObjectPK _submit(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	// TODO Auto-generated method stub
        BizTypeInfo bi=(BizTypeInfo)model;
        
        String key=bi.getEasNumber();
    	if(key!=null&&!key.equals(""))
    	{
    		 TenBizTypeCollection tc= TenBizTypeFactory.getLocalInstance(ctx).getTenBizTypeCollection(" where number ='"+key+"'"); 	
    		 TenBizTypeInfo ti=null;
    		 if(tc.size()<=0){//新增
    			
    			ti=new TenBizTypeInfo();
    		}
    		else{//强制更新
    			 ti=tc.get(0);
    		}	
    		    ti.setNumber(key);
    			ti.setName(bi.getEasName());
		
    			TenBizTypeFactory.getLocalInstance(ctx).save(ti);
    			
    			bi.setTenBizType(ti);
    	 //需要同步更新，所有其他同样easNumber的SettlementType
    			
    			SelectorItemCollection sc=new SelectorItemCollection();
    			sc.add("tenBizType");
    			sc.add("easName");
    			sc.add("easNumber");
    		
    			BizTypeCollection bc=BizTypeFactory.getLocalInstance(ctx).getBizTypeCollection(" where easNumber='"+key+"' ");
    			for(int i=0;i<bc.size();i++){
    				BizTypeInfo bbi=bc.get(i);
    				bbi.setEasNumber(bi.getEasNumber());
    				bbi.setEasName(bi.getEasName());
    				bbi.setTenBizType(ti);
    		
    				SettlementTypeFactory.getLocalInstance(ctx).updatePartial(bbi, sc);
    			}
    			
    	}
    	
    	
    	
    	
    	
    	
    	
    	
   //     String testJson="{\"tenantId\":\"ZL00002079\",\"openBank\":\"中行永年支行\",\"startDate\":\"2019-06-30\",\"taxPayerType\":\"tax_level_name.2\",\"deposit\":\"2428000\",\"subBizDepartId\":\"\",\"rentSeq\":[],\"endDate\":\"2024-06-27\",\"equipment\":\"30345300\",\"sourceSys\":\"eleasing\",\"projectId\":\"P2019002712\",\"bizDepartName\":\"公共医疗事业部\",\"hirePurchase\":\"100\",\"otherAmount\":\"0\",\"adjustInterestWay\":\"隐含利率按比例浮动\",\"invType\":\"invoicetype2\",\"alsoRentInt\":\"月  付\",\"adjustInterestTime\":\"年调\",\"contractId\":\"P2019002712-02\",\"rebate\":\"5859000\",\"initialPayment\":\"0\",\"contractNumber\":\"PL2019002712-01\",\"consult\":\"0\",\"insuranceLessee\":\"0\",\"otherOut\":\"0\",\"IRR\":\"12.555932\",\"managerName\":\"韩萏\",\"insuranceLessor\":\"0\",\"taxCoding\":\"1213 0429 4031 1239 XE\",\"interestRate\":\"0\",\"subBizDepartName\":\"公共医疗事业部》大北区》华北区\",\"contractStatus\":\"21\",\"tenantName\":\"邯郸市永年区中医院\",\"bizDepartId\":\"\",\"changeType\":\"0\",\"netfinancing\":\"20998300\",\"charge\":\"0\",\"address\":\"邯郸市临名关镇新名北街78号\",\"periodType\":\"期末\",\"managerId\":\"\",\"companyNumber\":\"SHZL\",\"XIRR\":\"13.284309\",\"revPlan\":[{\"amount\":\"7586325\",\"planDate\":\"2019-10-27\",\"revObjectName\":\"国药乐仁堂河北设备项目管理有限公司\",\"feeType\":\"feetype10\",\"payType\":\"pay_type_out\",\"revObjectId\":\"ZL00002802\",\"planId\":\"8ab3818b6b88c51e016b8c4b74640d77\"},{\"amount\":\"530000\",\"planDate\":\"2024-06-27\",\"revObjectName\":\"石家庄元吉医疗器械贸易有限公司\",\"feeType\":\"feetype19\",\"payType\":\"pay_type_out\",\"revObjectId\":\"ZL00003634\",\"planId\":\"8ab3818b6b88c51e016b8c4b74640d78\"},{\"amount\":\"22758975\",\"planDate\":\"2019-06-27\",\"revObjectName\":\"国药乐仁堂河北设备项目管理有限公司\",\"feeType\":\"feetype10\",\"payType\":\"pay_type_out\",\"revObjectId\":\"ZL00002802\",\"planId\":\"8ab3818b6b88c51e016b8c4b74640d79\"},{\"amount\":\"5859000\",\"planDate\":\"2019-06-27\",\"revObjectName\":\"石家庄元吉医疗器械贸易有限公司\",\"feeType\":\"feetype24\",\"payType\":\"pay_type_in\",\"revObjectId\":\"ZL00003634\",\"planId\":\"8ab3818b6b88c51e016b8c4b74640d7a\"},{\"amount\":\"530000\",\"planDate\":\"2024-06-27\",\"revObjectName\":\"石家庄元吉医疗器械贸易有限公司\",\"feeType\":\"feetype19\",\"payType\":\"pay_type_out\",\"revObjectId\":\"ZL00003634\",\"planId\":\"8ab3818b6b88c51e016b8c4b74640d7b\"},{\"amount\":\"100\",\"planDate\":\"2024-06-27\",\"revObjectName\":\"邯郸市永年区中医院\",\"feeType\":\"feetype4\",\"payType\":\"pay_type_in\",\"revObjectId\":\"ZL00002079\",\"planId\":\"8ab3818b6b88c51e016b8c4b74640d7c\"},{\"amount\":\"1060000\",\"planDate\":\"2019-06-27\",\"revObjectName\":\"石家庄元吉医疗器械贸易有限公司\",\"feeType\":\"feetype20\",\"payType\":\"pay_type_in\",\"revObjectId\":\"ZL00003634\",\"planId\":\"8ab3818b6b88c51e016b8c4b74640d7d\"},{\"amount\":\"2428000\",\"planDate\":\"2019-06-27\",\"revObjectName\":\"邯郸市永年区中医院\",\"feeType\":\"feetype2\",\"payType\":\"pay_type_in\",\"revObjectId\":\"ZL00002079\",\"planId\":\"8ab3818b6b88c51e016b8c4b74640d7e\"},{\"amount\":\"2428000\",\"planDate\":\"2024-06-27\",\"revObjectName\":\"邯郸市永年区中医院\",\"feeType\":\"feetype17\",\"payType\":\"pay_type_out\",\"revObjectId\":\"ZL00002079\",\"planId\":\"8ab3818b6b88c51e016b8c4b74640d7f\"}],\"bizType\":\"lease_form1\",\"telephone\":\"0310-6850229\",\"projectName\":\"邯郸市永年区中医院项目\",\"cardBank\":\"100147985650\"}";
     //   String resultJson=EleasingFacadeFactory.getLocalInstance(ctx).contractBase(testJson);
    	
    //		System.out.println(resultJson);
    	
    	
    	
    	
    	
    	return super._submit(ctx, bi);
    }
    
    
}