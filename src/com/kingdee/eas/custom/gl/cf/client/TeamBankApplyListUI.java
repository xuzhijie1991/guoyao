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
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.commonutil.utils.ClientUtils;

/**
 * output class name
 */
public class TeamBankApplyListUI extends AbstractTeamBankApplyListUI
{
    private static final Logger logger = CoreUIObject.getLogger(TeamBankApplyListUI.class);
    
    /**
     * output class constructor
     */
    public TeamBankApplyListUI() throws Exception
    {
        super();
    }
    @Override
    public void onLoad() throws Exception {
    	// TODO Auto-generated method stub
    	super.onLoad();
    	ClientUtils.listNumberFormat(tblMain, new String[]{"amount", "loanAmount"});
    	
    	ClientUtils.setWidth150(tblMain, new String[]{"number", "createTime", "bank.name"});
    	ClientUtils.setWidth200(tblMain, new String[]{"contractNum", "account.name", "accountNum", "company.name", "loanNum", "tbName"});
    	ClientUtils.setWidthCustom(tblMain, new String[] { "isSameIndustry",
				"isPledge", "isBail", "period.number", "isAccrue", "currency.name", "loanType", "loanKind" }, 70);
    	ClientUtils.setWidthCustom(tblMain, new String[] { "leaderBank.name" }, 230);
    }
    /**
     * output storeFields method
     */
    public void storeFields()
    {
        super.storeFields();
    }
    @Override
    protected void beforeExcutQuery(EntityViewInfo arg0) {
    	// TODO Auto-generated method stub
    	SorterItemInfo sorter = new SorterItemInfo("createTime");
    	sorter.setSortType(SortType.DESCEND);
    	arg0.getSorter().add(sorter);
    	super.beforeExcutQuery(arg0);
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
        return com.kingdee.eas.custom.gl.cf.TeamBankApplyFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.gl.cf.TeamBankApplyInfo objectValue = new com.kingdee.eas.custom.gl.cf.TeamBankApplyInfo();
		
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