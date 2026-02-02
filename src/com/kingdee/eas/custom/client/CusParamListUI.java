/**
 * output package name
 */
package com.kingdee.eas.custom.client;

import java.awt.event.*;
import org.apache.log4j.Logger;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.framework.*;

/**
 * output class name
 */
public class CusParamListUI extends AbstractCusParamListUI
{
    private static final Logger logger = CoreUIObject.getLogger(CusParamListUI.class);
    
    /**
     * output class constructor
     */
    public CusParamListUI() throws Exception
    {
        super();
    }
    
    protected boolean isIgnoreCUFilter() {
        return true;
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.CusParamFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.CusParamInfo objectValue = new com.kingdee.eas.custom.CusParamInfo();
		
        return objectValue;
    }

}