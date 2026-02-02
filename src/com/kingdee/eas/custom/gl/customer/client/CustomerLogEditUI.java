/**
 * output package name
 */
package com.kingdee.eas.custom.gl.customer.client;

import java.awt.event.*;

import org.apache.log4j.Logger;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.framework.*;

/**
 * output class name
 */
public class CustomerLogEditUI extends AbstractCustomerLogEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(CustomerLogEditUI.class);
    
    /**
     * output class constructor
     */
    public CustomerLogEditUI() throws Exception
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
    	super.onLoad();
    	pkcallDate.setTimeEnabled(true);
    	
		this.actionAddNew.setVisible(false);
		this.actionAddNew.setEnabled(false);

		this.actionEdit.setVisible(false);
		this.actionEdit.setEnabled(false);

        this.actionRemove.setVisible(false);
        this.actionRemove.setEnabled(false);
        
        impBut.setVisible(false);

    }
    
    //手工同步
    protected void impBut_actionPerformed(ActionEvent e) throws Exception {

    	
    }
    
	@Override
	public void actionAddNew_actionPerformed(ActionEvent e) throws Exception {
		//super.actionAddNew_actionPerformed(e);
	}


	@Override
	public void actionEdit_actionPerformed(ActionEvent e) throws Exception {
		//		super.actionEdit_actionPerformed(e);
	}


	@Override
	public void actionRemove_actionPerformed(ActionEvent e) throws Exception {
		//		super.actionRemove_actionPerformed(e);
	}

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.gl.customer.CustomerLogFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.gl.customer.CustomerLogInfo objectValue = new com.kingdee.eas.custom.gl.customer.CustomerLogInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));
		
        return objectValue;
    }

}