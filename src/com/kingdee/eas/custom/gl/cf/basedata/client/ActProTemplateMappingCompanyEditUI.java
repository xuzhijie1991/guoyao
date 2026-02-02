/**
 * output package name
 */
package com.kingdee.eas.custom.gl.cf.basedata.client;

import java.awt.event.*;
import org.apache.log4j.Logger;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ctrl.extendcontrols.KDBizMultiLangBox;
import com.kingdee.bos.ctrl.swing.KDFormattedTextField;
import com.kingdee.bos.ctrl.swing.KDTextField;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.cm.common.client.ClientUtils;
import com.kingdee.eas.framework.*;

/**
 * output class name
 */
public class ActProTemplateMappingCompanyEditUI extends AbstractActProTemplateMappingCompanyEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(ActProTemplateMappingCompanyEditUI.class);
    
    /**
     * output class constructor
     */
    public ActProTemplateMappingCompanyEditUI() throws Exception
    {
        super();
    }
    /**
     * output loadFields method
     */
    public void loadFields()
    {
        super.loadFields();
        ClientUtils.setEnable(false, new KDTextField[]{txtNumber});
     	ClientUtils.setEnable(false, new KDBizMultiLangBox[]{txtName});
    }

    @Override
    public void onLoad() throws Exception {
    	// TODO Auto-generated method stub
    	super.onLoad();
    	prmttemplate.setQueryInfo("com.kingdee.eas.custom.basedata.app.PrefabricatedCertMappingNotEntryQuery");
    }
    /**
     * output storeFields method
     */
    public void storeFields()
    {
        super.storeFields();
    }
    

    /**
     * output actionMsgFormat_actionPerformed
     */
    public void actionMsgFormat_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionMsgFormat_actionPerformed(e);
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.gl.cf.basedata.ActProTemplateMappingCompanyFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.gl.cf.basedata.ActProTemplateMappingCompanyInfo objectValue = new com.kingdee.eas.custom.gl.cf.basedata.ActProTemplateMappingCompanyInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));
		
        return objectValue;
    }

}