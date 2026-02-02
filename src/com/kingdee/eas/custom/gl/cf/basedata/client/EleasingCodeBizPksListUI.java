/**
 * output package name
 */
package com.kingdee.eas.custom.gl.cf.basedata.client;

import java.awt.event.*;
import org.apache.log4j.Logger;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ui.face.ItemAction;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.custom.commonutil.utils.ClientUtils;
import com.kingdee.eas.custom.gl.cf.utils.CFBillCommonUtil;
import com.kingdee.eas.framework.*;

/**
 * output class name
 */
public class EleasingCodeBizPksListUI extends AbstractEleasingCodeBizPksListUI
{
    private static final Logger logger = CoreUIObject.getLogger(EleasingCodeBizPksListUI.class);
    
    /**
     * output class constructor
     */
    public EleasingCodeBizPksListUI() throws Exception
    {
        super();
    }

    @Override
    public void onLoad() throws Exception {
    	// TODO Auto-generated method stub
    	super.onLoad();
    	ItemAction[] actionBtns = new ItemAction[] { this.actionAttachment,
				this.actionAddNew, this.actionEdit, this.actionRemove, 
				this.actionCreateTo, this.actionTraceUp, this.actionTraceDown,
				this.actionWorkFlowG, this.actionAuditResult};
		ClientUtils.removeBtn(actionBtns);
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
     * output tblMain_tableSelectChanged method
     */
    protected void tblMain_tableSelectChanged(com.kingdee.bos.ctrl.kdf.table.event.KDTSelectEvent e) throws Exception
    {
        super.tblMain_tableSelectChanged(e);
    }

   

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.gl.cf.basedata.EleasingCodeBizPksFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.gl.cf.basedata.EleasingCodeBizPksInfo objectValue = new com.kingdee.eas.custom.gl.cf.basedata.EleasingCodeBizPksInfo();
		
        return objectValue;
    }

}