/**
 * output package name
 */
package com.kingdee.eas.custom.gl.customer.client;

import java.awt.event.*;
import java.util.Date;

import net.sf.json.JSONObject;

import org.apache.log4j.Logger;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.custom.gl.customer.CustomerPostFacadeFactory;
import com.kingdee.eas.framework.*;

/**
 * output class name
 */
public class CustomerLogListUI extends AbstractCustomerLogListUI
{
	private static final Logger logger = CoreUIObject.getLogger(CustomerLogListUI.class);

	/**
	 * output class constructor
	 */
	public CustomerLogListUI() throws Exception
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
	public void onLoad() throws Exception {
		super.onLoad();

		tblMain.getColumn("callDate").setWidth(200);
		tblMain.getColumn("callDate").getStyleAttributes().setNumberFormat("yyyy-MM-dd HH:mm:ss");


		this.actionAddNew.setVisible(false);
		this.actionAddNew.setEnabled(false);

		this.actionEdit.setVisible(false);
		this.actionEdit.setEnabled(false);

        this.actionRemove.setVisible(false);
        this.actionRemove.setEnabled(false);
	}


	/**
	 * output actionRefresh_actionPerformed
	 */
	public void actionRefresh_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionRefresh_actionPerformed(e);


	}


	@Override
	public void actionPrint_actionPerformed(ActionEvent e) throws Exception {
		//		super.actionPrint_actionPerformed(e);
		//

		CustomerImpInfo info = new CustomerImpInfo();
		JSONObject fromObject = JSONObject.fromObject(info);



		System.out.println(fromObject.toString());

		//		String customerChange = CustomerPostFacadeFactory.getRemoteInstance().customerChange(fromObject.toString());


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
	 * output createNewData method
	 */
	protected com.kingdee.bos.dao.IObjectValue createNewData()
	{
		com.kingdee.eas.custom.gl.customer.CustomerLogInfo objectValue = new com.kingdee.eas.custom.gl.customer.CustomerLogInfo();

		return objectValue;
	}

}