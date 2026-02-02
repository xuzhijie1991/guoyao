/**
 * output package name
 */
package com.kingdee.eas.custom.gl.cf.client;

import java.awt.event.*;
import org.apache.log4j.Logger;

import com.kingdee.bos.metadata.data.SortType;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SorterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.commonutil.utils.ClientUtils;
import com.kingdee.eas.framework.*;

/**
 * output class name
 */
public class QuotaLimitListUI extends AbstractQuotaLimitListUI
{
    private static final Logger logger = CoreUIObject.getLogger(QuotaLimitListUI.class);
    
    /**
     * output class constructor
     */
    public QuotaLimitListUI() throws Exception
    {
        super();
    }
    @Override
    protected void beforeExcutQuery(EntityViewInfo arg0) {
    	// TODO Auto-generated method stub
    	SorterItemInfo sorter = new SorterItemInfo("createTime");
    	sorter.setSortType(SortType.DESCEND);
    	arg0.getSorter().add(sorter);
    	super.beforeExcutQuery(arg0);
    }
    @Override
    public void onLoad() throws Exception {
    	// TODO Auto-generated method stub
    	super.onLoad();
//    	txtactAmountRI, txttaxLimit
    	ClientUtils.listNumberFormat(tblMain, new String[]{"actAmountRI", "taxLimit"});
    	ClientUtils.setWidth150(tblMain, new String[]{"number", "createTime"});
    	ClientUtils.setWidth200(tblMain, new String[]{"bank.name", "accountRI.name", "bankRI.name", "accountNumRI", "company.name"});
    	ClientUtils.setWidthCustom(tblMain, new String[]{"contractNum"}, 230);
    	ClientUtils.setWidthCustom(tblMain, new String[]{"isSameIndustry", "isPledge", "isBail", "isAccrue", "rate", "loanType", "period.number"}, 70);
    }
    /**
     * output storeFields method
     */
    public void storeFields()
    {
        super.storeFields();
    }

    /**
     * output tblMain_tableClicked method
     */
    protected void tblMain_tableClicked(com.kingdee.bos.ctrl.kdf.table.event.KDTMouseEvent e) throws Exception
    {
        super.tblMain_tableClicked(e);
    }

    /**
     * output tblMain_tableSelectChanged method
     */
    protected void tblMain_tableSelectChanged(com.kingdee.bos.ctrl.kdf.table.event.KDTSelectEvent e) throws Exception
    {
        super.tblMain_tableSelectChanged(e);
    }

    /**
     * output menuItemImportData_actionPerformed method
     */
    protected void menuItemImportData_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
        super.menuItemImportData_actionPerformed(e);
    }

  

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.gl.cf.QuotaLimitFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.gl.cf.QuotaLimitInfo objectValue = new com.kingdee.eas.custom.gl.cf.QuotaLimitInfo();
		
        return objectValue;
    }
	@Override
	protected FilterInfo getDefaultFilterForQuery() {
		FilterInfo filter = new FilterInfo();
    	CompanyOrgUnitInfo companyFI = SysContext.getSysContext().getCurrentFIUnit();
    	String id=companyFI.getId().toString();
    	String longNumber = companyFI.getLongNumber().toString()+"%";
    	//是否是虚体 
    	//是：true 否：false 
    	if(!companyFI.isIsBizUnit()){
    		filter.getFilterItems().add(new FilterItemInfo("company.longNumber" ,longNumber , CompareType.LIKE));
    	}else{
    		filter.getFilterItems().add(new FilterItemInfo("company.id" ,id , CompareType.EQUALS));
    	}
    	return filter;
	}
}