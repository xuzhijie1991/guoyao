/**
 * output package name
 */
package com.kingdee.eas.custom.gl.customer.client;

import java.awt.event.ActionEvent;

import org.apache.log4j.Logger;

import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.eas.common.client.UIFactoryName;
import com.kingdee.eas.custom.gl.customer.CustomerNameChangeCollection;
import com.kingdee.eas.custom.gl.customer.CustomerNameChangeFactory;
import com.kingdee.eas.custom.gl.customer.CustomerNameChangeInfo;
import com.kingdee.eas.custom.gl.customer.ICustomerNameChange;
import com.kingdee.eas.custom.gl.customer.StateEnum;
import com.kingdee.eas.util.client.MsgBox;

/**
 * output class name
 */
public class CustomerNameChangeListUI extends AbstractCustomerNameChangeListUI
{
	private static final Logger logger = CoreUIObject.getLogger(CustomerNameChangeListUI.class);

	/**
	 * output class constructor
	 */
	public CustomerNameChangeListUI() throws Exception
	{
		super();
	}


	@Override
	public void onLoad() throws Exception {
		super.onLoad();

		tblMain.getColumn("changeDate").setWidth(200);
		tblMain.getColumn("oldName").setWidth(200);
		tblMain.getColumn("newName").setWidth(200);
		tblMain.getColumn("invoice").setWidth(300);
		tblMain.getColumn("changeDate").getStyleAttributes().setNumberFormat("yyyy-MM-dd HH:mm:ss");


		//		this.actionAddNew.setVisible(false);
		//		this.actionAddNew.setEnabled(false);
		//
		//		this.actionEdit.setVisible(false);
		//		this.actionEdit.setEnabled(false);
		//
		//		this.actionRemove.setVisible(false);
		//		this.actionRemove.setEnabled(false);

		this.actionCreateTo.setVisible(false);
		this.actionCreateTo.setEnabled(false);

		this.actionWorkFlowG.setVisible(false);
		this.actionWorkFlowG.setEnabled(false);

		this.actionAuditResult.setVisible(false);
		this.actionAuditResult.setVisible(false);
	}



	protected String getEditUIModal() {
		return UIFactoryName.NEWTAB;
	}


	@Override
	public void actionAddNew_actionPerformed(ActionEvent e) throws Exception {
		super.actionAddNew_actionPerformed(e);
	}


	@Override
	public void actionEdit_actionPerformed(ActionEvent e) throws Exception {
		String billId = getSelectedKeyValue();
		if(billId !=null){
			ICustomerNameChange inameChange = CustomerNameChangeFactory.getRemoteInstance();
			CustomerNameChangeCollection customerNameChangeCollection = inameChange.getCustomerNameChangeCollection("select * where id ='"+billId+"'");
			if(customerNameChangeCollection.size()==0){
				return;
			}
			CustomerNameChangeInfo info = customerNameChangeCollection.get(0);
			if(!info.isUserCreate()){
				MsgBox.showInfo("接口数据不能编辑");
				return;
			}else{
				if(info.getState().equals(StateEnum.SUCCEED)){
					MsgBox.showInfo("已经执行过更新，不能编辑！");
					return ;
				}
			}
		}
		super.actionEdit_actionPerformed(e);
	}


	@Override
	public void actionRemove_actionPerformed(ActionEvent e) throws Exception {
		super.actionRemove_actionPerformed(e);
	}








	//上查
	public void actionTraceUp_actionPerformed(ActionEvent e) throws Exception {
		//		super.actionTraceUp_actionPerformed(e);
	}


	//下查
	public void actionTraceDown_actionPerformed(ActionEvent e) throws Exception {
		//		super.actionTraceDown_actionPerformed(e);
	}


	@Override
	public void actionWorkFlowG_actionPerformed(ActionEvent e) throws Exception {
		//		super.actionWorkFlowG_actionPerformed(e);
	}





	@Override
	public void actionCreateTo_actionPerformed(ActionEvent e) throws Exception {
		//		super.actionCreateTo_actionPerformed(e);
	}


	@Override
	public void actionAuditResult_actionPerformed(ActionEvent e)
	throws Exception {
		//		super.actionAuditResult_actionPerformed(e);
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
		return com.kingdee.eas.custom.gl.customer.CustomerNameChangeFactory.getRemoteInstance();
	}

	/**
	 * output createNewData method
	 */
	protected com.kingdee.bos.dao.IObjectValue createNewData()
	{
		com.kingdee.eas.custom.gl.customer.CustomerNameChangeInfo objectValue = new com.kingdee.eas.custom.gl.customer.CustomerNameChangeInfo();

		return objectValue;
	}

}