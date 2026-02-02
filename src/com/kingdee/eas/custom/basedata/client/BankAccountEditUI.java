/**
 * output package name
 */
package com.kingdee.eas.custom.basedata.client;

import java.awt.event.*;
import java.util.UUID;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox;
import com.kingdee.bos.ctrl.swing.event.DataChangeEvent;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.eas.basedata.assistant.AccountBankInfo;
import com.kingdee.eas.basedata.assistant.BankInfo;
import com.kingdee.eas.basedata.master.account.AccountViewInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.basedata.BankAccountFactory;
import com.kingdee.eas.custom.basedata.PayFundInfo;
import com.kingdee.eas.fi.gr.fast.log.CompanyInOrgUnit;
import com.kingdee.eas.framework.*;

/**
 * output class name
 */
public class BankAccountEditUI extends AbstractBankAccountEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(BankAccountEditUI.class);
    
    /**
     * output class constructor
     */
    public BankAccountEditUI() throws Exception
    {
        super();
    }
    /**
     * output loadFields method
     */
    public void loadFields()
    {
    	
    	
        super.loadFields();


        if(this.editData.getId()!=null){
        	try {
				this.editData=BankAccountFactory.getRemoteInstance().getBankAccountInfo("select *,accountBank.*,accountView.*,bank.* where id='"+this.editData.getId()+"'");
			} catch (EASBizException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (BOSException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
        }
    	if(prmtsettlement.getValue()!=null){
    		PayFundInfo settlement = (PayFundInfo) prmtsettlement.getValue();
    		String payFundNumber = settlement.getNumber();
    		
    		//电汇---银行账户
    		if("JSFS_1".equals(payFundNumber)){    		
    			prmtbank.setValue(this.editData.getAccountBank());
    		}else if("JSFS_2".equals(payFundNumber)||"JSFS_3".equals(payFundNumber)){
    			prmtbank.setValue(this.editData.getBank());
    		}
    	}
        txtbankSimpleName.setText(this.editData.getBankSimpleName());
//        prmtaccountView.setValue(this.editData.getAccountView());
    }

	@Override
    public void onLoad() throws Exception {
    	super.onLoad();
    	/*
    	 * 判断是否为新增动作
    	 * @description 新增动作，则放开对应的限制
    	 */
    	Boolean isAddNew =Boolean.parseBoolean(SysContext.getSysContext().getProperty("isAddNew").toString());
    	if(isAddNew){
    		setObject4AddNew();
    	}else{
    		if(!"SGXZ".equals(this.editData.getNumber())){
    			 this.contsettlement.setEnabled(false);
            	 this.contBanktxt.setEnabled(false);
            	 this.contcompany.setEnabled(false);
            	 this.conteleAccount.setEnabled(false);
            	 this.conteleNumber.setEnabled(false);
    		}
        	setObject();
           	if(prmtsettlement.getValue()!=null){
        		PayFundInfo settlement = (PayFundInfo) prmtsettlement.getValue();
        		String payFundNumber = settlement.getNumber();
        		
        		//电汇---银行账户
        		if("JSFS_1".equals(payFundNumber)){    		
        			prmtbank.setValue(this.editData.getAccountBank());
        		}else if("JSFS_2".equals(payFundNumber)||"JSFS_3".equals(payFundNumber)){
        			prmtbank.setValue(this.editData.getBank());
        		}
        	}
           	this.prmtsettlement.setEnabled(false);
           	this.actionAddNew.setVisible(false);
    	}
    }
    
	@Override
    protected void prmtcompany_dataChanged(DataChangeEvent e) throws Exception {
    	CompanyOrgUnitInfo newValue = (CompanyOrgUnitInfo) e.getNewValue();
    	CompanyOrgUnitInfo oldValue = (CompanyOrgUnitInfo) e.getOldValue();
    	if(newValue!=null&&oldValue!=null&&newValue.equals(oldValue)){
    		return;
    	}else{
    		prmtaccountView.setValue(null);
    	}
    	setObject();
    	super.prmtcompany_dataChanged(e);
    }
    
     private void setObject() {
		BOSUuid number = SysContext.getSysContext().getCurrentCtrlUnit().getId();
    	String companyId = "";
    	String payFundNumber = "";
    	String accountNumber = "";
    	if(prmtcompany.getValue()!=null){
    		CompanyOrgUnitInfo  company = (CompanyOrgUnitInfo)prmtcompany.getValue();
    		companyId = company.getId().toString();
    	}
    	if(prmtaccountView.getValue()!=null){
    		AccountViewInfo account  = (AccountViewInfo) prmtaccountView.getValue() ;
    		accountNumber = account.getNumber();
    	}
    	
    	//科目过滤
    	EntityViewInfo acEntity = new EntityViewInfo(); 
    	FilterInfo acFilter = new FilterInfo();
    	acFilter.getFilterItems().add(new FilterItemInfo("accountView.number","1002%",CompareType.LIKE));
    	acFilter.getFilterItems().add(new FilterItemInfo("accountView.number","1012%",CompareType.LIKE));
    	acFilter.getFilterItems().add(new FilterItemInfo("accountView.isLeaf",1,CompareType.EQUALS));
    	acFilter.getFilterItems().add(new FilterItemInfo("accountView.cu.id",companyId,CompareType.EQUALS));
    	acFilter.setMaskString("(#0 or #1 )and #2 and #3");
    	acEntity.setFilter(acFilter); 
    	prmtaccountView.setEntityViewInfo(acEntity);
    	
    	
    	if(prmtsettlement.getValue()!=null){
    		PayFundInfo settlement = (PayFundInfo) prmtsettlement.getValue();
    		payFundNumber = settlement.getNumber();
    		
    		//电汇---银行账户
    		if("JSFS_1".equals(payFundNumber)){

    			prmtbank.setQueryInfo("com.kingdee.eas.basedata.assistant.app.AccountBankQuery");
    			EntityViewInfo entity = new EntityViewInfo(); 
    			FilterInfo filter = new FilterInfo();
    			filter.getFilterItems().add(new FilterItemInfo("account.number",accountNumber,CompareType.EQUALS));
    			filter.getFilterItems().add(new FilterItemInfo("company.id",companyId,CompareType.EQUALS));
    			filter.setMaskString("#0 and #1");
    			entity.setFilter(filter); 
        		prmtbank.setEntityViewInfo(entity);
        		prmtbank.setValue(null);
        
    			//银行汇票---金融机构
    		}else if("JSFS_2".equals(payFundNumber)||"JSFS_3".equals(payFundNumber)){
    			//辅助核算项过滤
    			prmtbank.setQueryInfo("com.kingdee.eas.basedata.assistant.app.BankQuery");
        		EntityViewInfo entity = new EntityViewInfo(); 
        		FilterInfo filter = new FilterInfo();
//        		filter.getFilterItems().add(new FilterItemInfo("CU.id",companyId,CompareType.EQUALS));
//        		filter.setMaskString("#0 ");
        		entity.setFilter(filter); 
        		prmtbank.setEntityViewInfo(entity);
        		prmtbank.setValue(null);
        		
    		}else {
    			
    		}
    	}
	}
	
     /**
      * 新增动作，设置对应控件的可见性
      * @date 2020.04.17
      * @description 用于银行科目新增动作
      */
     private void setObject4AddNew() {
    	 this.contsettlement.setEnabled(true);
    	 this.contBanktxt.setEnabled(true);
    	 this.contcompany.setEnabled(true);
    	 this.conteleAccount.setEnabled(true);
    	 this.conteleNumber.setEnabled(true);
    	 this.btnAddNew.setVisible(false);//新增按钮隐藏
    	 this.btnEdit.setVisible(false);//修改按钮隐藏
    	 txtNumber.setText("SGXZ_"+UUID.randomUUID().toString().replace("-", ""));//设置编号标记-SGXZ+UUID-标记为手工新增
 	}
     
    /**
     * output storeFields method
     */
    public void storeFields()
    {	
        super.storeFields();
        this.editData.setBankSimpleName(txtbankSimpleName.getText());
        this.editData.setAccountView((AccountViewInfo) prmtaccountView.getValue());
    
        Object obj = prmtbank.getValue();
        if(obj==null){
        	this.editData.setBank(null);
        	this.editData.setAccountBank(null);
        }
        else{
        if(obj instanceof BankInfo){
        	this.editData.setBank((BankInfo)obj);
        	
        }
        else if(obj instanceof AccountBankInfo){
        	this.editData.setAccountBank((AccountBankInfo)obj);
        } 
        }
    }

    @Override
    protected void prmtsettlement_dataChanged(DataChangeEvent e)
    		throws Exception {
    	PayFundInfo newValue = (PayFundInfo) e.getNewValue();
    	PayFundInfo oldValue = (PayFundInfo) e.getOldValue();
    	if(newValue!=null&&oldValue!=null&&newValue.equals(oldValue)){
    		return;
    	}
    	String newNumber = newValue == null?"":newValue.getNumber();
    	String companyId = "";
    	String accountNumber = "";
    	if(prmtcompany.getValue()!=null){
    		CompanyOrgUnitInfo  company = (CompanyOrgUnitInfo)prmtcompany.getValue();
    		companyId = company.getId().toString();
    	}
    	if(prmtaccountView.getValue()!=null){
    		AccountViewInfo account  = (AccountViewInfo) prmtaccountView.getValue() ;
    		accountNumber = account.getNumber();
    	}
    	if("JSFS_1".equals(newNumber)){
			prmtbank.setQueryInfo("com.kingdee.eas.basedata.assistant.app.AccountBankQuery");
			EntityViewInfo entity = new EntityViewInfo(); 
			FilterInfo filter = new FilterInfo();
			filter.getFilterItems().add(new FilterItemInfo("account.number",accountNumber,CompareType.EQUALS));
			filter.getFilterItems().add(new FilterItemInfo("company.id",companyId,CompareType.EQUALS));
			filter.setMaskString("#0 and #1");
			entity.setFilter(filter); 
    		prmtbank.setEntityViewInfo(entity);
    		prmtbank.setValue(null);
    	}else if("JSFS_2".equals(newNumber)||"JSFS_3".equals(newNumber)){
    		prmtbank.setQueryInfo("com.kingdee.eas.basedata.assistant.app.BankQuery");
    		EntityViewInfo entity = new EntityViewInfo(); 
    		FilterInfo filter = new FilterInfo();
//    		filter.getFilterItems().add(new FilterItemInfo("CU.id",companyId,CompareType.EQUALS));
//    		filter.setMaskString("#0 ");
    		entity.setFilter(filter); 
    		prmtbank.setEntityViewInfo(entity);
    		prmtbank.setValue(null);
    	}
    	EntityViewInfo acEntity = new EntityViewInfo(); 
    	FilterInfo acFilter = new FilterInfo();
    	acFilter.getFilterItems().add(new FilterItemInfo("accountView.number","1002%",CompareType.LIKE));
    	acFilter.getFilterItems().add(new FilterItemInfo("accountView.number","1012%",CompareType.LIKE));
    	acFilter.getFilterItems().add(new FilterItemInfo("accountView.isLeaf",1,CompareType.EQUALS));
    	acFilter.getFilterItems().add(new FilterItemInfo("accountView.cu.id",companyId,CompareType.EQUALS));
    	acFilter.setMaskString("(#0 or #1 )and #2 and #3");
    	acEntity.setFilter(acFilter); 
    	prmtaccountView.setEntityViewInfo(acEntity);
    	super.prmtsettlement_dataChanged(e);
    }
    
    @Override
    protected void prmtaccountView_dataChanged(DataChangeEvent e)
    		throws Exception {
    	AccountViewInfo newValue = (AccountViewInfo) e.getNewValue();
    	AccountViewInfo oldValue = (AccountViewInfo) e.getOldValue();
    	if(newValue!=null&&oldValue!=null&&newValue.equals(oldValue)){
    		return;
    	}
    	String companyId = "";
    	String fundNumber = "";
    	if(prmtcompany.getValue()!=null){
    		CompanyOrgUnitInfo  company = (CompanyOrgUnitInfo)prmtcompany.getValue();
    		companyId = company.getId().toString();
    	}
    	if(prmtsettlement.getValue()!=null){
    		PayFundInfo fundInfo  = (PayFundInfo) prmtsettlement.getValue() ;
    		fundNumber = fundInfo.getNumber();
    	}
    	if("JSFS_1".equals(fundNumber)){
			prmtbank.setQueryInfo("com.kingdee.eas.basedata.assistant.app.AccountBankQuery");
			EntityViewInfo entity = new EntityViewInfo(); 
			FilterInfo filter = new FilterInfo();
			filter.getFilterItems().add(new FilterItemInfo("account.number",newValue,CompareType.EQUALS));
			filter.getFilterItems().add(new FilterItemInfo("company.id",companyId,CompareType.EQUALS));
			filter.setMaskString("#0 and #1");
			entity.setFilter(filter); 
    		prmtbank.setEntityViewInfo(entity);
    		prmtbank.setValue(null);
    	}else if("JSFS_2".equals(fundNumber)||"JSFS_3".equals(fundNumber)){
    		prmtbank.setQueryInfo("com.kingdee.eas.basedata.assistant.app.BankQuery");
    		EntityViewInfo entity = new EntityViewInfo(); 
    		FilterInfo filter = new FilterInfo();
//    		filter.getFilterItems().add(new FilterItemInfo("CU.id",companyId,CompareType.EQUALS));
//    		filter.setMaskString("#0 ");
    		entity.setFilter(filter); 
    		prmtbank.setEntityViewInfo(entity);
    		prmtbank.setValue(null);
    	}
    	
    	super.prmtaccountView_dataChanged(e);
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
        //super.actionSave_actionPerformed(e);
       storeFields();
       getBizInterface().save(this.editData);
       doAfterSave(new ObjectUuidPK(this.editData.getId()));
       
    }

    /**
     * output actionSubmit_actionPerformed
     */
    public void actionSubmit_actionPerformed(ActionEvent e) throws Exception
    {
    	storeFields();
        getBizInterface().submit(this.editData);
        doAfterSubmit(new ObjectUuidPK(this.editData.getId()));
    	//super.actionSubmit_actionPerformed(e);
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
        String number = this.editData.getNumber();
        if(number != null && !"".equals(number) && "SGXZ".equals(number)){
        	setObject4AddNew();
        	 this.prmtsettlement.setEnabled(true);
        }else{
        	 this.contsettlement.setEnabled(false);
        	 this.contBanktxt.setEnabled(false);
        	 this.contcompany.setEnabled(false);
        	 this.conteleAccount.setEnabled(false);
        	 this.conteleNumber.setEnabled(false);
        	 this.prmtsettlement.setEnabled(false);
        }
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
        return com.kingdee.eas.custom.basedata.BankAccountFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.basedata.BankAccountInfo objectValue = new com.kingdee.eas.custom.basedata.BankAccountInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));
		
        return objectValue;
    }

}