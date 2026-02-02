/**
 * output package name
 */
package com.kingdee.eas.custom.bills.client;

import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.metadata.data.SortType;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SorterItemCollection;
import com.kingdee.bos.metadata.entity.SorterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.eas.basedata.assistant.ISystemStatusCtrol;
import com.kingdee.eas.basedata.assistant.PeriodFactory;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolFactory;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.businessbills.tenantStatus;
import com.kingdee.eas.framework.*;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.util.NumericExceptionSubItem;

/**
 * output class name
 */
public class RebateFilterUI extends AbstractRebateFilterUI
{
    private static final Logger logger = CoreUIObject.getLogger(RebateFilterUI.class);
    SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
    /**
     * output class constructor
     */
    public RebateFilterUI() throws Exception
    {
        super();
    }

    /**
     * output storeFields method
     */
    public void storeFields()
    {
        super.storeFields();
    }

    @Override
    public void onLoad() throws Exception {
    	// TODO Auto-generated method stub
    	super.onLoad();
    	Date first,last ;
    	Date beginDate = null;
    	Date endDate = null;
    	
    	CompanyOrgUnitInfo companyInfo= SysContext.getSysContext().getCurrentFIUnit();//获取当前公司组织
    	ISystemStatusCtrol iSSC = SystemStatusCtrolFactory.getRemoteInstance();
    	String oql = " where company='"+companyInfo.getId()
    	+ "' and systemStatus.name ="+ SystemEnum.GENERALLEDGER_VALUE;
    	PeriodInfo currentPeriod = null;
    	if (iSSC.exists(oql)) {
    		SystemStatusCtrolInfo ssc = iSSC.getSystemStatusCtrolInfo(oql);
    		if (ssc != null) {
    			currentPeriod = ssc.getCurrentPeriod();
    			if (currentPeriod != null) {
    				currentPeriod = PeriodFactory.getRemoteInstance().getPeriodInfo(new ObjectUuidPK(currentPeriod.getId()));
    				beginDate = currentPeriod.getBeginDate();
    				endDate = currentPeriod.getEndDate();
    				MsgBox.showConfirm2("当前为：会计期间："+currentPeriod+",组织为："+companyInfo.getName()+"的收入确认");
    			}
    		}
    	}else{
    		throw new EASBizException(new NumericExceptionSubItem("","组织为："+companyInfo.getName()+"，当前期间错误！"));
    	}
    	
    	
		// 获取当前月的第一天  
		Calendar cal = Calendar.getInstance();  
		cal.setTime(beginDate);
		cal.set(cal.get(Calendar.YEAR),cal.get(Calendar.MONDAY), cal.get(Calendar.DAY_OF_MONTH), 0, 0,0);
		cal.set(Calendar.DAY_OF_MONTH,cal.getActualMinimum(Calendar.DAY_OF_MONTH));
		first = cal.getTime();
		// 获取当前月的最后一天  
		cal = Calendar.getInstance();  
		cal.setTime(endDate);
		cal.set(cal.get(Calendar.YEAR),cal.get(Calendar.MONDAY), cal.get(Calendar.DAY_OF_MONTH), 0, 0,0);
		cal.set(Calendar.DAY_OF_MONTH,cal.getActualMaximum(Calendar.DAY_OF_MONTH));
		cal.set(Calendar.HOUR_OF_DAY, 24);
		last =  cal.getTime();
    	this.kDStartDate.setValue(first);
    	this.kDEndDate.setValue(last);
    }
    
    @Override
    public FilterInfo getFilterInfo() {
    	FilterInfo info = new FilterInfo();
    	FilterInfo filter = new FilterInfo();
    	FilterInfo filter2 = new FilterInfo();
    	//是否返利
    	boolean isNotShare = this.isNotShare.getSelected()== 16 ? false : true;
    	//是否已刷新凭证
    	boolean isRefVoucher=this.isRefVoucher.getSelected()==16?false:true;
    	//开始时间
    	Date startDate=(Date) this.kDStartDate.getValue();
    	//截至时间
    	Date endDate=(Date) this.kDEndDate.getValue();
    	//业务合同编号
    	String bizNumber=this.kDBizNumber.getText();
    	//供应商
    	String supplierName = this.kDSupplier.getText();
    	if(startDate!=null){
        	info.getFilterItems().add(new FilterItemInfo("startDate",startDate,CompareType.GREATER_EQUALS));
        }
        if(endDate!=null){
        	info.getFilterItems().add(new FilterItemInfo("startDate",endDate,CompareType.LESS_EQUALS));	
        }
        if(startDate!=null && endDate!=null && startDate.equals(endDate)){
        	info.getFilterItems().add(new FilterItemInfo("startDate",startDate,CompareType.EQUALS));
        }
        if(bizNumber!=null&&!"".equals(bizNumber)){
        	info.getFilterItems().add(new FilterItemInfo("number","%"+bizNumber+"%",CompareType.LIKE));
        }
        if(supplierName!=null&&!"".equals(supplierName)){
        	info.getFilterItems().add(new FilterItemInfo("suppliers","%"+supplierName+"%",CompareType.LIKE));
        }
        info.getFilterItems().add(new FilterItemInfo("isLast" ,1,CompareType.EQUALS));
        //2020-04-01 起租才能返利分摊
        info.getFilterItems().add(new FilterItemInfo("status" ,tenantStatus.START_VALUE,CompareType.EQUALS));
        
        
        if(isRefVoucher){
        
        	filter2.getFilterItems().add(new FilterItemInfo("isRefVoucher" ,1,CompareType.EQUALS));
        }
        else{
        	filter2.getFilterItems().add(new FilterItemInfo("isRefVoucher" ,0,CompareType.EQUALS));
            filter2.getFilterItems().add(new FilterItemInfo("isRefVoucher" ,null,CompareType.EQUALS));
            filter2.setMaskString("(#0 or #1 )");
        }
        
        
        //是否分摊
        if(isNotShare){
        	//filter.getFilterItems().add(new FilterItemInfo("rebate",null,CompareType.NOTEQUALS));
        	//filter.getFilterItems().add(new FilterItemInfo("rebate" ,0,CompareType.GREATER));
        	
        	filter.getFilterItems().add(new FilterItemInfo("isNotShare" ,1,CompareType.EQUALS));
        	//filter.setMaskString("((#0 and #1) or #2)");
    	}else{
    		filter.getFilterItems().add(new FilterItemInfo("rebate",null,CompareType.NOTEQUALS));
    		filter.getFilterItems().add(new FilterItemInfo("rebate" ,0,CompareType.GREATER));
    		filter.setMaskString("(#0 and #1 )");
    	}
        
        //
        
        
    	try {
			filter.mergeFilter(info, "AND");
			filter.mergeFilter(filter2, "AND");
		} catch (BOSException e) {
			e.printStackTrace();
		}
        
        return filter;
    }
}