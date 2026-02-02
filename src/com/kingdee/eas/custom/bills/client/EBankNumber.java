/**
 * output package name
 */
package com.kingdee.eas.custom.bills.client;

import java.awt.event.*;
import org.apache.log4j.Logger;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ctrl.kdf.table.IRow;
import com.kingdee.bos.ctrl.kdf.table.event.KDTMouseEvent;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.query.ISQLExecutor;
import com.kingdee.bos.dao.query.SQLExecutorFactory;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractEntryInfo;
import com.kingdee.eas.framework.*;
import com.kingdee.jdbc.rowset.IRowSet;

/**
 * output class name
 */
public class EBankNumber extends AbstractEBankNumber
{
    private static final Logger logger = CoreUIObject.getLogger(EBankNumber.class);
    
    /**
     * output class constructor
     */
    public EBankNumber() throws Exception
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
    	super.onLoad();
    	kDTable1.checkParsed();
    	Object param = this.getUIContext().get("bizParam");
    	if(param!=null&&"PAY".equals(param.toString())){
    		kDTable1.getColumn("eBankNumber").getStyleAttributes().setHided(false);
//    		kDTable1.getColumn("bankDate").getStyleAttributes().setHided(false);
//    		kDTable1.getColumn("amount").getStyleAttributes().setHided(false);
//    		kDTable1.getColumn("bankAccount").getStyleAttributes().setHided(false);
    		String sql = "SELECT distinct  cfebanknumber FROM CT_BIL_ReceiptManagemententry ";
    		ISQLExecutor executor = SQLExecutorFactory.getRemoteInstance(sql);
            IRowSet rs = executor.executeSQL(); 
            while (rs.next()) {
            	IRow row = kDTable1.addRow();
            	row.getCell("eBankNumber").setValue(rs.getString("cfebanknumber"));
			}
    	}else	if(param!=null&&"ADV".equals(param.toString())){
    		kDTable1.getColumn("eBankNumber").getStyleAttributes().setHided(false);
    		String sql = "SELECT distinct  cfebanknumber FROM CT_BIL_ReceiptManagemententry  where cfcosttypeid = 'IBUAAAAY1+gda64P'";
    		ISQLExecutor executor = SQLExecutorFactory.getRemoteInstance(sql);
            IRowSet rs = executor.executeSQL(); 
            while (rs.next()) {
            	IRow row = kDTable1.addRow();
            	row.getCell("eBankNumber").setValue(rs.getString("cfebanknumber"));
			}
    	}
    }

    @Override
    protected void kDTable1_tableClicked(KDTMouseEvent e) throws Exception {
    	Object param = this.getUIContext().get("bizParam");
    	if(e.getClickCount()==2){//ÐÐË«»÷ÊÂ¼þ
    		kDTable1.checkParsed();
    		if(param!=null&&"ADV".equals(param.toString())){
    				Object eBankNumber= kDTable1.getRow(e.getRowIndex()).getCell("eBankNumber").getValue();
    				this.getUIContext().put("eBankNumber", (String)eBankNumber);
    				this.uiWindow.close();
    		}
    		if(param!=null&&"PAY".equals(param.toString())){
				Object eBankNumber= kDTable1.getRow(e.getRowIndex()).getCell("eBankNumber").getValue();
				this.getUIContext().put("eBankNumber", (String)eBankNumber);
				this.uiWindow.close();
		}
    	}
    	super.kDTable1_tableClicked(e);
    }
}