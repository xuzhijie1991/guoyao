/**
 * output package name
 */
package com.kingdee.eas.custom.gl.newfb.basedata.client;

import java.awt.event.*;
import org.apache.log4j.Logger;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.custom.businessbills.InterfaceLogCollection;
import com.kingdee.eas.custom.businessbills.InterfaceLogFactory;
import com.kingdee.eas.custom.gl.newfb.basedata.VoucherInterfaceLogCollection;
import com.kingdee.eas.custom.gl.newfb.basedata.VoucherInterfaceLogFactory;
import com.kingdee.eas.framework.*;

/**
 * output class name
 */
public class VoucherInterfaceLogEditUI extends AbstractVoucherInterfaceLogEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(VoucherInterfaceLogEditUI.class);
    
    /**
     * output class constructor
     */
    public VoucherInterfaceLogEditUI() throws Exception
    {
        super();
    }
    @Override
    public void onLoad() throws Exception {

    	txtparams.setMaxLength(1000000000);
    	txtrequest.setMaxLength(1000000000);
    	txtresponse.setMaxLength(1000000000);
    	// TODO Auto-generated method stub
    	super.onLoad();
    }
    /**
     * output loadFields method
     */
    public void loadFields()
    {
        super.loadFields();
        byte[] paramsFile = null; 
        byte[] requestFile=null;
        byte[] reasonFile=null;
        if(this.editData.getId()!=null){
        	try{
        		 VoucherInterfaceLogCollection ic=  VoucherInterfaceLogFactory.getRemoteInstance().getVoucherInterfaceLogCollection("where id='"+this.editData.getId()+"'");
        		if(ic.size()>0){
        			paramsFile=ic.get(0).getParams();
        			requestFile=ic.get(0).getRequest();
        			reasonFile = ic.get(0).getResponse();
        		}
        	}catch(Exception e){};
        
        	
        if(paramsFile!=null)
        { 
          txtparams.setText(file2String(paramsFile));
        
        }
        if(requestFile!=null)
        { 
          txtrequest.setText(file2String(requestFile));
        
        }
        if(reasonFile!=null)
        { 
          txtresponse.setText(file2String(reasonFile));
        
        }
        }
        
    }

    /**
     * output storeFields method
     */
    public void storeFields()
    {
        super.storeFields();
    }
        

        
    public static String file2String(byte[] file) {

		String str = null;
		try {
			str = new String(file, "GBK");
		} catch (Exception e) {
		}
		return str;
	}
    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.gl.newfb.basedata.VoucherInterfaceLogFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.gl.newfb.basedata.VoucherInterfaceLogInfo objectValue = new com.kingdee.eas.custom.gl.newfb.basedata.VoucherInterfaceLogInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));
		
        return objectValue;
    }

}