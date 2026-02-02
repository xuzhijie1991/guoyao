/**
 * output package name
 */
package com.kingdee.eas.custom.gl.bizupdate.bills.client;

import java.awt.event.*;
import java.util.Date;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogCollection;
import com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogFactory;
import com.kingdee.eas.custom.businessbills.InterfaceLogFactory;
import com.kingdee.eas.custom.gl.bizupdate.basedata.BizMethodInfo;
import com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysInfo;
import com.kingdee.eas.custom.gl.bizupdate.bills.BizInteractLogCollection;
import com.kingdee.eas.custom.gl.bizupdate.bills.BizInteractLogFactory;
import com.kingdee.eas.custom.gl.bizupdate.bills.BizInteractLogInfo;
import com.kingdee.eas.custom.gl.bizupdate.bills.utils.BizInterfaceLogUtils;
import com.kingdee.eas.custom.gl.bizupdate.utils.BizUpdateUtils;
import com.kingdee.eas.ep.client.editor.editui.designer.Operate;
import com.kingdee.eas.framework.*;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.util.StringUtils;
import com.kingdee.bos.ctrl.kdf.table.KDTable;
import com.kingdee.bos.ctrl.swing.KDScrollPane;
import com.kingdee.bos.ctrl.swing.KDWorkButton;

/**
 * output class name
 */
public class BizInteractLogEditUI extends AbstractBizInteractLogEditUI {
	private static final Logger logger = CoreUIObject
			.getLogger(BizInteractLogEditUI.class);

	private KDWorkButton btnRedo = new KDWorkButton();

	/**
	 * output class constructor
	 */
	public BizInteractLogEditUI() throws Exception {
		super();

		btnRedo.setVisible(true);
		btnRedo.setEnabled(true);
		btnRedo.setName("btnRedo");
		btnRedo.setText("重新执行");
		btnRedo.setIcon(EASResource.getIcon("imgTbtn_archivesreturn"));
		btnRedo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					redo();
				} catch (EASBizException e1) {
					MsgBox.showError(e1.getMessage());
				} catch (BOSException e1) {
					// TODO Auto-generated catch block
					MsgBox.showError(e1.getMessage());
				}
			}

		});
		
		
		prmtbizMethod.setDisplayFormat("$name$");
	}

	private void redo() throws EASBizException, BOSException {
		// TODO Auto-generated method stub
		SourceSysInfo bizSys = (SourceSysInfo) prmtbizSys.getValue();
		if (bizSys == null) {
			throw new EASBizException(new NumericExceptionSubItem("", "请先完善来源系统信息"));
		}
		BizMethodInfo bizMethod = (BizMethodInfo) prmtbizMethod.getValue();
		if (bizMethod == null) {
			throw new EASBizException(new NumericExceptionSubItem("", "请先完善业务事件信息"));
		}
		String transNo = txttransacteNum.getText();
		String request = txtrequest.getText();
		if (StringUtils.isEmpty(request)) {
			throw new EASBizException(new NumericExceptionSubItem("", "请先完善报文信息"));
		}
		new BizInterfaceLogUtils().interfaceEntrance(null, bizSys.getNumber(),
				bizMethod.getSimpleName(), transNo, request, 4);
//		if (this.editData.isManual()) {
//			this.editData = BizInteractLogFactory.getRemoteInstance()
//					.getBizInteractLogInfo(
//							"select *,bizSys.*, bizMethod.* where id='"
//									+ this.editData.getId() + "'");
//			setDataObject(this.editData);
//			loadFields();
//		}
		MsgBox.showInfo("执行结束，请到列表界面刷新查看响应结果");
	}

	/**
	 * output loadFields method
	 */
	public void loadFields() {
		super.loadFields();
		byte[] jsonFile = null;
		byte[] reasonFile = null;
		if (this.editData.getId() != null) {
			try {
				BizInteractLogCollection ic = BizInteractLogFactory
						.getRemoteInstance().getBizInteractLogCollection(
								"where id='" + this.editData.getId() + "'");
				if (ic.size() > 0) {
					jsonFile = ic.get(0).getRequest();
					reasonFile = ic.get(0).getResponse();
				}
			} catch (Exception e) {
			}
			;

			if (jsonFile != null) {
				txtrequest.setText(BizUpdateUtils.file2String(jsonFile));

			}
			if (reasonFile != null) {
				txtresponse.setText(BizUpdateUtils.file2String(reasonFile));

			}
		}
		this.chkMenuItemSubmitAndAddNew.setSelected(false);

		actionAddNew.setVisible(false);
		if (this.editData.isManual()) {
			if (getOprtState().equals("VIEW")) {
				actionEdit.setEnabled(true);
				actionRemove.setEnabled(true);
			} else {
				actionEdit.setEnabled(false);
			}

		} else {

			actionRemove.setEnabled(false);
			actionEdit.setEnabled(false);
		}
		actionSubmit.setEnabled(false);
		prmtbizSys.setEditable(false);
		prmtbizMethod.setEditable(false);
		pkstartDate.setEditable(false);
		pkendDate.setEditable(false);
		pkmanualDate.setEditable(false);
		prmtmanualUser.setEnabled(false);
		conttransacteNum.setEnabled(false);
		chkmanual.setEnabled(false);
		contwfState.setEnabled(false);
		state.setEnabled(false);
		txtresponse.setEnabled(false);
	}

	public void initUIContentLayout() {
		super.initUIContentLayout();
		KDScrollPane scrollPaneType = new KDScrollPane();
		this.contrequest.setBoundEditor(scrollPaneType);
		scrollPaneType.getViewport().add(txtrequest, null);
		//
		KDScrollPane scrollPaneType1 = new KDScrollPane();
		this.contresponse.setBoundEditor(scrollPaneType1);
		scrollPaneType1.getViewport().add(txtresponse, null);
		

		this.toolBar.add(this.btnRedo);
	}

	/**
	 * output storeFields method
	 */
	public void storeFields() {
		super.storeFields();
	}

	/**
	 * output getBizInterface method
	 */
	protected com.kingdee.eas.framework.ICoreBase getBizInterface()
			throws Exception {
		return com.kingdee.eas.custom.gl.bizupdate.bills.BizInteractLogFactory
				.getRemoteInstance();
	}

	/**
	 * output createNewDetailData method
	 */
	protected IObjectValue createNewDetailData(KDTable table) {

		return null;
	}

	/**
	 * output createNewData method
	 */
	protected com.kingdee.bos.dao.IObjectValue createNewData() {
		com.kingdee.eas.custom.gl.bizupdate.bills.BizInteractLogInfo objectValue = new com.kingdee.eas.custom.gl.bizupdate.bills.BizInteractLogInfo();
		objectValue
				.setCreator((com.kingdee.eas.base.permission.UserInfo) (com.kingdee.eas.common.client.SysContext
						.getSysContext().getCurrentUser()));
		return objectValue;
	}

	public void actionSave_actionPerformed(ActionEvent e) throws Exception {
		String json = this.txtrequest.getText();
		String reason = txtresponse.getText();

		this.editData.setRequest(BizUpdateUtils.String2file(json));
		this.editData.setResponse(BizUpdateUtils.String2file(reason));
		//    	
		// txtrequest.setText("");
		// txtresponse.setText("");
		super.actionSave_actionPerformed(e);

	}

	@Override
	public void actionSubmit_actionPerformed(ActionEvent e) throws Exception {
		// TODO Auto-generated method stub
		String json = this.txtrequest.getText();
		String reason = txtresponse.getText();

		this.editData.setRequest(BizUpdateUtils.String2file(json));
		this.editData.setResponse(BizUpdateUtils.String2file(reason));
		//    	
		// txtrequest.setText("");
		// txtresponse.setText("");
		super.actionSubmit_actionPerformed(e);
	}

	public void actionEdit_actionPerformed(ActionEvent e) throws Exception {
		super.actionEdit_actionPerformed(e);
		this.chkMenuItemSubmitAndAddNew.setSelected(false);

		actionAddNew.setVisible(false);
		if (this.editData.isManual()) {
			if (getOprtState().equals("VIEW")) {
				actionEdit.setEnabled(true);
			} else {
				actionEdit.setEnabled(false);
			}

		} else {

			actionEdit.setEnabled(false);
		}
		actionSubmit.setEnabled(true);

		prmtbizSys.setEditable(false);
		prmtbizMethod.setEditable(false);
		pkstartDate.setEditable(false);
		pkendDate.setEditable(false);
		pkmanualDate.setEditable(false);
		prmtmanualUser.setEnabled(false);
		conttransacteNum.setEnabled(false);
		chkmanual.setEnabled(false);
		contwfState.setEnabled(false);
		state.setEnabled(false);
		txtresponse.setEnabled(false);

	}
}