/**
 * output package name
 */
package com.kingdee.eas.custom.gl.cf.basedata.client;

import java.awt.event.*;
import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ui.face.IUIWindow;
import com.kingdee.bos.ui.face.UIException;
import com.kingdee.bos.ui.face.UIFactory;
import com.kingdee.bos.ctrl.swing.KDButton;
import com.kingdee.bos.ctrl.swing.KDDialog;
import com.kingdee.bos.ctrl.swing.KDWorkButton;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.common.client.OprtState;
import com.kingdee.eas.common.client.UIFactoryName;
import com.kingdee.eas.framework.*;
import com.kingdee.eas.util.client.EASResource;

/**
 * output class name
 */
public class LoanKindListUI extends AbstractLoanKindListUI
{
    private static final Logger logger = CoreUIObject.getLogger(LoanKindListUI.class);
    
    private KDWorkButton btnCheckTemplete = new KDWorkButton();
    
    /**
     * output class constructor
     */
    public LoanKindListUI() throws Exception
    {
        super();
        
        
        btnCheckTemplete.setVisible(true);
        btnCheckTemplete.setEnabled(true);
        btnCheckTemplete.setName("btnCheck");
        btnCheckTemplete.setText("校验预制证模板");
        btnCheckTemplete.setIcon(EASResource.getIcon("imgTbtn_view"));
        btnCheckTemplete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				checkTemplete();
			}
		});
    }
    private void checkTemplete() {
		// TODO Auto-generated method stub
    	Map uiContext = new HashMap();
		uiContext.put("Owner", this);
		IUIWindow window = null;
		try {
			window = UIFactory.createUIFactory(UIFactoryName.MODEL).create(
					"com.kingdee.eas.custom.gl.cf.basedata.client.CheckTempleteUI", uiContext, null, OprtState.VIEW);
			if (window instanceof KDDialog) {
				((KDDialog) window).setResizable(true);
			}
		} catch (UIException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		if (window != null) {
			window.show();
		}
	}
    @Override
    public void onLoad() throws Exception {
    	// TODO Auto-generated method stub
    	super.onLoad();

    	tblMain.getColumn("number").setWidth(200);
		tblMain.getColumn("name").setWidth(200);
		tblMain.getColumn("createTime").setWidth(200);
		tblMain.getColumn("simpleName").getStyleAttributes().setHided(true);
		tblMain.getColumn("lastUpdateTime").getStyleAttributes().setHided(true);
		tblMain.getColumn("simpleName").getStyleAttributes().setHided(true);
		tblMain.getColumn("lastUpdateTime").getStyleAttributes().setHided(true);
		tblMain.getColumn("description").getStyleAttributes().setHided(true);
		tblMain.getColumn("lastUpdateUser.name").getStyleAttributes().setHided(
				true);
		
//		tblMain.getColumn("field").setWidth(400);
    }
    
    @Override
	public void initUIToolBarLayout() {
		// TODO Auto-generated method stub
		super.initUIToolBarLayout();
		this.toolBar.add(btnCheckTemplete);
		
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
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.gl.cf.basedata.LoanKindFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.gl.cf.basedata.LoanKindInfo objectValue = new com.kingdee.eas.custom.gl.cf.basedata.LoanKindInfo();
		
        return objectValue;
    }

}