/**
 * output package name
 */
package com.kingdee.eas.custom.bills.client;

import java.awt.event.*;
import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.custom.basedata.BankAccountInfo;
import com.kingdee.eas.framework.*;

/**
 * output class name
 */
public class AdvanceFilterUI extends AbstractAdvanceFilterUI
{
    private static final Logger logger = CoreUIObject.getLogger(AdvanceFilterUI.class);
    
    /**
     * output class constructor
     */
    public AdvanceFilterUI() throws Exception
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
    public FilterInfo getFilterInfo() {
    	FilterInfo filter = new FilterInfo();
    	FilterInfo filter2 = new FilterInfo();
    	//退款
    	boolean isTk = this.kDTk.getSelected()== 16 ? false: true;
    	//保证金
    	boolean isbalance = this.kDIsbalance.getSelected()== 16 ? false: true;
    	
    	
    	//业务合同编号
    	String bizNumber=this.kDBizNumber.getText();
    	//网银编码
    	String eBankNumber = this.KDENumber.getText();
    	//供应商
    	String supplierNumber=this.txtSupplier.getText();
    	
    	//银行编码
    	BankAccountInfo bankInfo = (BankAccountInfo)this.prmtBank.getValue();
    	
    	if(isTk){
    		filter.getFilterItems().add(new FilterItemInfo("entrys.costType.number","KXLX_16",CompareType.EQUALS));
    	}
    	if(bizNumber!=null&&!"".equals(bizNumber)){
    		filter.getFilterItems().add(new FilterItemInfo("entrys.bizNumber.number","%"+bizNumber.trim()+"%",CompareType.LIKE));
    	}
    	if(eBankNumber!=null&&!"".equals(eBankNumber)){
    		filter.getFilterItems().add(new FilterItemInfo("entrys.eBankNumber","%"+eBankNumber.trim()+"%",CompareType.LIKE));
    	}
    	if(supplierNumber!=null&&!"".equals(supplierNumber)){
    		filter.getFilterItems().add(new FilterItemInfo("entrys.supplier.name","%"+supplierNumber.trim()+"%",CompareType.LIKE));	
    	}
  	  //  if(bankNumber!=null&&!"".equals(bankNumber)){
    //		filter.getFilterItems().add(new FilterItemInfo("entrys.bankAccountName.name","%"+bankNumber.trim()+"%",CompareType.LIKE));	
		
    //	}
  	    
    	if(bankInfo!=null){
    		filter.getFilterItems().add(new FilterItemInfo("entrys.bankAccountName.id",bankInfo.getId(),CompareType.EQUALS));
    	}
  	    
    	if(isbalance){
    		filter2.getFilterItems().add(new FilterItemInfo("entrys.isBalance",null,CompareType.EQUALS));
    		filter2.getFilterItems().add(new FilterItemInfo("entrys.isBalance","0",CompareType.EQUALS));
    		filter2.setMaskString("#0 OR #1");
    	}
    	
    	try {
			filter.mergeFilter(filter2, "AND");
		} catch (BOSException e) {
			e.printStackTrace();
		}
		
    	return filter;
    }
    /**
     * output kDIsbalance_actionPerformed method
     */
    protected void kDIsbalance_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
        super.kDIsbalance_actionPerformed(e);
    }

}