/**
 * output package name
 */
package com.kingdee.eas.custom.gl.ebd.basedata.client;

import java.awt.Color;
import java.awt.event.*;
import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox;
import com.kingdee.bos.ctrl.kdf.table.ICell;
import com.kingdee.bos.ctrl.kdf.table.IRow;
import com.kingdee.bos.ctrl.kdf.table.KDTDefaultCellEditor;
import com.kingdee.bos.ctrl.kdf.table.KDTSelectManager;
import com.kingdee.bos.ctrl.kdf.table.event.KDTPropertyChangeEvent;
import com.kingdee.bos.ctrl.kdf.table.event.KDTPropertyChangeListener;
import com.kingdee.bos.ctrl.kdf.table.util.KDTableUtil;
import com.kingdee.bos.ctrl.swing.event.DataChangeEvent;
import com.kingdee.bos.ctrl.swing.event.DataChangeListener;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.base.core.fi.gl.GLUtilPorcessFactory;
import com.kingdee.eas.basedata.master.account.AccountTableFactory;
import com.kingdee.eas.basedata.master.account.AccountTableInfo;
import com.kingdee.eas.basedata.master.account.AccountViewParser;
import com.kingdee.eas.basedata.master.account.client.AccountPromptBox;
import com.kingdee.eas.basedata.master.auxacct.AsstActTypeInfo;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeGroupInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitCollection;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.cp.bc.client.ExpenseTypePromptBox;
//import com.kingdee.eas.custom.account.client.AsstActTypeChangeUI.AssistChangeInfo;
//import com.kingdee.eas.custom.account.client.AsstActTypeChangeUI.AsstActTypeDefaultInfo;
import com.kingdee.eas.framework.*;

/**
 * output class name
 */
public class ExpenseTypeAccountMappingEditUI extends AbstractExpenseTypeAccountMappingEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(ExpenseTypeAccountMappingEditUI.class);
    
    /**
     * output class constructor
     */
    public ExpenseTypeAccountMappingEditUI() throws Exception
    {
        super();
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

    @Override
    public void onLoad() throws Exception {
    	super.onLoad();
    	//设置会计科目默认F7控件
    	initAccountF7();
    	//设置费用类型默认F7控件
    	initExpenseTypeF7();
    	//设置具体分录行的辅助核算控件
    	this.kdtEntry.addKDTPropertyChangeListener(new KDTPropertyChangeListener(){
			@Override
			public void propertyChange(KDTPropertyChangeEvent e) {
				int colIndex = e.getColIndex();
				//判断辅助核算项类型是否调整，如果调整修改对应行的数据记录
				if ("asstType".equals(kdtEntry.getColumnKey(colIndex))) {
					if (e.getNewValue() != null) {
						try {
							initAssistItemBizBox(e.getRowIndex(),(AsstActTypeInfo)e.getNewValue() );
						} catch (BOSException e1) {
							e1.printStackTrace();
						}
					}else{
						
					}
				}
			}
    		
    	});
    	
    }
   
	
	
    private void initAssistItemBizBox(final int rowIndex,AsstActTypeInfo actTypeInfo) throws BOSException {
		ICell cell = kdtEntry.getRow(rowIndex).getCell("");
		String QueryName = actTypeInfo.getDefaultQueryName();
		KDBizPromptBox prmtAssistItem = new KDBizPromptBox();
		prmtAssistItem.setQueryInfo(QueryName);
		prmtAssistItem.setEditFormat("$number$");
		prmtAssistItem.setDisplayFormat("$number$");
		prmtAssistItem.setCommitFormat("$number$");
		GeneralAsstActTypeGroupInfo grp = actTypeInfo.getGlAsstActTypeGrp();
		String mappingFieldName = actTypeInfo.getAsstHGAttribute();
		GLUtilPorcessFactory.getGLUtilPorcess().assignSelector(prmtAssistItem, grp, mappingFieldName, actTypeInfo.isIsForCompany(), true, null, this, true);
		prmtAssistItem.setEditFormat("$number$");
		prmtAssistItem.setDisplayFormat("$number$");
		prmtAssistItem.setCommitFormat("$number$");
		//TODO add by jiangxiong 2020-01-07 去掉过滤?
		prmtAssistItem.setEditable(true);
//		EntityViewInfo entityViewInfo = prmtAssistItem.getEntityViewInfo();
//		entityViewInfo.setFilter(new FilterInfo());
//		prmtAssistItem.setEntityViewInfo(entityViewInfo);
		//
		KDTDefaultCellEditor itemEditor = new KDTDefaultCellEditor(prmtAssistItem);
		kdtEntry.getRow(rowIndex).getCell("asstActItemNumber").setEditor(itemEditor);
		
		prmtAssistItem.addDataChangeListener(new DataChangeListener(){
			@Override
			public void dataChanged(DataChangeEvent e) {
				assistItem_DataChange(e,rowIndex);
				IObjectValue asstActItem = (IObjectValue)e.getNewValue();
				kdtEntry.getRow(rowIndex).getCell("asstActItemName").setValue(asstActItem.get("name"));
				kdtEntry.getRow(rowIndex).getCell("asstActItemID").setValue(asstActItem.get("id"));
			}
			
		});
	}
    
    
    /**
     * 初始化分录会计科目控件
     */
    private void initAccountF7() {
    	KDBizPromptBox prmtAccount = new KDBizPromptBox();
    	prmtAccount.setName("prmtAccount");
    	prmtAccount.setVisible(true);
    	prmtAccount.setEditFormat("$number$");
    	prmtAccount.setDisplayFormat("$dispalyName$");
    	setAccountF7Filter(prmtAccount);
		KDTDefaultCellEditor cellEditor = new KDTDefaultCellEditor(prmtAccount);
    	prmtAccount.setQueryInfo("com.kingdee.eas.basedata.master.account.app.AccountViewQuery");
		this.kdtEntry.getColumn("accountView").setEditor(cellEditor);
	}

    /**
     * 初始化分录费用类型控件
     */
    private void initExpenseTypeF7(){
    	KDBizPromptBox prmtExpense = new KDBizPromptBox();
		prmtExpense.setEditFormat("$number$");
		prmtExpense.setDisplayFormat("$typeName$-$number$");
		prmtExpense.setCommitFormat("$number$");
    	prmtExpense.setQueryInfo("com.kingdee.eas.cp.bc.app.F7ExpenseTypeQuery");
		ExpenseTypePromptBox selector = new ExpenseTypePromptBox(this);
		selector.setMultiSelect(false);
		prmtExpense.setSelector(selector); 
		prmtExpense.setEnabledMultiSelection(false);
		prmtExpense.setSelectorCollection(getExpenseTypeSelectors());
		KDTDefaultCellEditor cellEditor = new KDTDefaultCellEditor(prmtExpense);
		this.kdtEntry.getColumn("expenseType").setEditor(cellEditor);
    }
    
	
	private  SelectorItemCollection getExpenseTypeSelectors() {
		SelectorItemCollection sic = new SelectorItemCollection();
		sic.add(new SelectorItemInfo("id"));
		sic.add(new SelectorItemInfo("number"));
		sic.add(new SelectorItemInfo("typeName"));
		sic.add(new SelectorItemInfo("isStart"));
		sic.add(new SelectorItemInfo("simpleName"));
		sic.add(new SelectorItemInfo("typeSimpleName"));
		sic.add(new SelectorItemInfo("description"));
		sic.add(new SelectorItemInfo("company.name"));
		sic.add(new SelectorItemInfo("name"));
		sic.add(new SelectorItemInfo("CU.name"));
		sic.add(new SelectorItemInfo("CU.id"));
		sic.add(new SelectorItemInfo("operationType.isEnable"));
		sic.add(new SelectorItemInfo("operationType.id"));
		sic.add(new SelectorItemInfo("operationType.number"));
		sic.add(new SelectorItemInfo("operationType.name"));
		return sic; 
	}
	
    
    
    
	/**
	 * @param prmtAccount
	 * 设置科目控件及辅助账
	 */
	public void setAccountF7Filter(KDBizPromptBox prmtAccount)
	{
		try
		{
			AccountTableInfo accountTable = AccountTableFactory.getRemoteInstance().getAccountTableCollection().get(0);
			CompanyOrgUnitInfo currentFIUnit = SysContext.getSysContext().getCurrentFIUnit();
			AccountPromptBox apb = new AccountPromptBox(this, currentFIUnit, accountTable, null, false, false, false);
			apb.setEnabledMultiSelection(false);
			prmtAccount.setSelector(apb);
		} catch (Exception e) {
			handUIException(e);
		}
	}

    

	
	
	/**
	 * @param e
	 * @param srcRow
	 * 值改变事件
	 */
	protected void assistItem_DataChange(DataChangeEvent e, int rowIndex) {
		//TODO 
		if(e.getNewValue() != null){
			CoreBaseInfo baseInfo = (CoreBaseInfo) e.getNewValue();
//			AssistChangeInfo changeInfo = (AssistChangeInfo) srcRow.getUserObject();
			int index = KDTableUtil.getSelectedRows(kdtEntry)[0];
//			AsstActTypeDefaultInfo defaultInfo = changeInfo.getDefaultInfo(index);
//			defaultInfo.setDefaultInfo(baseInfo);
//			defaultInfo.setDefalutId(baseInfo.getId().toString());
//			defaultInfo.setDefaultNmae((String) baseInfo.get("name"));
//			changeInfo.updateDefaultInfo(index, defaultInfo);
//			srcRow.setUserObject(changeInfo);
		}else{
//			AssistChangeInfo changeInfo = (AssistChangeInfo) srcRow.getUserObject();
//			int index = KDTableUtil.getSelectedRows(kdtEntry)[0];
//			AsstActTypeDefaultInfo defaultInfo = changeInfo.getDefaultInfo(index);
//			defaultInfo.setDefaultInfo(null);
//			defaultInfo.setDefalutId(null);
//			defaultInfo.setDefaultNmae(null);
//			changeInfo.updateDefaultInfo(index, defaultInfo);
//			srcRow.setUserObject(changeInfo);
		}
		
	}

    
    
    /**
     * output actionPageSetup_actionPerformed
     */
    public void actionPageSetup_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionPageSetup_actionPerformed(e);
    }

    /**
     * output actionExitCurrent_actionPerformed
     */
    public void actionExitCurrent_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionExitCurrent_actionPerformed(e);
    }

    /**
     * output actionHelp_actionPerformed
     */
    public void actionHelp_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionHelp_actionPerformed(e);
    }

    /**
     * output actionAbout_actionPerformed
     */
    public void actionAbout_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionAbout_actionPerformed(e);
    }

    /**
     * output actionOnLoad_actionPerformed
     */
    public void actionOnLoad_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionOnLoad_actionPerformed(e);
    }

    /**
     * output actionSendMessage_actionPerformed
     */
    public void actionSendMessage_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionSendMessage_actionPerformed(e);
    }

    /**
     * output actionCalculator_actionPerformed
     */
    public void actionCalculator_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionCalculator_actionPerformed(e);
    }

    /**
     * output actionExport_actionPerformed
     */
    public void actionExport_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionExport_actionPerformed(e);
    }

    /**
     * output actionExportSelected_actionPerformed
     */
    public void actionExportSelected_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionExportSelected_actionPerformed(e);
    }

    /**
     * output actionRegProduct_actionPerformed
     */
    public void actionRegProduct_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionRegProduct_actionPerformed(e);
    }

    /**
     * output actionPersonalSite_actionPerformed
     */
    public void actionPersonalSite_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionPersonalSite_actionPerformed(e);
    }

    /**
     * output actionProcductVal_actionPerformed
     */
    public void actionProcductVal_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionProcductVal_actionPerformed(e);
    }

    /**
     * output actionExportSave_actionPerformed
     */
    public void actionExportSave_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionExportSave_actionPerformed(e);
    }

    /**
     * output actionExportSelectedSave_actionPerformed
     */
    public void actionExportSelectedSave_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionExportSelectedSave_actionPerformed(e);
    }

    /**
     * output actionKnowStore_actionPerformed
     */
    public void actionKnowStore_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionKnowStore_actionPerformed(e);
    }

    /**
     * output actionAnswer_actionPerformed
     */
    public void actionAnswer_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionAnswer_actionPerformed(e);
    }

    /**
     * output actionRemoteAssist_actionPerformed
     */
    public void actionRemoteAssist_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionRemoteAssist_actionPerformed(e);
    }

    /**
     * output actionPopupCopy_actionPerformed
     */
    public void actionPopupCopy_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionPopupCopy_actionPerformed(e);
    }

    /**
     * output actionHTMLForMail_actionPerformed
     */
    public void actionHTMLForMail_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionHTMLForMail_actionPerformed(e);
    }

    /**
     * output actionExcelForMail_actionPerformed
     */
    public void actionExcelForMail_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionExcelForMail_actionPerformed(e);
    }

    /**
     * output actionHTMLForRpt_actionPerformed
     */
    public void actionHTMLForRpt_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionHTMLForRpt_actionPerformed(e);
    }

    /**
     * output actionExcelForRpt_actionPerformed
     */
    public void actionExcelForRpt_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionExcelForRpt_actionPerformed(e);
    }

    /**
     * output actionLinkForRpt_actionPerformed
     */
    public void actionLinkForRpt_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionLinkForRpt_actionPerformed(e);
    }

    /**
     * output actionPopupPaste_actionPerformed
     */
    public void actionPopupPaste_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionPopupPaste_actionPerformed(e);
    }

    /**
     * output actionToolBarCustom_actionPerformed
     */
    public void actionToolBarCustom_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionToolBarCustom_actionPerformed(e);
    }

    /**
     * output actionCloudFeed_actionPerformed
     */
    public void actionCloudFeed_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionCloudFeed_actionPerformed(e);
    }

    /**
     * output actionCloudShare_actionPerformed
     */
    public void actionCloudShare_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionCloudShare_actionPerformed(e);
    }

    /**
     * output actionCloudScreen_actionPerformed
     */
    public void actionCloudScreen_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionCloudScreen_actionPerformed(e);
    }

    /**
     * output actionXunTongFeed_actionPerformed
     */
    public void actionXunTongFeed_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionXunTongFeed_actionPerformed(e);
    }

    /**
     * output actionSave_actionPerformed
     */
    public void actionSave_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionSave_actionPerformed(e);
    }

    /**
     * output actionSubmit_actionPerformed
     */
    public void actionSubmit_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionSubmit_actionPerformed(e);
    }

    /**
     * output actionCancel_actionPerformed
     */
    public void actionCancel_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionCancel_actionPerformed(e);
    }

    /**
     * output actionCancelCancel_actionPerformed
     */
    public void actionCancelCancel_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionCancelCancel_actionPerformed(e);
    }

    /**
     * output actionFirst_actionPerformed
     */
    public void actionFirst_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionFirst_actionPerformed(e);
    }

    /**
     * output actionPre_actionPerformed
     */
    public void actionPre_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionPre_actionPerformed(e);
    }

    /**
     * output actionNext_actionPerformed
     */
    public void actionNext_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionNext_actionPerformed(e);
    }

    /**
     * output actionLast_actionPerformed
     */
    public void actionLast_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionLast_actionPerformed(e);
    }

    /**
     * output actionPrint_actionPerformed
     */
    public void actionPrint_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionPrint_actionPerformed(e);
    }

    /**
     * output actionPrintPreview_actionPerformed
     */
    public void actionPrintPreview_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionPrintPreview_actionPerformed(e);
    }

    /**
     * output actionCopy_actionPerformed
     */
    public void actionCopy_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionCopy_actionPerformed(e);
    }

    /**
     * output actionAddNew_actionPerformed
     */
    public void actionAddNew_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionAddNew_actionPerformed(e);
    }

    /**
     * output actionEdit_actionPerformed
     */
    public void actionEdit_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionEdit_actionPerformed(e);
    }

    /**
     * output actionRemove_actionPerformed
     */
    public void actionRemove_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionRemove_actionPerformed(e);
    }

    /**
     * output actionAttachment_actionPerformed
     */
    public void actionAttachment_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionAttachment_actionPerformed(e);
    }

    /**
     * output actionSubmitOption_actionPerformed
     */
    public void actionSubmitOption_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionSubmitOption_actionPerformed(e);
    }

    /**
     * output actionReset_actionPerformed
     */
    public void actionReset_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionReset_actionPerformed(e);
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
        return com.kingdee.eas.custom.gl.ebd.basedata.ExpenseTypeAccountMappingFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.gl.ebd.basedata.ExpenseTypeAccountMappingInfo objectValue = new com.kingdee.eas.custom.gl.ebd.basedata.ExpenseTypeAccountMappingInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));
		
        return objectValue;
    }

}