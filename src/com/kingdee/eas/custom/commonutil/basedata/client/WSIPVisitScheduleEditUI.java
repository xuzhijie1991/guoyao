/**
 * output package name
 */
package com.kingdee.eas.custom.commonutil.basedata.client;

import java.awt.event.*;
import org.apache.log4j.Logger;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.framework.*;
import com.kingdee.bos.ctrl.kdf.table.KDTable;

/**
 * output class name
 */
public class WSIPVisitScheduleEditUI extends AbstractWSIPVisitScheduleEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(WSIPVisitScheduleEditUI.class);
    
    /**
     * output class constructor
     */
    public WSIPVisitScheduleEditUI() throws Exception
    {
        super();
    }
    @Override
    public void onLoad() throws Exception {
    	// TODO Auto-generated method stub
    	super.onLoad();
    	this.actionSave.setVisible(false);
    	this.actionSubmit.setVisible(false);
    	this.actionAddNew.setVisible(false);
		this.actionAddNew.setEnabled(false);

		this.actionEdit.setVisible(false);
		this.actionEdit.setEnabled(false);

		this.actionRemove.setVisible(false);
		this.actionRemove.setEnabled(false);
		
		this.actionCopy.setVisible(false);
		this.actionCopy.setEnabled(false);
		
		this.actionCopyFrom.setVisible(false);
		this.actionCopyFrom.setEnabled(false);
		
		this.actionCreateFrom.setVisible(false);
		this.actionCreateFrom.setEnabled(false);
		
		this.actionCreateTo.setVisible(false);
		this.actionCreateTo.setEnabled(false);
    }
    /**
     * output loadFields method
     */
    public void loadFields()
    {
        super.loadFields();
    }

    /**
     * output storeFields method
     */
    public void storeFields()
    {
        super.storeFields();
    }

    /**
     * output btnAddLine_actionPerformed method
     */
    protected void btnAddLine_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
        super.btnAddLine_actionPerformed(e);
    }

    /**
     * output menuItemEnterToNextRow_itemStateChanged method
     */
    protected void menuItemEnterToNextRow_itemStateChanged(java.awt.event.ItemEvent e) throws Exception
    {
        super.menuItemEnterToNextRow_itemStateChanged(e);
    }

   
    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.commonutil.basedata.WSIPVisitScheduleFactory.getRemoteInstance();
    }

    /**
     * output createNewDetailData method
     */
    protected IObjectValue createNewDetailData(KDTable table)
    {
		
        return null;
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.commonutil.basedata.WSIPVisitScheduleInfo objectValue = new com.kingdee.eas.custom.commonutil.basedata.WSIPVisitScheduleInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));
		
        return objectValue;
    }

}