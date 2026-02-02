/**
 * output package name
 */
package com.kingdee.eas.custom.businessbills.client;

import java.awt.event.ActionEvent;
import java.lang.reflect.Constructor;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox;
import com.kingdee.bos.ctrl.kdf.table.IColumn;
import com.kingdee.bos.ctrl.kdf.table.IRow;
import com.kingdee.bos.ctrl.kdf.table.KDTDefaultCellEditor;
import com.kingdee.bos.ctrl.kdf.table.KDTable;
import com.kingdee.bos.ctrl.kdf.table.event.KDTEditAdapter;
import com.kingdee.bos.ctrl.kdf.table.event.KDTEditEvent;
import com.kingdee.bos.ctrl.kdf.util.editor.ICellEditor;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.IMetaDataLoader;
import com.kingdee.bos.metadata.MetaDataLoaderFactory;
import com.kingdee.bos.metadata.MetaDataPK;
import com.kingdee.bos.metadata.entity.EntityObjectInfo;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemCollection;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.base.core.fm.EJBAccessFactory;
import com.kingdee.eas.base.permission.UserInfo;
import com.kingdee.eas.base.permission.UserOrgPermFactory;
import com.kingdee.eas.basedata.assistant.CashFlowItemInfo;
import com.kingdee.eas.basedata.assistant.PeriodFactory;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.master.account.AccountViewFactory;
import com.kingdee.eas.basedata.master.account.AccountViewInfo;
import com.kingdee.eas.basedata.master.account.client.AccountPromptBox;
import com.kingdee.eas.basedata.master.auxacct.AsstActTypeInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitFactory;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.bills.IncomeConfirmInfo;
import com.kingdee.eas.custom.businessbills.ActProVoucherEntryCollection;
import com.kingdee.eas.custom.businessbills.ActProVoucherEntryInfo;
import com.kingdee.eas.custom.businessbills.ActProVoucherFactory;
import com.kingdee.eas.custom.businessbills.ActProVoucherInfo;
import com.kingdee.eas.custom.businessbills.voucherState;
import com.kingdee.eas.ep.CoreBillBaseCustomInfo;
import com.kingdee.eas.fi.cas.client.AssItesmsForCashClientHelper;
import com.kingdee.eas.fi.gl.GlUtils;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.MsgBox;

/**
 * output class name
 */
public class ActProVoucherEditUI extends AbstractActProVoucherEditUI
{
	/**
	 * 
	 */
	private static final long serialVersionUID = -5834968254155038456L;
	private static final Logger logger = CoreUIObject.getLogger(ActProVoucherEditUI.class);

	private Map<BOSObjectType,CoreBaseInfo> coreBaseInfoMap = new HashMap<BOSObjectType, CoreBaseInfo>();
	private Map<String,KDTDefaultCellEditor> editorMap = new HashMap<String, KDTDefaultCellEditor>();
	/**
	 * output class constructor
	 */
	public ActProVoucherEditUI() throws Exception
	{
		super();
		//获取当前登录用户
    	UserInfo currentUserInfo = SysContext.getSysContext().getCurrentUserInfo();
    	//判断是否有预制证删除权限
    	boolean hasPerm = hasPerm(currentUserInfo.getId().toString(),"8938a229-ca27-4272-96a2-ff62bf730ee2PERMITEM");
    	if(!hasPerm){
    		//无、则隐藏删除按钮
    		this.btnRemove.setVisible(false);
    		this.btnRemove.setEnabled(false);
    		this.menuItemRemove.setVisible(false);
    		this.menuItemRemove.setEnabled(false);
    	}else{
    		//有、则显示删除按钮
    		this.btnRemove.setVisible(true);
    		this.btnRemove.setEnabled(true);
    		this.menuItemRemove.setVisible(true);
    		this.menuItemRemove.setEnabled(true);
    	}
	}
	
	
	@Override
	public void onLoad() throws Exception {
		super.onLoad();
		kdtEntrys_detailPanel.setTitle("明细");
		//还原按钮可用
    	btnReduction.setEnabled(true);
    	btnReduction.setVisible(false);
		//设置表格列宽度
		kdtEntrys.getColumn("accountNumber").setWidth(90);
		kdtEntrys.getColumn("account").setWidth(180);
		kdtEntrys.getColumn("debit").setWidth(100);
    	kdtEntrys.getColumn("credit").setWidth(100);
    	kdtEntrys.getColumn("remark").setWidth(215);
    	kdtEntrys.getColumn("asstActTypeID1").setWidth(150);
    	kdtEntrys.getColumn("asstActTypeID2").setWidth(150);
    	btnToVoid.setEnabled(true);
    	menuToVoid.setEnabled(true);
		initKdtEntryListener();
		//会计科目树状显示
		makeAccountF7(kdtEntrys.getColumn("account"),this,false);
	}
	
	private void initKdtEntryListener(){
		this.kdtEntrys.addKDTEditListener(new KDTEditAdapter() {
			public void editStopped(KDTEditEvent e) {
				try {
					int row = e.getRowIndex();
					int col = e.getColIndex();
					/*只有当accout编辑结束才执行比例计算*/
					if ("account".equalsIgnoreCase(kdtEntrys.getColumnKey(col))){
						if(null!=e.getOldValue()&&null==e.getValue()){
							kdtEntrys.getRow(row).getCell("account").setValue(e.getOldValue());
						}
						if(e.getValue()!=null && !e.getValue().equals(e.getOldValue())){
							AccountViewInfo accountView = AccountViewFactory.getRemoteInstance().getAccountViewInfo("select *,borrowerMainCashFlowItem.*,mainCashFlowItem.*,lenderMainCashFlowItem.*  where id='//5HWU32S4mr3l0N5r8bw52pmCY='");
							accountView.getMainCashFlowItem();
							accountView.getLenderMainCashFlowItem();
							kdtEntrys.getRow(row).getCell("cashFlowItem").setValue(accountView.getBorrowerMainCashFlowItem());
							
						}// asstAccount1  asstAccount2
					} else if ("asstAccount1".equalsIgnoreCase(kdtEntrys.getColumnKey(col))) {
						AsstActTypeInfo asstAccount1 = (AsstActTypeInfo)kdtEntrys.getRow(row).getCell("asstAccount1").getValue();
						if(asstAccount1 != null) {
							kdtEntrys.getRow(row).getCell("asstActTypeID1").setEditor(getEditor(asstAccount1));
							kdtEntrys.getRow(row).getCell("asstActTypeID1").setValue(null);
						} 
					} else if ("asstAccount2".equalsIgnoreCase(kdtEntrys.getColumnKey(col))) {
						AsstActTypeInfo asstAccount2 = (AsstActTypeInfo)kdtEntrys.getRow(row).getCell("asstAccount2").getValue();
						if(asstAccount2 != null) {
							kdtEntrys.getRow(row).getCell("asstActTypeID2").setEditor(getEditor(asstAccount2));
							kdtEntrys.getRow(row).getCell("asstActTypeID2").setValue(null);
						}
					}
					
				}
				catch (Exception exc)
				{
					handUIException(exc);
				}
			}
		});
	}
	/**
	 * output loadFields method
	 */
	public void loadFields()
	{
		try {
			super.loadFields();
			ActProVoucherEntryCollection actProVoucherEntrys = super.editData.getEntrys();
			kdtEntrys.removeRows();
			for (int i=0; i<actProVoucherEntrys.size();i++) {
				ActProVoucherEntryInfo actProVoucherEntryInfo = actProVoucherEntrys.get(i);
				IRow row = this.kdtEntrys.addRow();
				row.setUserObject(actProVoucherEntryInfo);
				row.getCell("id").setValue(actProVoucherEntryInfo.getId());
				row.getCell("account").setValue(actProVoucherEntryInfo.getAccount());
				row.getCell("accountNumber").setValue(actProVoucherEntryInfo.getAccount().getNumber());
				row.getCell("debit").setValue(actProVoucherEntryInfo.getDebit());
				row.getCell("credit").setValue(actProVoucherEntryInfo.getCredit());
				row.getCell("remark").setValue(actProVoucherEntryInfo.getRemark());
				row.getCell("cashFlowItem").setValue(actProVoucherEntryInfo.getCashFlowItem());

				row.getCell("asstAccount1").setValue(actProVoucherEntryInfo.getAsstAccount1());
				row.getCell("asstAccount2").setValue(actProVoucherEntryInfo.getAsstAccount2());
				row.getCell("asstActTypeName1").setValue(actProVoucherEntryInfo.getAsstActTypeName1());
				row.getCell("asstActTypeName2").setValue(actProVoucherEntryInfo.getAsstActTypeName2());

				//基础类型实体，可以兼容不同的实体类
				CoreBaseInfo coreBillBaseCustomInfo = null;
				BOSUuid uuid = null;
				String asstActDetailID1 = actProVoucherEntryInfo.getAsstActTypeID1();
				if(asstActDetailID1!=null&&!"".equals(asstActDetailID1)){
					//通过fid获取对象
					uuid = BOSUuid.read(asstActDetailID1);
					coreBillBaseCustomInfo =  getCoreBaseInfo(uuid.getType());
					//构造业务对象;
					coreBillBaseCustomInfo.setId(uuid);
					coreBillBaseCustomInfo.put("name", actProVoucherEntryInfo.getAsstActTypeName1());
//					coreBillBaseCustomInfo.put("number", "");

					kdtEntrys.getRow(i).getCell("asstActTypeID1").setEditor(getEditor(actProVoucherEntryInfo.getAsstAccount1()));
					kdtEntrys.getRow(i).getCell("asstActTypeID1").setValue(coreBillBaseCustomInfo);
				
//					entityInfo = EJBAccessFactory.createRemoteInstance().getEntityInfo(asstActDetailID1);
//					kdtEntrys.getRow(i).getCell("asstActTypeID1").setEditor(getEditor(actProVoucherEntryInfo.getAsstAccount1()));
//					kdtEntrys.getRow(i).getCell("asstActTypeID1").setValue(entityInfo);
				}
				String asstActDetailID2 = actProVoucherEntryInfo.getAsstActTypeID2();
				if(asstActDetailID2!=null&&!"".equals(asstActDetailID2)){
					uuid = BOSUuid.read(asstActDetailID2);
					coreBillBaseCustomInfo = getCoreBaseInfo(uuid.getType());
					//构造业务对象;
					coreBillBaseCustomInfo.setId(uuid);
					coreBillBaseCustomInfo.put("name", actProVoucherEntryInfo.getAsstActTypeName2());
//					coreBillBaseCustomInfo.put("number", "");
					kdtEntrys.getRow(i).getCell("asstActTypeID2").setEditor(getEditor(actProVoucherEntryInfo.getAsstAccount2()));
					kdtEntrys.getRow(i).getCell("asstActTypeID2").setValue(coreBillBaseCustomInfo);
//					entityInfo = EJBAccessFactory.createRemoteInstance().getEntityInfo(asstActDetailID2);
//					kdtEntrys.getRow(i).getCell("asstActTypeID2").setEditor(getEditor(actProVoucherEntryInfo.getAsstAccount2()));
//					kdtEntrys.getRow(i).getCell("asstActTypeID2").setValue(entityInfo);
				}
				
			}
		} catch (Exception e) {
			MsgBox.showError(e.getMessage());
			SysUtil.abort();
		}

	}
	
	/**
	 * @param bosobjecttype 根据BOStype获取数据对象
	 * @return
	 * @throws Exception
	 */
	private CoreBaseInfo getCoreBaseInfo(BOSObjectType bosobjecttype) throws Exception{
		if(coreBaseInfoMap.containsKey(bosobjecttype)){
			return (CoreBaseInfo) coreBaseInfoMap.get(bosobjecttype).clone();
		}else{
		    IMetaDataLoader metadataloader = MetaDataLoaderFactory.getRemoteMetaDataLoader();
		    EntityObjectInfo entity = metadataloader.getEntity(bosobjecttype);
		    //获取对象类名
			String valueClassName = entity.getObjectValueClass();
			Class c = Class.forName(valueClassName);
			Constructor cst = c.getConstructor(null);
			CoreBaseInfo coreBaseInfo =  (CoreBaseInfo)cst.newInstance(null);
			coreBaseInfoMap.put(bosobjecttype, coreBaseInfo);
			return coreBaseInfo;
		}

	}

	private KDTDefaultCellEditor getEditor(AsstActTypeInfo asstActTypeInfo) throws Exception {
		KDBizPromptBox prmtNumber = new KDBizPromptBox();
		prmtNumber.setEditFormat("$number$");
	    prmtNumber.setDisplayFormat("$name$");
	    prmtNumber.setCommitFormat("$number$");
		prmtNumber.setHistoryRecordEnabled(false);
		prmtNumber.setEditable(true);
		if(asstActTypeInfo!=null){
			String asstActTypeNmber = asstActTypeInfo.getNumber();
			if(editorMap.containsKey(asstActTypeNmber)){
				return editorMap.get(asstActTypeNmber);
			}else{
				prmtNumber.setQueryInfo(asstActTypeInfo==null ? null : asstActTypeInfo.getDefaultQueryName());
				AssItesmsForCashClientHelper.assignSelector(prmtNumber,asstActTypeInfo, this, SysContext.getSysContext().getCurrentFIUnit());
				KDTDefaultCellEditor itemEditor = new KDTDefaultCellEditor(prmtNumber);
				editorMap.put(asstActTypeNmber,itemEditor);
				return itemEditor;
			}
		}
		KDTDefaultCellEditor itemEditor2 = new KDTDefaultCellEditor(prmtNumber);
		return itemEditor2;
	}
	/**
	 * output storeFields method
	 */
	public void storeFields()
	{
		super.storeFields();
		editData.getEntrys().clear();
		//装载分录
		for(int i=0;i<kdtEntrys.getRowCount();i++){
			IRow row = kdtEntrys.getRow(i);
			ActProVoucherEntryInfo entryInfo=null;
			if(null!=row.getUserObject()){
				entryInfo=(ActProVoucherEntryInfo)row.getUserObject();
			}else{
				entryInfo=new ActProVoucherEntryInfo(); 
			}
			entryInfo.setAccount((AccountViewInfo) row.getCell("account").getValue());
			entryInfo.setDebit(row.getCell("debit").getValue()==null?BigDecimal.ZERO:new BigDecimal(row.getCell("debit").getValue().toString()));
			entryInfo.setCredit(row.getCell("credit").getValue()==null?BigDecimal.ZERO:new BigDecimal(row.getCell("credit").getValue().toString()));
			entryInfo.setRemark(row.getCell("remark").getValue()==null?"":row.getCell("remark").getValue().toString());
			entryInfo.setCashFlowItem((CashFlowItemInfo) row.getCell("cashFlowItem").getValue());
			entryInfo.setAsstAccount1((AsstActTypeInfo) row.getCell("asstAccount1").getValue());
			entryInfo.setAsstAccount2((AsstActTypeInfo) row.getCell("asstAccount2").getValue());
			CoreBaseInfo entityInfo1 =(CoreBaseInfo)row.getCell("asstActTypeID1").getValue();
			CoreBaseInfo entityInfo2 =(CoreBaseInfo)row.getCell("asstActTypeID2").getValue();
			if(entityInfo1!=null){
				entryInfo.setAsstActTypeID1(entityInfo1.getId().toString());
//				entryInfo.setAsstActTypeName1(entityInfo1.get("number")+" "+entityInfo1.get("name"));
				entryInfo.setAsstActTypeName1(entityInfo1.getString("name"));
			}
			if(entityInfo2!=null){
				entryInfo.setAsstActTypeID2(entityInfo2.getId().toString());
//				entryInfo.setAsstActTypeName2(entityInfo2.get("number")+" "+entityInfo2.get("name"));
				entryInfo.setAsstActTypeName2(entityInfo2.getString("name"));
			}
			editData.getEntrys().add(entryInfo);
		}
	}

	 /**
     * 作废按钮·软删除
     * @author weishengli
     * @date 2010-10-15
     * @description 预制凭证记录删除操作标记，不是实质上的数据库删除
     */
	public void actionToVoid_actionPerformed(ActionEvent e) throws Exception {
		int showConfirm = MsgBox.showConfirm2("是否确认作废所选预制证？");
		if (showConfirm == 0) {
			if (this.editData.isIsDelete()) {
				MsgBox.showInfo("该单据已是作废状态，无需作废！");
			}else{
				this.editData.setIsDelete(true);
				//修改状态
				SelectorItemCollection sc = new SelectorItemCollection();
				sc.add(new SelectorItemInfo("isDelete"));
				ActProVoucherFactory.getRemoteInstance().updatePartial(this.editData, sc);
				MsgBox.showInfo("编号为:"+editData.getNumber()+"的预制证作废成功！");
				refreshCurPage();
			}
		}
	}
	
	/**
     * 还原按钮·还原软删除
     * @author weishengli
     * @date 2010-10-15
     * @description 预制凭证记录还原删除操作标记
     */
	public void actionReduction_actionPerformed(ActionEvent e) throws Exception {
		int showConfirm = MsgBox.showConfirm2("是否确认还原所选预制证？");
		if (showConfirm == 0) {
			if (this.editData.isIsDelete()) {
				this.editData.setIsDelete(false);
				//修改状态
				SelectorItemCollection sc = new SelectorItemCollection();
				sc.add(new SelectorItemInfo("isDelete"));
				ActProVoucherFactory.getRemoteInstance().updatePartial(this.editData, sc);
				MsgBox.showInfo("编号为:"+editData.getNumber()+"的预制证还原成功！");
				refreshCurPage();
			}else{
				MsgBox.showInfo("该单据已是正常状态，无需还原！");
			}
			
		}
	}
	
	/**
	 * Edit界面刷新
	 * @throws Exception
	 */
	protected void refreshCurPage() throws Exception {
	    if (this.editData.getId() != null) {
	        IObjectPK iObjectPk = new ObjectUuidPK(this.editData.getId());
	        IObjectValue iObjectValue = getValue(iObjectPk);
	        setDataObject(iObjectValue);
	        loadFields();
	        setSave(true);
	    }
	}

	/**
	 * output actionSave_actionPerformed
	 */
	public void actionSave_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionSave_actionPerformed(e);
	}

	 /**
	 * 查询用户是否具有某个的特定权限，用于前端
	 * @param userId 用户主键
	 * @param permItemId 权限主键
	 * 
	 */
	private boolean hasPerm(String userId, String permItemId) {
		boolean flag = false;
		FilterInfo filter = new FilterInfo();
		filter.getFilterItems().add(new FilterItemInfo("owner.id", userId));
		filter.getFilterItems().add(new FilterItemInfo("permItem.id", permItemId));
		try {
			flag = UserOrgPermFactory.getRemoteInstance().exists(filter);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	/**
	 * output getBizInterface method
	 */
	protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
	{
		return com.kingdee.eas.custom.businessbills.ActProVoucherFactory.getRemoteInstance();
	}

	/**
	 * output createNewDetailData method
	 */
	protected IObjectValue createNewDetailData(KDTable table)
	{

		return null;
	}

	
	/**
	 * 生成凭证反写属性
	 */
	@Override
	public void actionVoucher_actionPerformed(ActionEvent e)throws Exception {
		//选择的单据元素
		super.actionVoucher_actionPerformed(e);
		//提示信息承载
		ActProVoucherInfo actProVoucher = ActProVoucherFactory.getRemoteInstance().getActProVoucherInfo("where id = '"+this.editData.getId().toString()+"'");
		//是否被作废
		if (actProVoucher.isFivouchered()) {
			actProVoucher.setVoucherState(com.kingdee.eas.custom.businessbills.voucherState.vouchered);
			//修改状态
			SelectorItemCollection sc = new SelectorItemCollection();
			sc.add(new SelectorItemInfo("voucherState"));
			ActProVoucherFactory.getRemoteInstance().updatePartial(actProVoucher, sc);
			}
		//刷新
		refreshCurPage();
	}
	
	@Override
	public void actionDelVoucher_actionPerformed(ActionEvent e) throws Exception {
		super.actionDelVoucher_actionPerformed(e);
		//提示信息承载
		ActProVoucherInfo actProVoucher = ActProVoucherFactory.getRemoteInstance().getActProVoucherInfo("where id = '"+this.editData.getId().toString()+"'");
		//是否被作废
		if (!actProVoucher.isFivouchered()) {
			actProVoucher.setVoucherState(com.kingdee.eas.custom.businessbills.voucherState.pro);
			//修改状态
			SelectorItemCollection sc = new SelectorItemCollection();
			sc.add(new SelectorItemInfo("voucherState"));
			ActProVoucherFactory.getRemoteInstance().updatePartial(actProVoucher, sc);
		}
		//刷新
		refreshCurPage();
	}
	
	
	/**
	 * output createNewData method
	 */
	protected com.kingdee.bos.dao.IObjectValue createNewData()
	{
		com.kingdee.eas.custom.businessbills.ActProVoucherInfo objectValue = new com.kingdee.eas.custom.businessbills.ActProVoucherInfo();
		objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));

		return objectValue;
	}

	/*会计科目F7过滤*/
	public static void makeAccountF7(IColumn column,CoreUIObject coreui, boolean isProfitCenter) {
				//兼容分录
				KDBizPromptBox bizPrompt = new KDBizPromptBox();
	            CompanyOrgUnitInfo company = SysContext.getSysContext().getCurrentFIUnit();
	            try {
	                  company = GlUtils.getCompanyById(company.getId().toString());
	            } catch (EASBizException e) {
	                  logger.error(e.getMessage());
	            } catch (BOSException e) {
	                  logger.error(e.getMessage());
	            }
	            FilterInfo filter = new FilterInfo();
	            FilterItemCollection fic = filter.getFilterItems();
	            fic.add(new FilterItemInfo("companyID.id", company.getId().toString()));
	            if (company.getAccountTable() != null) {
	                  fic.add(new FilterItemInfo("accountTableID.id", company.getAccountTable().getId().toString()));
	                  if (isProfitCenter) {
	                        fic.add(new FilterItemInfo("IsProfitCenter", Boolean.TRUE));
	                        filter.setMaskString("#0 and #1 and #2");
	                  }else{
	                        filter.setMaskString("#0 and #1");
	                  }
	            } else {
	                  if (isProfitCenter) {
	                        fic.add(new FilterItemInfo("IsProfitCenter", Boolean.TRUE));
	                        filter.setMaskString("#0 and #1 ");
	                  }else{
	                        filter.setMaskString("#0");
	                  }
	            }
	            AccountPromptBox apb = new AccountPromptBox(coreui, company, filter,false, true);
	            EntityViewInfo myevi = new EntityViewInfo();
	            myevi.setFilter(filter);
	            bizPrompt.setSelector(apb);
	            bizPrompt.setEntityViewInfo(myevi);
	            bizPrompt.setEditable(true);
	            bizPrompt.setEditFormat("$number$");
	            bizPrompt.setDisplayFormat("$number$");
	            bizPrompt.setCommitFormat("$number$");
	            bizPrompt.setQueryInfo("com.kingdee.eas.basedata.master.account.app.F7AccountViewQuery");
	            SelectorItemCollection sc = new SelectorItemCollection();
	            sc.add(new SelectorItemInfo("*"));
	            sc.add(new SelectorItemInfo("CAA.*"));
	            bizPrompt.setSelectorCollection(sc);
	            //默认F7控件
	            KDTDefaultCellEditor CEFyType = new KDTDefaultCellEditor(bizPrompt);
	            column.setEditor(CEFyType);
	      }
}