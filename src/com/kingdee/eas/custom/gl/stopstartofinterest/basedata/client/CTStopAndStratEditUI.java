/**
 * output package name
 */
package com.kingdee.eas.custom.gl.stopstartofinterest.basedata.client;

import java.awt.event.*;
import org.apache.log4j.Logger;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.framework.*;

/**
 * output class name
 */
public class CTStopAndStratEditUI extends AbstractCTStopAndStratEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(CTStopAndStratEditUI.class);
    
    /**
     * output class constructor
     */
    public CTStopAndStratEditUI() throws Exception
    {
        super();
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

    @Override
	public void onLoad() throws Exception {
		// TODO Auto-generated method stub
		super.onLoad();
    	this.actionAddNew.setVisible(false);
    	this.actionEdit.setVisible(false);
    	this.actionRemove.setVisible(false);
    	this.actionCopy.setVisible(false);
//    	this.actionSave.setVisible(false);
    	this.actionSubmit.setVisible(false);
	}

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.gl.stopstartofinterest.basedata.CTStopAndStratFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.gl.stopstartofinterest.basedata.CTStopAndStratInfo objectValue = new com.kingdee.eas.custom.gl.stopstartofinterest.basedata.CTStopAndStratInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));
		
        return objectValue;
    }

}