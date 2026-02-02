/**
 * output package name
 */
package com.kingdee.eas.custom.gl.cf.basedata.client;

import java.awt.event.*;
import org.apache.log4j.Logger;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.framework.*;

/**
 * output class name
 */
public class ActProVoucherFieldMappingListUI extends AbstractActProVoucherFieldMappingListUI
{
    private static final Logger logger = CoreUIObject.getLogger(ActProVoucherFieldMappingListUI.class);
    
    /**
     * output class constructor
     */
    public ActProVoucherFieldMappingListUI() throws Exception
    {
        super();
    }
    
    @Override
    public void onLoad() throws Exception {
    	// TODO Auto-generated method stub
    	super.onLoad();

    	tblMain.getColumn("number").setWidth(200);
		tblMain.getColumn("name").setWidth(200);
		tblMain.getColumn("createTime").setWidth(200);
		tblMain.getColumn("simpleName").getStyleAttributes().setHided(true);
		tblMain.getColumn("lastUpdateTime").getStyleAttributes().setHided(true);
		tblMain.getColumn("simpleName").getStyleAttributes().setHided(true);
		tblMain.getColumn("lastUpdateTime").getStyleAttributes().setHided(true);
		tblMain.getColumn("description").getStyleAttributes().setHided(true);
		tblMain.getColumn("lastUpdateUser.name").getStyleAttributes().setHided(
				true);
		
		tblMain.getColumn("field").setWidth(400);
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
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.gl.cf.basedata.ActProVoucherFieldMappingFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.gl.cf.basedata.ActProVoucherFieldMappingInfo objectValue = new com.kingdee.eas.custom.gl.cf.basedata.ActProVoucherFieldMappingInfo();
		
        return objectValue;
    }

}