/**
 * output package name
 */
package com.kingdee.eas.custom.basedata.client;

import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import javax.swing.JLabel;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import org.apache.log4j.Logger;
import org.apache.taglibs.standard.lang.jpath.adapter.Convert;

import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.data.SortType;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SorterItemCollection;
import com.kingdee.bos.metadata.entity.SorterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.eas.base.permission.client.longtime.ILongTimeTask;
import com.kingdee.eas.base.permission.client.longtime.LongTimeDialog;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.basedata.BankAccountFactory;
import com.kingdee.eas.custom.basedata.BankAccountInfo;
import com.kingdee.eas.custom.bills.PutPaymentCollection;
import com.kingdee.eas.custom.bills.PutPaymentFactory;
import com.kingdee.eas.custom.bills.PutPaymentInfo;
import com.kingdee.eas.custom.businessbills.ChangeManageAssEntryCollection;
import com.kingdee.eas.custom.businessbills.ChangeManageAssEntryFactory;
import com.kingdee.eas.custom.businessbills.ChangeManageAssEntryInfo;
import com.kingdee.eas.custom.businessbills.ChangeManageCollection;
import com.kingdee.eas.custom.businessbills.ChangeManageEntryCollection;
import com.kingdee.eas.custom.businessbills.ChangeManageEntryFactory;
import com.kingdee.eas.custom.businessbills.ChangeManageEntryInfo;
import com.kingdee.eas.custom.businessbills.ChangeManageFactory;
import com.kingdee.eas.custom.businessbills.InterfaceLogCollection;
import com.kingdee.eas.custom.businessbills.InterfaceLogFactory;
import com.kingdee.eas.custom.businessbills.InterfaceLogInfo;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillCollection;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillFactory;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryFactory;
import com.kingdee.eas.custom.businessbills.tenantStatus;
import com.kingdee.eas.custom.util.CheckValue;
import com.kingdee.eas.custom.util.RefreshVoucherUtil;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;

/**
 * output class name
 */
public class BankAccountListUI extends AbstractBankAccountListUI
{
    private static final Logger logger = CoreUIObject.getLogger(BankAccountListUI.class);
    
    /**
     * output class constructor
     */
    public BankAccountListUI() throws Exception
    {
        super();
    }

    @Override
    public void onLoad() throws Exception {
    	super.onLoad();
    	this.btnPrint.setVisible(false);
    	this.btnPrintPreview.setVisible(false);
    	this.btnLocate.setVisible(false);
    	this.redo.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
    	/*
    	 * 新增动作放开限制
    	 * @date 2020.04.17 新需求优化，用于控制不同公司对于的银行科数据维护
    	 * @askFrom 国药-杨雯静
    	 */
    	this.actionAddNew.setVisible(true);
    	this.actionRedo.setEnabled(true);
    }
    
    @Override
    protected FilterInfo getDefaultFilterForQuery() {
    	FilterInfo filter = new FilterInfo();
    	CompanyOrgUnitInfo companyFI = SysContext.getSysContext().getCurrentFIUnit();
    	String id=companyFI.getId().toString();
    	String longName = companyFI.getLongNumber().toString()+"%";
    	//是否是虚体 
    	//是：true 否：false 
    	if(!companyFI.isIsBizUnit()){
    		filter.getFilterItems().add(new FilterItemInfo("CU.longNumber" ,longName , CompareType.LIKE));
    	}else{
    		filter.getFilterItems().add(new FilterItemInfo("CU.id" ,id , CompareType.EQUALS));
    	}
    	return filter;
//    	return super.getDefaultFilterForQuery();
    }
    
    /**
     * output storeFields method
     */
    public void storeFields()
    {
        super.storeFields();
    }
    
    @Override
    protected String getEditUIModal() {
    	// TODO Auto-generated method stub
    	return "com.kingdee.eas.base.uiframe.client.UIModelDialogFactory";
    }
   
	@Override
	protected void beforeExcutQuery(EntityViewInfo ev) {
		SorterItemCollection sortCol = new SorterItemCollection();
		SorterItemInfo sort1 = new SorterItemInfo("createTime");		
		sort1.setSortType(SortType.DESCEND);
		sortCol.add(sort1);
		ev.setSorter(sortCol);
		ev.getSorter().add(new SorterItemInfo("createTime"));
		super.beforeExcutQuery(ev);
	}
	
	@Override
	public void actionRedo_actionPerformed(ActionEvent e) throws Exception {
		
    	LongTimeDialog  myDialog = new LongTimeDialog(new Frame());
    	myDialog.setTitle("接口日志");
		
//    	InterfaceLogCollection A = InterfaceLogFactory.getRemoteInstance().getInterfaceLogCollection("where errorReason like '%银行账号维护表未维护%' or errorReason like '%未维护%对应的银行账号%'");
		((JLabel)myDialog.getContentPane().getComponent(1)).setText("正在重新执行报文......");
		myDialog.setLongTimeTask(new ILongTimeTask() {
			public Object exec() throws Exception {
		
		
		int count=0;
		try{
		InterfaceLogCollection ic=new InterfaceLogCollection();
//		for(int i=0;i<idlist.size();i++)
//		{
//			Object obj=idlist.get(i);
//			InterfaceLogInfo ii=InterfaceLogFactory.getRemoteInstance().getInterfaceLogInfo("where id='"+obj+"'");
//	          ic.add(ii);
//			
//		}
		String errMsg = "";
		ic = InterfaceLogFactory.getRemoteInstance().getInterfaceLogCollection("where errorReason like '%银行账号维护表未维护%' or errorReason like '%未维护%对应的银行账号%'");
		
		ic.sort("createTime");
		for(int i=0;i<ic.size();i++){
			InterfaceLogInfo ii=ic.get(i);
			errMsg = ii.getErrorReason();
			//			if(ii.isIsTest()||ii.isIsSuccess()||ii.isIsPartSuccess()){
			//				count++;
			//				continue;
			//			}
			ii.put("bankAccount", true);	//为了来自银行科目的调用不校验
			InterfaceLogFactory.getRemoteInstance().redo(ii);
			InterfaceLogInfo info = InterfaceLogFactory.getRemoteInstance().getInterfaceLogInfo(new ObjectUuidPK(ii.getId()));
			if(!"正常".equals(info.getErrorType())){
				InterfaceLogFactory.getRemoteInstance().update(new ObjectUuidPK(ii.getId()),ii);
				throw new Exception(info.getErrorReason());
				
			}else{
				/**
				 * 重跑报文后续操作
				 * 前提：筛选日志业务类型为：putPayment的数据
				 * 1.修改投放单的业务合同状态（起租）
				 * 2.遍历合同，查找坐扣数据，根据eleasingId 修改起租单数据
				 * 3.删除预制证及凭证，生成预制证和凭证
				 */
				//日志业务类型
				String type=ii.getBizTypeEnum()==null?"":ii.getBizTypeEnum().getValue().toString();
				if(type.equals("putPayment")){
					String json = file2String(ii.getJsonFile());
					JSONObject obj=null;
					try{
						obj= JSONObject.fromObject(json);
					}catch(Exception e){	
						obj=null;
					}
					Map<String,String> map=obj;
					String contractID =  genConByDetailsJsonMap(map,"details","putPayment");
					Set<String> planSet = genPlanIdByDetailsJsonMap(map, "details", "putPayment");
					ChangeManageCollection cc = null;
					//资金投放报文，查询是否有起租单
					cc = ChangeManageFactory.getRemoteInstance().getChangeManageCollection("where description = '合同起租' and contract.number = '"+contractID+"'");
					if(cc.size()>0){
						PutPaymentCollection pc = null;
						pc = PutPaymentFactory.getRemoteInstance().getPutPaymentCollection("select *,entrys.*,entrys.payType.*,entrys.costType.*,entrys.mappCostType.*  where bizNumber.number = '"+contractID+"'");
						if(pc.size()>0){

							for (int j = 0; j < pc.size(); j++) {
								//第一步	修改投放单的业务合同状态（起租）
								PutPaymentInfo pi = pc.get(j);
								pi.setStatus(tenantStatus.start);
								PutPaymentFactory.getRemoteInstance().update(new ObjectUuidPK(pi.getId()), pi);
							}
							//第二步	遍历合同，查找坐扣数据，根据eleasingId 修改起租单数据
							TenantContractEntryCollection tr = null;
							TenantContractAssEntryCollection ta = null;
							for (String eleasingId : planSet) {
								tr = TenantContractEntryFactory.getRemoteInstance().getTenantContractEntryCollection(" where eleasingId = '"+eleasingId+"' and parent.isLast = 1 ");
								ta = TenantContractAssEntryFactory.getRemoteInstance().getTenantContractAssEntryCollection(" where eleasingId = '"+eleasingId+"' and parent.isLast = 1 ");
								if(tr.size()>0){
									ChangeManageEntryCollection car = ChangeManageEntryFactory.getRemoteInstance().getChangeManageEntryCollection(" where planIdBefore = '"+eleasingId+"' and parent.description = '合同起租'");
									ChangeManageEntryInfo cr = car.get(0);	
									if(!CheckValue.getValueIsNull(tr.get(0).getPutPayAmount())){
										cr.setPutPayAmount(tr.get(0).getPutPayAmount());
									}
									if(!CheckValue.getValueIsNull(tr.get(0).getRevRent())){
										cr.setRevAmount(tr.get(0).getRevRent());
									}
									ChangeManageEntryFactory.getRemoteInstance().update(new ObjectUuidPK(cr.getId()),cr);
								}else if(ta.size()>0){
									ChangeManageAssEntryCollection caa = ChangeManageAssEntryFactory.getRemoteInstance().getChangeManageAssEntryCollection(" where planIdBefore = '"+eleasingId+"' and parent.description = '合同起租'");
									ChangeManageAssEntryInfo ca = caa.get(0);
									if(!CheckValue.getValueIsNull(ta.get(0).getPutPayAmount())){
										ca.setPutPayAmount(ta.get(0).getPutPayAmount());
										ca.setRevDate(ta.get(0).getActualDate());
									}
									if(!CheckValue.getValueIsNull(ta.get(0).getCancelAmount())){
										ca.setRevAmount(ta.get(0).getCancelAmount());
									}
									ChangeManageAssEntryFactory.getRemoteInstance().update(new ObjectUuidPK(ca.getId()),ca);
								}
							}

							HashSet<String> hashSet = new HashSet<String>();
							for (int j = 0; j < cc.size(); j++) {
								hashSet.add(cc.get(j).getId().toString());
							}
							//第三部	删除预制证及凭证，生成预制证和凭证
							RefreshVoucherUtil.deleteAndCreateVoucher(hashSet, "UP_MODEL_TEMPLATE");
							count++;

						}
					}
				}
			}
		}
		MsgBox.showInfo("重新调用成功，共"+count+"条");
		}catch(Exception ee){
	   		MsgBox.showWarning("第"+(count)+"条重新执行报文失败："+ee.getMessage());
	   		
    		return false;
		}
		
		return true;
			}

//			@Override
			public void afterExec(Object arg0) throws Exception {
				// TODO Auto-generated method stub
				
			}});
		myDialog.show();
		super.actionRedo_actionPerformed(e);
	}
	
    protected String genConByDetailsJsonMap(Map<String,String> map,String detailsKey,String _from)throws Exception
    {
    	String contractNumber = null;
    	String planId = null;
    	Set<String> planIdSet =new HashSet<String>();
    	Object[] entryObjs=null;
    	try{ 
    	JSONArray json=JSONArray.fromObject(map.get(detailsKey));
    	entryObjs =json.toArray();
    	}catch(Exception e){
    		throw new Exception("JSON解析出错"+e.getMessage());
     	}
    	 
    	//所有明细信息在一起的列表，待分组
    	 for(int i=0;i<entryObjs.length;i++)
    	{
    	  	  String entryObjStr=entryObjs[i].toString();
        	  Map<String,String> entryMap=JSONObject.fromObject(entryObjStr);
        	  contractNumber=format(entryMap,"contractNumber");
        	  planId=format(entryMap,"planId");
        	  planIdSet.add(planId);
    	}
		
		return contractNumber;
    	 	
    }
    
    protected Set<String>  genPlanIdByDetailsJsonMap(Map<String,String> map,String detailsKey,String _from)throws Exception
    {
    	String planId = null;
    	Set<String> planIdSet =new HashSet<String>();
    	Object[] entryObjs=null;
    	try{ 
    	JSONArray json=JSONArray.fromObject(map.get(detailsKey));
    	entryObjs =json.toArray();
    	}catch(Exception e){
    		throw new Exception("JSON解析出错"+e.getMessage());
     	}
    	 
    	//所有明细信息在一起的列表，待分组
    	 for(int i=0;i<entryObjs.length;i++)
    	{
    	  	  String entryObjStr=entryObjs[i].toString();
        	  Map<String,String> entryMap=JSONObject.fromObject(entryObjStr);
        	  planId=format(entryMap,"planId");
        	  planIdSet.add(planId);
    	}
		
		return planIdSet;
    	 	
    }
    
    //默认必填文本类，无传入默认值
    private String format(Map _map,String _key) throws Exception{
    		if(_map.containsKey(_key)){
    			if(_map.get(_key)==null||Convert.toString(_map.get(_key)).trim().equals("")){//值不存在，即指定为空值
    			
    				throw new Exception("字段"+_key+"：不能为空");
    			}
       			else{
       			String rs=Convert.toString(_map.get(_key)).trim();	 
	    			return rs;
	    		}
    		}
    		else{ //键不存在
     			throw new Exception("map中不存在键:"+_key+"且此字段必填");
    		}
    }
    
	public static  String file2String(byte[] file)throws Exception{
   	 String str =null;
	 try{
	 str=new String(file, "GBK");
	 }catch(Exception e){}
	 return str;
    }
	
	
    /**
     * output tblMain_tableClicked method
     */
    protected void tblMain_tableClicked(com.kingdee.bos.ctrl.kdf.table.event.KDTMouseEvent e) throws Exception
    {
        super.tblMain_tableClicked(e);
    }

    /**
     * output menuItemImportData_actionPerformed method
     */
    protected void menuItemImportData_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
        super.menuItemImportData_actionPerformed(e);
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
     * 新增Action
     */
    public void actionAddNew_actionPerformed(ActionEvent e) throws Exception
    {
    	/*
    	 * 判断是否为从新增入口进入-标记
    	 * @date 2020.04.17
    	 * @askFrom 国药-杨雯静
    	 */
    	SysContext.getSysContext().setProperty("isAddNew", true);
        super.actionAddNew_actionPerformed(e);
    }

    /**
     * output actionView_actionPerformed
     */
    public void actionView_actionPerformed(ActionEvent e) throws Exception
    {
    	SysContext.getSysContext().setProperty("isAddNew", false);
    	super.actionView_actionPerformed(e);
    }

    /**
     * output actionEdit_actionPerformed
     */
    public void actionEdit_actionPerformed(ActionEvent e) throws Exception
    {
    	checkSelected();
    	ArrayList<?> selectedIdValues = getSelectedIdValues();
    	for(int i=0;i<selectedIdValues.size();i++){
    		try {
    			BankAccountInfo bankAccountInfo = BankAccountFactory.getRemoteInstance().getBankAccountInfo("select *,accountBank.*,accountView.*,bank.* where id='"+selectedIdValues.get(i).toString()+"'");
				if(bankAccountInfo != null){
					String number = bankAccountInfo.getNumber();
					if(number != null && !"".equals(number) && "SGXZ".equals(number)){
						SysContext.getSysContext().setProperty("isAddNew", true);
					}else{
						SysContext.getSysContext().setProperty("isAddNew", false);
					}
				}
			} catch (Exception ex) {
				logger.error(ex.getMessage());
			} 
    	}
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
     * output actionRefresh_actionPerformed
     */
    public void actionRefresh_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionRefresh_actionPerformed(e);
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
     * output actionLocate_actionPerformed
     */
    public void actionLocate_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionLocate_actionPerformed(e);
    }

    /**
     * output actionQuery_actionPerformed
     */
    public void actionQuery_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionQuery_actionPerformed(e);
    }

    /**
     * output actionImportData_actionPerformed
     */
    public void actionImportData_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionImportData_actionPerformed(e);
    }

    /**
     * output actionAttachment_actionPerformed
     */
    public void actionAttachment_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionAttachment_actionPerformed(e);
    }

    /**
     * output actionExportData_actionPerformed
     */
    public void actionExportData_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionExportData_actionPerformed(e);
    }

    /**
     * output actionToExcel_actionPerformed
     */
    public void actionToExcel_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionToExcel_actionPerformed(e);
    }

    /**
     * output actionStartWorkFlow_actionPerformed
     */
    public void actionStartWorkFlow_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionStartWorkFlow_actionPerformed(e);
    }

    /**
     * output actionPublishReport_actionPerformed
     */
    public void actionPublishReport_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionPublishReport_actionPerformed(e);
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
     * output actionQueryScheme_actionPerformed
     */
    public void actionQueryScheme_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionQueryScheme_actionPerformed(e);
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
		
        return objectValue;
    }

}