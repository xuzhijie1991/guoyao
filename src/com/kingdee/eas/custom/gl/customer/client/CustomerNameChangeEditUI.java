/**
 * output package name
 */
package com.kingdee.eas.custom.gl.customer.client;

import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ui.face.IUIWindow;
import com.kingdee.bos.ui.face.UIException;
import com.kingdee.bos.ui.face.UIFactory;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.eas.basedata.master.cssp.CustomerCollection;
import com.kingdee.eas.basedata.master.cssp.CustomerFactory;
import com.kingdee.eas.basedata.master.cssp.CustomerInfo;
import com.kingdee.eas.basedata.master.cssp.ICustomer;
import com.kingdee.eas.basedata.master.cssp.ISupplier;
import com.kingdee.eas.basedata.master.cssp.SupplierCollection;
import com.kingdee.eas.basedata.master.cssp.SupplierFactory;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.OprtState;
import com.kingdee.eas.common.client.UIContext;
import com.kingdee.eas.common.client.UIFactoryName;
import com.kingdee.eas.custom.businessbills.ITenantContract;
import com.kingdee.eas.custom.businessbills.ITenantContractAssEntry;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.gl.customer.BooleanEnum;
import com.kingdee.eas.custom.gl.customer.CustomerNameChangeCollection;
import com.kingdee.eas.custom.gl.customer.CustomerNameChangeFactory;
import com.kingdee.eas.custom.gl.customer.CustomerNameChangeInfo;
import com.kingdee.eas.custom.gl.customer.CustomerPostFacadeFactory;
import com.kingdee.eas.custom.gl.customer.ICustomerNameChange;
import com.kingdee.eas.custom.gl.customer.ICustomerPostFacade;
import com.kingdee.eas.custom.gl.customer.StateEnum;
import com.kingdee.eas.framework.*;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.util.StringUtils;
import com.kingdee.bos.ctrl.kdf.table.IRow;
import com.kingdee.bos.ctrl.kdf.table.KDTable;
import com.kingdee.bos.ctrl.kdf.table.event.KDTMouseEvent;

/**
 * output class name
 */
public class CustomerNameChangeEditUI extends AbstractCustomerNameChangeEditUI
{
	private static final Logger logger = CoreUIObject.getLogger(CustomerNameChangeEditUI.class);

	/**
	 * output class constructor
	 */
	public CustomerNameChangeEditUI() throws Exception
	{
		super();
	}



	@Override
	public void onLoad() throws Exception {
		super.onLoad();
		kdtEntrys.setVisible(false);
		kdtEntrys_detailPanel.setVisible(false);
		pkchangeDate.setTimeEnabled(true);
		addEenantContractList();


		this.actionAddNew.setVisible(false);
		this.actionAddNew.setEnabled(false);

		this.actionEdit.setVisible(false);
		this.actionEdit.setEnabled(false);

		this.actionRemove.setVisible(false);
		this.actionRemove.setEnabled(false);

		this.actionCreateTo.setVisible(false);
		this.actionCreateTo.setEnabled(false);

		this.actionWorkFlowG.setVisible(false);
		this.actionWorkFlowG.setEnabled(false);

		this.actionAuditResult.setVisible(false);
		this.actionAuditResult.setEnabled(false);

		this.actionCopy.setVisible(false);
		this.actionCopy.setEnabled(false);

		this.actionCreateFrom.setVisible(false);
		this.actionCreateFrom.setEnabled(false);

		this.actionMultiapprove.setVisible(false);
		this.actionMultiapprove.setEnabled(false);

		this.actionNextPerson.setVisible(false);
		this.actionNextPerson.setEnabled(false);

		tenantContractList.getStyleAttributes().setLocked(true);

		btnSave.setVisible(true);

		btnSubmit.setVisible(false);
		btnSubmit.setVisible(false);
		btnSubmit.setEnabled(false);
		
		
		this.chkisElectronicInvoice.setVisible(false);
		this.continvType.setVisible(false);
		this.conttaxerTyper.setVisible(false);
	}




	private void addEenantContractList(){
		try {
			tenantContractList.checkParsed();
			if(null == editData.getCustomer()){
				return;
			}
			ITenantContract itenantContract = TenantContractFactory.getRemoteInstance();

			EntityViewInfo  viewInfo = new EntityViewInfo(); 
			SelectorItemCollection itemCollection = new SelectorItemCollection();
			itemCollection.add(new SelectorItemInfo("id"));
			itemCollection.add(new SelectorItemInfo("company.number"));
			itemCollection.add(new SelectorItemInfo("number"));
			itemCollection.add(new SelectorItemInfo("tenant.name"));
			itemCollection.add(new SelectorItemInfo("tenBizType.name"));
			itemCollection.add(new SelectorItemInfo("startDate"));
			itemCollection.add(new SelectorItemInfo("supplier.name"));
			itemCollection.add(new SelectorItemInfo("province"));
			viewInfo.setSelector(itemCollection);

			FilterInfo filter = new FilterInfo();
			filter.getFilterItems().add(new FilterItemInfo("tenant.id",editData.getCustomer().getId()));
			filter.getFilterItems().add(new FilterItemInfo("number","%_TXZY%",CompareType.NOTLIKE));

			viewInfo.setFilter(filter);

			TenantContractCollection tenantContractCollection = itenantContract.getTenantContractCollection(viewInfo);
			IRow row = null;
			SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
			Map<String,Integer> idAndIndex = new HashMap<String,Integer>();
			for(int i=0;i<tenantContractCollection.size();i++){
				TenantContractInfo info = tenantContractCollection.get(i);
				row = tenantContractList.addRow();
				row.getCell("company.number").setValue(info.getCompany().getNumber());
				row.getCell("number").setValue(info.getNumber());
				row.getCell("tenant.name").setValue(info.getTenant().getName());
				row.getCell("tenBizType").setValue(info.getTenBizType().getName());
				row.getCell("startDate").setValue(format.format(info.getStartDate()));
				if(null!=info.getSupplier()){
					row.getCell("supplier.name").setValue(info.getSupplier().getName());
				}
				row.getCell("province").setValue(info.getProvince());
				row.getCell("id").setValue(info.getId().toString());
				row.getCell("isTenant").setValue(true);
				idAndIndex.put(info.getId().toString(), row.getRowIndex());
			}



			ITenantContractAssEntry iassEntry = TenantContractAssEntryFactory.getRemoteInstance();
			EntityViewInfo  viewInfo1 = new EntityViewInfo(); 

			SelectorItemCollection itemCollection1 = new SelectorItemCollection();
			itemCollection1.add(new SelectorItemInfo("parent.id"));
			itemCollection1.add(new SelectorItemInfo("parent.company.number"));
			itemCollection1.add(new SelectorItemInfo("parent.number"));
			itemCollection1.add(new SelectorItemInfo("parent.tenant.name"));
			itemCollection1.add(new SelectorItemInfo("parent.tenBizType.name"));
			itemCollection1.add(new SelectorItemInfo("parent.startDate"));
			itemCollection1.add(new SelectorItemInfo("parent.supplier.name"));
			itemCollection1.add(new SelectorItemInfo("parent.province"));
			viewInfo1.setSelector(itemCollection1);

			FilterInfo filter1 = new FilterInfo();
			filter1.getFilterItems().add(new FilterItemInfo("parent.number","%_TXZY%",CompareType.NOTLIKE));
			filter1.getFilterItems().add(new FilterItemInfo("revObject.id",editData.getSupplier().getId()));
			viewInfo1.setFilter(filter1);

			TenantContractAssEntryCollection tenantContractAssEntryCollection = iassEntry.getTenantContractAssEntryCollection(viewInfo1);
			for(int i=0;i<tenantContractAssEntryCollection.size();i++){
				TenantContractAssEntryInfo entryInfo = tenantContractAssEntryCollection.get(i);
				TenantContractInfo info =entryInfo.getParent();

				if(idAndIndex.containsKey(info.getId().toString())){
					tenantContractList.getRow(idAndIndex.get(info.getId().toString())).getCell("isRevObject").setValue(true);
				}else{
					row = tenantContractList.addRow();
					row.getCell("company.number").setValue(info.getCompany().getNumber());
					row.getCell("number").setValue(info.getNumber());
					row.getCell("tenant.name").setValue(info.getTenant().getName());
					row.getCell("tenBizType").setValue(info.getTenBizType().getName());
					row.getCell("startDate").setValue(format.format(info.getStartDate()));
					if(null!=info.getSupplier()){
						row.getCell("supplier.name").setValue(info.getSupplier().getName());
					}
					row.getCell("province").setValue(info.getProvince());
					row.getCell("id").setValue(info.getId().toString());
					row.getCell("isRevObject").setValue(true);
					idAndIndex.put(info.getId().toString(), row.getRowIndex());
				}
			}
		} catch (BOSException e) {
			e.printStackTrace();
		}

	}



	@Override
	protected void tenantContractList_tableClicked(KDTMouseEvent e)
	throws Exception {

		int clickCount = e.getClickCount();
		if(clickCount!=2){
			return;
		}

		if(e.getColIndex()==-1||e.getRowIndex()==-1){
			return;
		}


		String billId=tenantContractList.getRow(e.getRowIndex()).getCell("id").getValue().toString();
		IUIWindow viewUiwindow = null;
		UIContext uictx = new UIContext(this);
		uictx.put("ID",billId);
		uictx.put("oprtState","VIEW");
		//		uictx.put("VoucherCategory","PARALLEL");
		try {
			viewUiwindow = UIFactory.createUIFactory(UIFactoryName.NEWTAB).create("com.kingdee.eas.custom.businessbills.client.TenantContractEditUI", uictx,null,OprtState.VIEW);
		} catch (UIException a) {
			a.printStackTrace();
		}
		viewUiwindow.show();
	}




	/**
	 * output storeFields method
	 */
	public void storeFields()
	{
		super.storeFields();
	}

	/**
	 * output loadFields method
	 */
	public void loadFields()
	{
		if(null!=editData.get("isCereate")){
			editData.setState(StateEnum.NOT);
			editData.setInvoice(BooleanEnum.FALSE);
		}
		super.loadFields();
	}


	@Override
	public void actionPrint_actionPerformed(ActionEvent e) throws Exception {
		super.actionPrint_actionPerformed(e);
	}

	/**
	 * output getBizInterface method
	 */
	protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
	{
		return com.kingdee.eas.custom.gl.customer.CustomerNameChangeFactory.getRemoteInstance();
	}

	/**
	 * output createNewDetailData method
	 */
	protected IObjectValue createNewDetailData(KDTable table)
	{

		return null;
	}



	/**
	 * 手动更新
	 */
	protected void updateBut_actionPerformed(ActionEvent e) throws Exception {
		String msg = null;
		boolean isSucceed = true;

		
		if(null == editData.getId()){
			MsgBox.showInfo("请先保存当前单据！");
			return;
		}
		ICustomerNameChange ichange = CustomerNameChangeFactory.getRemoteInstance();
		CustomerNameChangeCollection customerNameChangeCollection = ichange.getCustomerNameChangeCollection("select * ,customer.id ,customer.nanme,customer.number where id='"+editData.getId()+"'");
		if(customerNameChangeCollection.size()==0){
			MsgBox.showInfo("当前单据已经被删除！");
			return;
		}
		CustomerNameChangeInfo info = customerNameChangeCollection.get(0);
		if(info.getState().equals(StateEnum.SUCCEED)){
			MsgBox.showInfo("当前单据已经执行过变更！");
			return;
		}
		ICustomerPostFacade postFacade = CustomerPostFacadeFactory.getRemoteInstance();
		try {
			postFacade.manual(editData);
		} catch (Exception e1) {
			msg=e1.getMessage();
			isSucceed=false;
		}
		
		if(isSucceed){
			editData.setState(StateEnum.SUCCEED);
			editData.setExplain(null);
			editData.setChangeDate(new Date());
		}else{
			editData.setState(StateEnum.FAIL);
			editData.setExplain(msg);
			editData.setChangeDate(new Date());
		}
		
		SelectorItemCollection itemCollection = new SelectorItemCollection();
		itemCollection.add(new  SelectorItemInfo("state"));
		itemCollection.add(new  SelectorItemInfo("explain"));
		itemCollection.add(new  SelectorItemInfo("changeDate"));
		ichange.updatePartial(editData, itemCollection);
		
		actionRefresh_actionPerformed();
		if(isSucceed){
			MsgBox.showInfo("更新成功");
		}else{
			MsgBox.showError("更新失败！");
		}
	}

	
	private void actionRefresh_actionPerformed(){
		try{
			IObjectPK pk = new ObjectUuidPK(this.editData.getId().toString());
			setDataObject(getValue(pk));
			loadFields();
		}catch (Exception e) {
			e.printStackTrace();
		}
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



	@Override
	public void actionCreateTo_actionPerformed(ActionEvent e) throws Exception {
		//		super.actionCreateTo_actionPerformed(e);
	}


	@Override
	public void actionAuditResult_actionPerformed(ActionEvent e)
	throws Exception {
		//		super.actionAuditResult_actionPerformed(e);
	}

	@Override
	public void actionCopy_actionPerformed(ActionEvent e) throws Exception {
		//		super.actionCopy_actionPerformed(e);
	}




	protected void verifyInput() throws Exception {
		if (StringUtils.isEmpty(txtoldName.getText())) {
			MsgBox.showInfo("客户名称（变更前）不能未空！");
			txtoldName.requestFocus();
			abort();
		}
		if (StringUtils.isEmpty(txtnewName.getText())) {
			MsgBox.showInfo("客户名称（变更后）不能未空！");
			txtnewName.requestFocus();
			abort();
		}
		if(((BooleanEnum)invoice.getSelectedItem()).getValue().equals(BooleanEnum.TRUE_VALUE)){
			if (StringUtils.isEmpty(txttaxCoding.getText())) {
				MsgBox.showInfo("纳税人识别号（变更后）不能未空！");
				txttaxCoding.requestFocus();
				abort();
			}
			if (StringUtils.isEmpty(txttelephone.getText())) {
				MsgBox.showInfo("开票电话（变更后）不能未空！");
				txttelephone.requestFocus();
				abort();
			}
			if (StringUtils.isEmpty(txtcardBank.getText())) {
				MsgBox.showInfo("开户账号（变更后）不能未空！");
				txtcardBank.requestFocus();
				abort();
			}
			if (StringUtils.isEmpty(txtopenBank.getText())) {
				MsgBox.showInfo("开户银行（变更后）不能未空！");
				txtopenBank.requestFocus();
				abort();
			}
			if (StringUtils.isEmpty(txtaddress.getText())) {
				MsgBox.showInfo("开票地址（变更后）不能未空！");
				txtaddress.requestFocus();
				abort();
			}
		}
	}


	@Override
	public void actionSave_actionPerformed(ActionEvent e) throws Exception {
		verifyInput();

		if(((StateEnum)state.getSelectedItem()).equals(StateEnum.SUCCEED)){
			MsgBox.showError("成功执行变更后数据不允许修改！");
			return;
		}
		//客户变更信息绑定客户对象
		ICustomer icustomer = CustomerFactory.getRemoteInstance();
		CustomerCollection customerCollection = icustomer.getCustomerCollection("select id,number,name where name='"+txtoldName.getText()+"'");
		if(customerCollection.size()==0){
			MsgBox.showError("客户名称（变更前）:"+txtoldName.getText()+",在EAS中无法匹配到客户信息！");
			abort();
		}
		if(customerCollection.size()>1){
			MsgBox.showError("客户名称（变更前）:"+txtoldName.getText()+",在EAS中匹配到多个客户信息！");
			abort();
		}
		CustomerInfo customerInfo = customerCollection.get(0);
		prmtcustomer.setValue(customerInfo);
		txtcustomerNumber.setText(customerInfo.getNumber());
		//客户变更信息绑定供应商
		ISupplier isupplier = SupplierFactory.getRemoteInstance();
		SupplierCollection supplierCollection = isupplier.getSupplierCollection("select id ,name,number where name='"+txtoldName.getText()+"'");
		if(supplierCollection.size()==0){
			MsgBox.showError("客户名称（变更前）:"+txtoldName.getText()+",在EAS中无法匹配到供应商信息！");
			abort();
		}
		if(supplierCollection.size()>1){
			MsgBox.showError( "客户名称（变更前）:"+txtoldName.getText()+",在EAS中匹配到多个供应商信息！");
			abort();
		}
		prmtsupplier.setValue(supplierCollection.get(0));


		super.actionSave_actionPerformed(e);
	}

	/**
	 * output createNewData method
	 */
	protected com.kingdee.bos.dao.IObjectValue createNewData()
	{
		com.kingdee.eas.custom.gl.customer.CustomerNameChangeInfo objectValue = new com.kingdee.eas.custom.gl.customer.CustomerNameChangeInfo();
		objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));

		objectValue.setNumber("CD"+new Date().getTime());
		objectValue.setUserCreate(true);


		//赋值无效
		objectValue.setInvoice(BooleanEnum.FALSE);
		objectValue.setState(StateEnum.NOT);
		//赋值无效传递参数标记第一次创建
		objectValue.put("isCereate",true);

		return objectValue;
	}

}