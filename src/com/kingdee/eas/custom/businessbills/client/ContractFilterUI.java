/**
 * output package name
 */
package com.kingdee.eas.custom.businessbills.client;

import java.util.Date;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.custom.basedata.TenBizType;
import com.kingdee.eas.custom.basedata.TenBizTypeInfo;
import com.kingdee.eas.custom.bills.ContractPackageInfo;
import com.kingdee.eas.custom.businessbills.tenantStatus;
import com.kingdee.eas.framework.report.util.RptParams;
import com.kingdee.eas.scm.common.filter.CompositeFilterElement;
import com.kingdee.eas.scm.common.filter.SingleFilterElement;

/**
 * output class name
 */
public class ContractFilterUI extends AbstractContractFilterUI
{
    private static final Logger logger = CoreUIObject.getLogger(ContractFilterUI.class);
    
    /**
     * output class constructor
     */
    public ContractFilterUI() throws Exception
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
    	this.dateStart.setValue(null);
    	this.dateEnd.setValue(null);
    	this.endcontact.setVisible(false);
    }
    
    /**
     * 1.签约
     * 2.起租
     * 3.撤销
     * 4.结束
     */
    @Override
    public FilterInfo getFilterInfo() {
    	//是否起租
    	boolean isStart = this.stratcontract.getSelected()== 16 ? false: true;
    	//查询未起租项目
    	boolean isNoStart = this.isNoStart.getSelected() == 16 ? false: true;
    	//是否撤销
    	boolean isStop = this.stopcontract.getSelected() == 16 ? false: true;
    	//是否封包
    	boolean isContracting = this.contracting.getSelected() == 16 ? false: true;
    	//是否结束
    	boolean isEnd = this.endcontact.getSelected() == 16 ? false: true;
    	//是否查询出表项目
    	boolean isExport = this.exportProject.getSelected() == 16 ? false: true;
    	//查询未出表项目
    	boolean isNoExport = this.NoExportProject.getSelected() == 16 ? false: true;
    	//业务合同号
    	String bizNumber=this.txtBizNumber.getText();
    	//业务类型
    	TenBizTypeInfo bizType=   (TenBizTypeInfo)  this.prmtBizType.getValue();
    	//公司
    	CompanyOrgUnitInfo company=(CompanyOrgUnitInfo)this.prmtCompany.getValue();
    	//承租人/供应商
    	String tenOrSup = this.prmtTenOrSup.getText();
    	//资产包（合同封包）
    	ContractPackageInfo cpi  = (ContractPackageInfo)this.prmtContractPacket.getValue();
    	//开始时间
    	Date startDate=(Date) this.dateStart.getValue();
    	//截至时间
    	Date endDate=(Date) this.dateEnd.getValue();
    	
    	FilterInfo filter = new FilterInfo();
    	FilterInfo filterOr = new FilterInfo();
    	
    	//查询起租项目
    	if(isStart){
    		filter.getFilterItems().add(new FilterItemInfo("status","2"));
    		
    	}
    	//不含撤销合同
    	if(isStop){
    		filter.getFilterItems().add(new FilterItemInfo("status","3",CompareType.NOTEQUALS));
    	
    	}
    	//不含结束项目
    	if(isEnd){
    		filter.getFilterItems().add(new FilterItemInfo("status","4",CompareType.NOTEQUALS));
    	
    	}
    	//查询未起租项目
    	if(isNoStart){
    		filter.getFilterItems().add(new FilterItemInfo("status","1",CompareType.EQUALS));
    		
    	}
    	
    	//出表项目
    	if(isExport){
    		filter.getFilterItems().add(new FilterItemInfo("exportDate",null,CompareType.NOTEQUALS));
    	}
    	
    	//查询未出表项目
    	if(isNoExport){
    		filter.getFilterItems().add(new FilterItemInfo("exportDate",null,CompareType.EQUALS));
    	}
    	
    	//查询封包项目
    	if(isContracting){
       		filter.getFilterItems().add(new FilterItemInfo("packageName",null,CompareType.NOTEQUALS));
    	
    	}
    	if(bizNumber!=null&&!bizNumber.equals(""))
    	{
    		filter.getFilterItems().add(new FilterItemInfo("number","%"+bizNumber.trim()+"%",CompareType.LIKE));
    	}
    	if(bizType!=null){
    		filter.getFilterItems().add(new FilterItemInfo("bizTypeDisplay.name",bizType,CompareType.EQUALS));
    	}
    	if(company!=null){
    		filter.getFilterItems().add(new FilterItemInfo("company.id",company.getId(),CompareType.EQUALS));
    	}
    	if(cpi!=null)
    	{
    		String cp = cpi.getAssetBundleName();
    		filter.getFilterItems().add(new FilterItemInfo("packageName",cp,CompareType.EQUALS));
    	}
    	if(startDate!=null){
    		
    		filter.getFilterItems().add(new FilterItemInfo("startDate",startDate,CompareType.GREATER_EQUALS));
    	}
    	if(endDate!=null){
    		
    		filter.getFilterItems().add(new FilterItemInfo("startDate",endDate,CompareType.LESS_EQUALS));
    	}
    	
    	//承租人/供应商
    	if(tenOrSup!=null&&!"".equals(tenOrSup)){
    		filterOr.getFilterItems().add(new FilterItemInfo("tenantStr","%"+tenOrSup.trim()+"%",CompareType.LIKE));
    		filterOr.getFilterItems().add(new FilterItemInfo("suppliers","%"+tenOrSup.trim()+"%",CompareType.LIKE));
    		filterOr.setMaskString("#0 or #1");
    	}
    	
    	try {
			filter.mergeFilter(filterOr, "AND");
		} catch (BOSException e) {
			e.printStackTrace();
		}
    	return filter;
    }
    
}