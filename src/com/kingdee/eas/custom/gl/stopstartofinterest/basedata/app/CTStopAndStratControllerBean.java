package com.kingdee.eas.custom.gl.stopstartofinterest.basedata.app;

import org.apache.log4j.Logger;
import javax.ejb.*;
import java.rmi.RemoteException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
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

import com.kingdee.eas.framework.app.DataBaseControllerBean;
import com.kingdee.eas.custom.businessbills.TenantContractCashEntry;
import com.kingdee.eas.custom.businessbills.TenantContractCashEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractCashEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractCashEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.commonutil.facade.CommonUtilFacadeFactory;
import com.kingdee.eas.custom.gl.stopstartofinterest.basedata.CTStopAndStratInfo;
import com.kingdee.eas.custom.gl.stopstartofinterest.basedata.CTStopAndStratCollection;
import com.kingdee.eas.custom.gl.stopstartofinterest.utils.StopStartInterestUtil;
import com.kingdee.eas.framework.ObjectBaseCollection;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import java.lang.String;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.DataBaseCollection;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class CTStopAndStratControllerBean extends AbstractCTStopAndStratControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.gl.stopstartofinterest.basedata.app.CTStopAndStratControllerBean");
    
    @Override
    protected IObjectPK _save(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	// TODO Auto-generated method stub
    	CTStopAndStratInfo billInfo = (CTStopAndStratInfo)model;
    	updateLeftYearEnd(ctx, billInfo);
    	return super._save(ctx, billInfo);
    }
    
    @Override
    protected IObjectPK _addnew(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	CTStopAndStratInfo billInfo = (CTStopAndStratInfo)model;
    	updateLeftYearEnd(ctx, billInfo);
    	return super._addnew(ctx, model);
    }
    
    private void updateLeftYearEnd(Context ctx, CTStopAndStratInfo billInfo) throws BOSException, EASBizException{
    	String ctNum = billInfo.getCtNum();
    	TenantContractCashEntryInfo cashEntryInfo = TenantContractCashEntryFactory.getLocalInstance(ctx).getTenantContractCashEntryCollection("where parent.isLast = 1 and parent.number = '" 
    			+ ctNum + "' order by planDate desc").get(0);
    	String startMonth = billInfo.getStartMonth();
    	Date planDate = cashEntryInfo.getPlanDate();
//    	Date endDate = ctInfo.getEndDate();
    	//根据现金流的计划日期
    	SimpleDateFormat sdf = new SimpleDateFormat("yyyyMM");
    	String endDateStr = sdf.format(planDate);
    	billInfo.put("prefix", "CTSS");
    	billInfo.setNumber(CommonUtilFacadeFactory.getLocalInstance(ctx).getCustomNum(billInfo, 4));
    	billInfo.setLeftYearEnd(StopStartInterestUtil.getLeftMonth4CurrentYear12(startMonth, endDateStr));
    }
}