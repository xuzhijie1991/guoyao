/**
 * output package name
 */
package com.kingdee.eas.custom.gl.bizupdate.basedata.client;

import java.awt.event.*;
import java.sql.Blob;
import java.sql.Clob;

import org.apache.log4j.Logger;

import com.kingdee.bos.metadata.IMetaDataPK;
import com.kingdee.bos.metadata.MetaDataPK;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.base.core.SqlResult;
import com.kingdee.eas.custom.demo.CWFunFacade;
import com.kingdee.eas.custom.demo.CWFunFacadeFactory;
import com.kingdee.eas.fm.common.FMIsqlFacadeFactory;
import com.kingdee.eas.framework.*;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.jdbc.rowset.IRowSet;

/**
 * output class name
 */
public class SourceSysListUI extends AbstractSourceSysListUI
{
    private static final Logger logger = CoreUIObject.getLogger(SourceSysListUI.class);
    
    /**
     * output class constructor
     */
    public SourceSysListUI() throws Exception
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

    /**
     * output tblMain_tableClicked method
     */
    protected void tblMain_tableClicked(com.kingdee.bos.ctrl.kdf.table.event.KDTMouseEvent e) throws Exception
    {
        super.tblMain_tableClicked(e);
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
        return com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysInfo objectValue = new com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysInfo();
		
        return objectValue;
    }
    @Override
    public void setMainQueryPK(IMetaDataPK queryPK) {
    	// TODO Auto-generated method stub
    	this.mainQueryPK = new MetaDataPK("com.kingdee.eas.custom.gl.bizupdate.basedata.app", "SourceSysNoEntryQuery");
    }
    @Override
    public IMetaDataPK getMainQueryPK() {
//    	com.kingdee.eas.custom.gl.bizupdate.basedata.app.SourceSysNoEntryQuery
    	// TODO Auto-generated method stub
    	return  new MetaDataPK("com.kingdee.eas.custom.gl.bizupdate.basedata.app", "SourceSysNoEntryQuery");
    }
	
}