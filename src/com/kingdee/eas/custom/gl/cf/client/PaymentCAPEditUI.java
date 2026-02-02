/**
 * output package name
 */
package com.kingdee.eas.custom.gl.cf.client;

import java.awt.event.*;
import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ui.face.IUIWindow;
import com.kingdee.bos.ui.face.UIException;
import com.kingdee.bos.ui.face.UIFactory;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.common.client.OprtState;
import com.kingdee.eas.common.client.UIFactoryName;
import com.kingdee.eas.custom.commonutil.utils.ClientUtils;
import com.kingdee.eas.custom.gl.cf.PaymentCAPEntryInfo;
import com.kingdee.eas.framework.*;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.bos.ctrl.kdf.table.IRow;
import com.kingdee.bos.ctrl.kdf.table.KDTable;
import com.kingdee.bos.ctrl.kdf.table.util.KDTableUtil;
import com.kingdee.bos.ctrl.swing.KDDialog;
import com.kingdee.bos.ctrl.swing.KDWorkButton;

/**
 * output class name
 */
public class PaymentCAPEditUI extends AbstractPaymentCAPEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(PaymentCAPEditUI.class);
    private KDWorkButton btnViewDeails = new KDWorkButton();
    /**
     * output class constructor
     */
    public PaymentCAPEditUI() throws Exception
    {
        super();
        btnViewDeails.setVisible(true);
        btnViewDeails.setEnabled(true);
        btnViewDeails.setName("btnViewDeails");
        btnViewDeails.setText("查看分摊明细");
        btnViewDeails.setIcon(EASResource.getIcon("imgTbtn_view"));
        btnViewDeails.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				viewDeails();
			}

		});
    }
    
    
    private void viewDeails() {
		final int[] selectedRows = KDTableUtil.getSelectedRows(kdtEntry);
		if (selectedRows.length != 1) {
			MsgBox.showInfo("请选择某条具体的记录行");
			abort();
		}
		int selerow = selectedRows[0];
		IRow row = kdtEntry.getRow(selerow);
		PaymentCAPEntryInfo entryInfo = (PaymentCAPEntryInfo)row.getUserObject();
//		String entryID = row.getCell("ID").getValue()
//				.toString();
		Object entryID = row.getCell("entryID").getValue();
		if (entryID == null || entryInfo == null) {
			MsgBox.showInfo("选择的明细无分摊数据");
			abort();
		}
		Map uiContext = new HashMap();
		uiContext.put("billID", editData.getId().toString());
		uiContext.put("id", entryInfo.getId().toString());
		uiContext.put("entryID", entryID.toString());
		uiContext.put("Owner", this);
		IUIWindow window = null;
		try {
			window = UIFactory.createUIFactory(UIFactoryName.MODEL).create(
					"com.kingdee.eas.custom.gl.cf.client.CostShareDetails", uiContext, null, OprtState.VIEW);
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
    	btnSubmit.setVisible(false);
    	this.dataSouce.setEnabled(false);
    	ClientUtils.listNumberFormat(kdtEntry, new String[]{"amount"});
    }
    @Override
    public void initUIContentLayout() {
    	// TODO Auto-generated method stub
    	super.initUIContentLayout();
    	this.toolBar.add(btnViewDeails);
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
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.gl.cf.PaymentCAPFactory.getRemoteInstance();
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
        com.kingdee.eas.custom.gl.cf.PaymentCAPInfo objectValue = new com.kingdee.eas.custom.gl.cf.PaymentCAPInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));
		
        return objectValue;
    }

}