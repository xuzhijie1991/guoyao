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
public class AccruedInterestListUI extends AbstractAccruedInterestListUI
{
    private static final Logger logger = CoreUIObject.getLogger(AccruedInterestListUI.class);
    
    /**
     * output class constructor
     */
    public AccruedInterestListUI() throws Exception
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
//    	txtleftCapital, txtsectionRate, txtsectionCapital, txtsectionTax, txtrateAdjust, txtcapitalAdjust, txttaxAdjust
    	ClientUtils.listNumberFormat(tblMain, new String[]{"leftCapital", "sectionRate", "sectionCapital", "sectionTax", "rateAdjust", "capitalAdjust", "taxAdjust"});
    	ClientUtils.setWidth150(tblMain, new String[]{"number", "createTime"});
    	ClientUtils.setWidth200(tblMain, new String[]{"bank.name", "company.name"});
    	ClientUtils.setWidthCustom(tblMain, new String[]{"contractNum"}, 230);
    	ClientUtils.setWidthCustom(tblMain, new String[]{"isSameIndustry", "isPledge", "isBail", "isAccrue", "currency.name", "period.number"}, 70);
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
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.gl.cf.AccruedInterestFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.gl.cf.AccruedInterestInfo objectValue = new com.kingdee.eas.custom.gl.cf.AccruedInterestInfo();
		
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