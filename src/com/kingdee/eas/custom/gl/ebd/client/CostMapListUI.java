/**
 * output package name
 */
package com.kingdee.eas.custom.gl.ebd.client;

import java.awt.event.*;
import org.apache.log4j.Logger;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.common.client.UIFactoryName;
import com.kingdee.eas.framework.*;

/**
 * 费用细分所在地映射维护
 */
public class CostMapListUI extends AbstractCostMapListUI
{
    private static final Logger logger = CoreUIObject.getLogger(CostMapListUI.class);
    
    /**
     * output class constructor
     */
    public CostMapListUI() throws Exception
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

    protected String getEditUIModal() {
    	return UIFactoryName.MODEL;
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.gl.ebd.CostMapFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.gl.ebd.CostMapInfo objectValue = new com.kingdee.eas.custom.gl.ebd.CostMapInfo();
		
        return objectValue;
    }

}