/**
 * output package name
 */
package com.kingdee.eas.custom.bills.client;

import java.awt.event.*;
import java.util.Date;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.basedata.TenBizTypeInfo;
import com.kingdee.eas.framework.*;
import com.kingdee.util.NumericExceptionSubItem;

/**
 * output class name
 */
public class IncomeSummaryFilterUI extends AbstractIncomeSummaryFilterUI
{
    private static final Logger logger = CoreUIObject.getLogger(IncomeSummaryFilterUI.class);
    
    /**
     * output class constructor
     */
    public IncomeSummaryFilterUI() throws Exception
    {
        super();
    }
    
    
    @Override
    public void onLoad() throws Exception {
    	// TODO Auto-generated method stub
    	super.onLoad();
    	this.kDStartDate.setValue(null);
        this.kDEndDate.setValue(null);
        this.kDIncomeType.setSelectedItem(null);
        this.kDCompany.setDisplayFormat("$number$");
        if(this.getUIContext().containsKey("incomeDis")){
        	this.isDifference.setVisible(false);
        	this.isEnd.setVisible(false);
        	this.kdCheckNumber0.setVisible(true);
        }else{
        	//收入汇总时，期间改为承租人
        	this.period.setBoundLabelText("承租人");
        	this.kdCheckNumber0.setVisible(false);
        }
    }
    
    /**
     * output storeFields method
     */
    public void storeFields()
    {
        super.storeFields();
        
    }
    
    /**
     * 自定义过滤条件
     */
    @Override
    public FilterInfo getFilterInfo() {
    	FilterInfo filter = new FilterInfo();
    	FilterInfo info = new FilterInfo();
    	//是否停息
    	boolean isEnd = this.isEnd.getSelected()== 16 ? false : true;
    	//是否存在差异
    	boolean isDifference = this.isDifference.getSelected()== 16 ? false : true;
    	//收入分布小于0
    	boolean isNumber0 = this.kdCheckNumber0.getSelected()== 16 ? false : true;
    	//如果合同状态是停息
    	if(isEnd){
    		filter.getFilterItems().add(new FilterItemInfo("status","0",CompareType.EQUALS));
    	}
    	//公司
    	CompanyOrgUnitInfo company=(CompanyOrgUnitInfo)this.kDCompany.getValue();
    	//业务类型
    	TenBizTypeInfo bizType=   (TenBizTypeInfo)  this.kDBizType.getValue();
    	//开始时间
    	Date startDate=(Date) this.kDStartDate.getValue();
    	//截至时间
    	Date endDate=(Date) this.kDEndDate.getValue();
    	//业务合同编号
    	String bizNumber=this.kDBizNumber.getText();
    	//期间
    	String period = this.kDPeriod.getText();
    	//收入类型
    	com.kingdee.eas.custom.businessbills.incomeType incomeTypeObj = (com.kingdee.eas.custom.businessbills.incomeType) this.kDIncomeType.getSelectedItem();
    	int incomeType = this.kDIncomeType.getSelectedIndex();
    	//如果存在差异
    	if(isDifference){
    		filter.getFilterItems().add(new FilterItemInfo("difference",null,CompareType.NOTEQUALS));
    		filter.getFilterItems().add(new FilterItemInfo("difference",0.009,CompareType.GREATER));//过滤调整：2020-11-27 差异超过0.009的时候才显示 Add  By weishengli
    		filter.getFilterItems().add(new FilterItemInfo("departureDate",null,CompareType.EQUALS));
    		filter.getFilterItems().add(new FilterItemInfo("status","0",CompareType.NOTEQUALS));
    	}
    	if(company!=null){
    		info.getFilterItems().add(new FilterItemInfo("company.id",company.getId(),CompareType.EQUALS));
    	}
    	if(bizType!=null){
    		if(this.getUIContext().containsKey("incomeDis")){
    			info.getFilterItems().add(new FilterItemInfo("entrys.bizType.name",bizType,CompareType.EQUALS));
    		}else{
    			info.getFilterItems().add(new FilterItemInfo("bizType.name",bizType,CompareType.EQUALS));
    		}
    	}

        if(startDate!=null){
        	if(this.getUIContext().containsKey("incomeDis")){
        		info.getFilterItems().add(new FilterItemInfo("entrys.startDate",startDate,CompareType.GREATER_EQUALS));
        	}else{
        		info.getFilterItems().add(new FilterItemInfo("startDate",startDate,CompareType.GREATER_EQUALS));
        	}
        }
        if(endDate!=null){
        	if(this.getUIContext().containsKey("incomeDis")){
        		info.getFilterItems().add(new FilterItemInfo("entrys.startDate",endDate,CompareType.LESS_EQUALS));
        	}else{
        		info.getFilterItems().add(new FilterItemInfo("startDate",endDate,CompareType.LESS_EQUALS));
        	}
        }
        if(!period.equals("")&&period!=null){
        	//期间过滤查询
        	if(this.getUIContext().containsKey("incomeDis")){
        		info.getFilterItems().add(new FilterItemInfo("entrys.period","%"+period.trim()+"%",CompareType.LIKE));
        	}else{
        		//如果是收入汇总、期间过滤改为过滤承租人
        		info.getFilterItems().add(new FilterItemInfo("tenant.name","%"+period.trim()+"%",CompareType.LIKE));
        	}
        }
        if(!bizNumber.equals("")&&bizNumber!=null){
        	info.getFilterItems().add(new FilterItemInfo("bizNumber.number","%"+bizNumber.trim()+"%",CompareType.LIKE));
        }
        if(incomeTypeObj!=null&&incomeType!=3){
        	if(this.getUIContext().containsKey("incomeDis")){
        		info.getFilterItems().add(new FilterItemInfo("entrys.incomeType",incomeType,CompareType.EQUALS));
        	}else{
        		info.getFilterItems().add(new FilterItemInfo("incomeType",incomeType,CompareType.EQUALS));
        	}
        }
    	filter.getFilterItems().add(new FilterItemInfo("noTaxAmount",null,CompareType.NOTEQUALS));
    	filter.getFilterItems().add(new FilterItemInfo("adjustAmount",null,CompareType.NOTEQUALS));
    	filter.getFilterItems().add(new FilterItemInfo("difference",null,CompareType.NOTEQUALS));
    	filter.getFilterItems().add(new FilterItemInfo("distributionSum",null,CompareType.NOTEQUALS));
    	filter.getFilterItems().add(new FilterItemInfo("noTaxAmount",0,CompareType.NOTEQUALS));
    	filter.getFilterItems().add(new FilterItemInfo("adjustAmount",0,CompareType.NOTEQUALS));
    	filter.getFilterItems().add(new FilterItemInfo("difference",0,CompareType.NOTEQUALS));
    	filter.getFilterItems().add(new FilterItemInfo("distributionSum",0,CompareType.NOTEQUALS));
    	//收入分布小于0
    	if(isNumber0){
    		info.getFilterItems().add(new FilterItemInfo("entrys.distributionSum",0,CompareType.LESS));
    	}
    	if(isEnd&&isDifference){
    		filter.setMaskString("#0 and #1 and #2 and #3 and #4 and ((#5 or #6 or #7 or #8) and (#9 or #10 or #11 or #12))");
    	}else if(isEnd){	
    		filter.setMaskString("#0 and ((#1 or #2 or #3 or #4) and (#5 or #6 or #7 or #8))");
    	}else if(isDifference){
    		filter.setMaskString("(#0 and #1 and #2 and #3) and ((#4 or #5 or #6 or #7) and (#8 or #9 or #10 or #11))");
    	}else{
    		filter.setMaskString("(#0 or #1 or #2 or #3) and (#4 or #5 or #6 or #7)");
    	}
    	try {
			filter.mergeFilter(info, "AND");
		} catch (BOSException e) {
			e.printStackTrace();
		}
		if(this.getUIContext().containsKey("incomeDis")){
			return info;
		}else{
			return filter;
		}
    }

}