/**
 * output package name
 */
package com.kingdee.eas.custom.bills.client;

import java.awt.event.*;
import org.apache.log4j.Logger;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.framework.*;

/**
 * output class name
 */
public class StopStatusUI extends AbstractStopStatusUI
{
    private static final Logger logger = CoreUIObject.getLogger(StopStatusUI.class);
    
    /**
     * output class constructor
     */
    public StopStatusUI() throws Exception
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
	protected IObjectValue createNewData() {
		return null;
	}

	@Override
	protected ICoreBase getBizInterface() throws Exception {
		return null;
	}

}