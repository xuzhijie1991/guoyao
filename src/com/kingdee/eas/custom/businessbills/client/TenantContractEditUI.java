/**
 * output package name
 */
package com.kingdee.eas.custom.businessbills.client;


import java.awt.Color;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.MouseEvent;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.swing.JLabel;

import org.apache.log4j.Logger;

import bsh.This;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.ctrl.kdf.table.IRow;
import com.kingdee.bos.ctrl.kdf.table.KDTable;
import com.kingdee.bos.ctrl.kdf.table.event.KDTEditEvent;
import com.kingdee.bos.ctrl.kdf.table.event.KDTMouseEvent;
import com.kingdee.bos.ctrl.kdf.table.event.KDTSelectEvent;
import com.kingdee.bos.ctrl.swing.KDMenuItem;
import com.kingdee.bos.ctrl.swing.KDWorkButton;
import com.kingdee.bos.ctrl.swing.event.DataChangeEvent;
import com.kingdee.bos.ctrl.swing.event.DataChangeListener;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.MetaDataPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ui.face.IUIFactory;
import com.kingdee.bos.ui.face.IUIWindow;
import com.kingdee.bos.ui.face.UIException;
import com.kingdee.bos.ui.face.UIFactory;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.base.permission.client.longtime.ILongTimeTask;
import com.kingdee.eas.base.permission.client.longtime.LongTimeDialog;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeCollection;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeFactory;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeInfo;
import com.kingdee.eas.basedata.master.cssp.CustomerInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.OprtState;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.common.client.UIContext;
import com.kingdee.eas.common.client.UIFactoryName;
import com.kingdee.eas.custom.basedata.CostTypeCollection;
import com.kingdee.eas.custom.basedata.CostTypeFactory;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.bills.ContractPackageFactory;
import com.kingdee.eas.custom.bills.PaymentManagementEntryCollection;
import com.kingdee.eas.custom.bills.PaymentManagementEntryFactory;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryCollection;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryFactory;
import com.kingdee.eas.custom.businessbills.ChangeManageCollection;
import com.kingdee.eas.custom.businessbills.ChangeManageFactory;
import com.kingdee.eas.custom.businessbills.ContractChangeTypeEnum;
import com.kingdee.eas.custom.businessbills.RevDirectionEnum;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.TenantContractRevCalEntry;
import com.kingdee.eas.custom.businessbills.TenantContractRevCalEntryCollection;
import com.kingdee.eas.custom.businessbills.tenantStatus;
import com.kingdee.eas.custom.util.GenerateVoucherTempUtil;
import com.kingdee.eas.custom.util.excelUtil;
import com.kingdee.eas.framework.FrameWorkException;
import com.kingdee.eas.scm.im.inv.client.InvClientUtils;
import com.kingdee.eas.scm.im.inv.client.TxtFileFilter;
import com.kingdee.eas.tools.datatask.DatataskParameter;
import com.kingdee.eas.tools.datatask.client.DatataskCaller;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.util.NumericExceptionSubItem;

/**
 * output class name
 */
public class TenantContractEditUI extends AbstractTenantContractEditUI
{   
	private static final Logger logger = CoreUIObject.getLogger(TenantContractEditUI.class);
	//生成预制证按钮
	KDWorkButton btnGenerateProVoucher = new KDWorkButton();
	//菜单-生成起租预制证
	private KDMenuItem menuGenerateRentPreVoucher = null;
	//菜单-生成租金变更预制证
	private KDMenuItem menuGenerateChangePreVoucher = null;
	//生成起租预制证
	KDWorkButton btnGenerateRentCreat = new KDWorkButton();
	//生成租金变更
	KDWorkButton btnGenerateChangeManange = new KDWorkButton();
	
	/**
	 * UI构造·重载
	 */
	public TenantContractEditUI() throws Exception
	{
		super();
		btnPageSetup.setVisible(false);
		//合同便捷界面保存按钮
		this.actionSave.setVisible(true);
		this.btnSave.setVisible(true);
		//租金模板按钮图标
		 newExport.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
		//租金导入按钮图标
		 newImport.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
		//测算收入分布按钮图标
		kDCalculateIncome.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
		//起租预制证
		btnGenerateRentCreat.setVisible(true);
		btnGenerateRentCreat.setEnabled(true);
		btnGenerateRentCreat.setName("btnGenerateRentCreat");
		btnGenerateRentCreat.setText("生成起租预制证");
		//租金预制证
		btnGenerateChangeManange.setVisible(true);
		btnGenerateChangeManange.setEnabled(true);
		btnGenerateChangeManange.setName("btnGenerateChangeManange");
		btnGenerateChangeManange.setText("生成租金变更预制证");
		//入口菜单
		btnGenerateProVoucher.setName("btnGenerateProVoucher");
		btnGenerateProVoucher.setText("生成预制证");
		btnGenerateProVoucher.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
	}
	 /**
     * 初始化工具菜单栏
     * @author weishengli
     */
    @Override
	public void initUIToolBarLayout() {
		super.initUIToolBarLayout();
		this.toolBar.add(btnGenerateProVoucher);
	}
	
	public boolean  isOffline (){
		TenantContractInfo info = (TenantContractInfo)this.editData;
		if("手工新增".equals(info.getSourceSys())){
			return true;
		}else{
			return false;
		}
	}

	Boolean isChange=false;//用于控制保存时候调用标准保存，还是进行变更处理业务
	Boolean isStart=false;
	Boolean isSpecialChange=false;  //进行变更处理时，记录特别的变更处理情况
	Boolean isRentChange = false; //进行租金变更2019.11.25
	Boolean isPartEdit=true; //标准修改默认只改部分字段
	String from="";
	@Override
	public void onLoad() throws Exception {

		
		//获取外部传入参数
		if(this.getUIContext().containsKey("isChange")){
			isChange=(Boolean)this.getUIContext().get("isChange");			
		}
		else{
			isChange=false;
		}

		if(this.getUIContext().containsKey("isSpecialChange")){
			isSpecialChange=(Boolean)this.getUIContext().get("isSpecialChange");			
		}
		else{
			isSpecialChange=false;
		}
		/*
		 * 租金变更按钮功能
		 */
		if(this.getUIContext().containsKey("isRentChange")){
			isRentChange=(Boolean)this.getUIContext().get("isRentChange");			
		}
		else{
			isRentChange=false;
		}
		
		if(this.getUIContext().containsKey("partEdit")){
			isPartEdit=(Boolean)this.getUIContext().get("partEdit");			
		}
		else{
			isPartEdit=true;
		}
		

        
        if(this.getUIContext().containsKey("UIClassParam")){
        	from=this.getUIContext().get("UIClassParam")==null?"":(String)this.getUIContext().get("UIClassParam");
         }
        
        
        System.out.println("是否变更:"+isChange);
        

		super.onLoad();

        this.prmtbizTypeDisplay.setRequired(true);
        this.prmtproject.setRequired(true);
        
		this.actionAuditResult.setVisible(false);
		this.actionAttachment.setVisible(false);

		this.actionSave.setVisible(false);
		this.actionSave.setEnabled(true); //即使save不可见，enable必须设置true，否则关闭窗口检查变更保存调用不到save了

		filterProject();//过滤项目


		TenantContractInfo info = (TenantContractInfo)this.editData;
		
		//合同名称显示为承租人名称
		if(info.getTenant()!=null){
			String tenantName = info.getTenant().getName();
			if(tenantName.length()>6){
				tenantName = tenantName.substring(0, 6);
				this.setUITitle(tenantName);
			}else{
				this.setUITitle(tenantName);
			}
		}
		if(info.isIsLast()==false){
			this.actionEdit.setVisible(false);
			this.actionBillEdit.setVisible(false);
		}
		
		//判断如果为手工合同，则将收付情况更改为基础资产
		if("手工新增".equals(info.getSourceSys())){
		   panelEntrys.setTitleAt(1, "基础资产");
		 //SLC 2019-09-23 改为true  ,添加删除
			this.actionSave.setVisible(true);
			this.actionRemove.setVisible(true);
			//SLC 2019-10-08 隐藏单据修改、租金变更按钮
			this.actionBillEdit.setVisible(false);
			this.actionRentChange.setVisible(false);
		}
		
		
	/*
		if("手工新增".equals(info.getSourceSys())){
			
			
			panelEntrys.setTitleAt(1, "基础资产");
	
		     if(this.getOprtState().equals("EDIT")){//列表界面点击修改进入
		    	 
		    	 
		     }
		     else{
			if(!this.getUIContext().containsKey("manager")){
				//this.newExport.setVisible(true);
				//this.newImport.setVisible(true);
				setContractDisplay();

				this.actionEdit.setVisible(false);
				this.actionEdit.setEnabled(true);
				if(isSpecialChange||isChange){
					this.newExport.setVisible(true);
					this.newImport.setVisible(true);
				}
			}
			this.kdtCashEntry_detailPanel.getAddNewLineButton().setVisible(false);
			this.kdtCashEntry_detailPanel.getInsertLineButton().setVisible(false);
			this.kdtCashEntry_detailPanel.getRemoveLinesButton().setVisible(false);
			this.kdtOtherEntrys_detailPanel.getAddNewLineButton().setVisible(false);
			this.kdtOtherEntrys_detailPanel.getInsertLineButton().setVisible(false);
			this.kdtOtherEntrys_detailPanel.getRemoveLinesButton().setVisible(false);
			this.kdtRevCalEntry_detailPanel.getAddNewLineButton().setVisible(false);
			this.kdtRevCalEntry_detailPanel.getInsertLineButton().setVisible(false);
			this.kdtRevCalEntry_detailPanel.getRemoveLinesButton().setVisible(false);
		     }
		
		}else{
			
			if(isSpecialChange)
			{
				setContractDisplay();
				this.actionEdit.setVisible(false);
				this.actionEdit.setEnabled(true);	
				
			}
			else{
				setEntryButton();
			}
			
			
		}
    */
		
		//界面控制
		if(oprtState.equals("ADDNEW")){ //只可能通过合同新增界面进入，新增时禁用一切工具栏按钮
			this.editData.setStatus(tenantStatus.preStart);
			status.setSelectedItem(tenantStatus.preStart);
			this.newExport.setVisible(true);
			this.newExport.setEnabled(true);
			this.newImport.setVisible(true);
			this.newImport.setEnabled(true);
			this.actionEdit.setVisible(false);
			this.actionBillEdit.setVisible(false);
			this.contchangeDate.setVisible(false);
			this.actionRentChange.setVisible(false);
			setOnly2EntryEnable();
			setContractDisplay();
			//SLC 2019-09-29
			this.txtsuppliers.setEditable(true);
			//hxh 2019-12-16手工新增合同，起租日不允许编辑
			this.contstartDate.setEnabled(false);
//			this.prmtproject.setEditable(true);
		}
		else if(oprtState.equals("EDIT")){
		  //所以列表界面点变更或者修改都进入这个分支
			
			//已经进入修改，所有修改按钮禁用
			actionEdit.setVisible(false);
			actionBillEdit.setVisible(false);
			this.actionRentChange.setVisible(false);
			//判断来源
			if(!isPartEdit){//通过单据变更进入
				setContractDisplay();
				setOnly2EntryEnable();
				this.newExport.setVisible(true);
				this.newImport.setVisible(true);
			}
			else if(isSpecialChange){//通过手工修改进入
				
				setContractDisplay();
				setOnly2EntryEnable();
				//租金序列分录设置为不可编辑2019.11.29
				kdtRentEntry.getStyleAttributes().setLocked(true);
				this.kdtRentEntry_detailPanel.getAddNewLineButton().setVisible(false);
				this.kdtRentEntry_detailPanel.getInsertLineButton().setVisible(false);
				this.kdtRentEntry_detailPanel.getRemoveLinesButton().setVisible(false);
				
				this.newExport.setVisible(true);
				this.newImport.setVisible(true);
				this.newExport.setEnabled(true);
				this.newImport.setEnabled(true);
				this.contchangeDate.setVisible(true);
				this.pkchangeDate.setRequired(true);
				/*
				 * 手工修改不显示生成预制证按钮
				 * @author weishengli
				 * @date 2019.10.25
				 */
				btnGenerateProVoucher.setVisible(false);
				btnGenerateProVoucher.setEnabled(false);
			}
			else if(isChange){//通过合同变更进入
				
				setContractDisplay();
				setOnly2EntryEnable();
				this.newExport.setVisible(true);
				this.newImport.setVisible(true);
				this.newExport.setEnabled(true);
				this.newImport.setEnabled(true);
				this.contchangeDate.setVisible(true);
				this.pkchangeDate.setRequired(true);
			}
			else if(isRentChange){//通过租金变更按钮进入2019.11.25
				setPartEditable();	
				setOnly2EntryEnable();
				/*
				 *  内容控制·只第一个分录可编辑2019.11.25
				 */
				prmtbizTypeDisplay.setEnabled(false);
				txttenantStr.setEnabled(false);
				txtadjustInterestWay.setEnabled(false);
				txtadjustInterestTime.setEnabled(false);
				txtIRR.setEnabled(false);
				txtXIRR.setEnabled(false);
				txtinterestRate.setEnabled(false);
				interestState.setEnabled(false);
				kdtRevEntry.getStyleAttributes().setLocked(true);
				this.kdtRevEntry_detailPanel.getAddNewLineButton().setVisible(false);
				this.kdtRevEntry_detailPanel.getInsertLineButton().setVisible(false);
				this.kdtRevEntry_detailPanel.getRemoveLinesButton().setVisible(false);
				//设置上下文对象
				this.getUIContext().put("isChange",true);	
				//slc 2019.11.27  设置参数，使其走变更逻辑
				this.editData.put("isRentChange",true);
				isChange =true;
				//---
				this.newExport.setVisible(true);
				this.newImport.setVisible(true);
				this.newExport.setEnabled(true);
				this.newImport.setEnabled(true);
				this.contchangeDate.setVisible(true);
				this.pkchangeDate.setRequired(true);
				/*
				 * 手工修改不显示生成预制证按钮
				 * @author weishengli
				 * @date 2019.10.25
				 */
				btnGenerateProVoucher.setVisible(false);
				btnGenerateProVoucher.setEnabled(false);
			}
			else{  //通过修改进入
				
			  setPartEditable();	
				this.newExport.setVisible(false);
				this.newImport.setVisible(false);
				//SLC 2019-09-29
				if("手工新增".equals(info.getSourceSys())){
				this.txtsuppliers.setEditable(true);
				this.prmtproject.setEnabled(true);
				}
				/*
				 * 手工修改不显示生成预制证按钮
				 * @author weishengli
				 * @date 2019.10.25
				 */
				btnGenerateProVoucher.setVisible(false);
				btnGenerateProVoucher.setEnabled(false);
			}			
			
		}
		else if(oprtState.equals("VIEW")){
		 //双击点击行进入单据
			
			if(from.equals("history")){//合同历史界面
				actionEdit.setVisible(false);
				actionBillEdit.setVisible(false);
				this.actionRentChange.setVisible(false);
			}
			else if(from.equals("manager")){ //合同新增界面
				/*
				 * 合同新增界面显示生成预制证按钮
				 * @author weishengli
				 * @date 2019.09.06
				 */
				btnGenerateProVoucher.setVisible(true);
				btnGenerateProVoucher.setEnabled(true);
				kDCalculateIncome.setVisible(true);
				//----------------------------------------------
				actionEdit.setVisible(false);
				//已起租不能用billEdit
				if(this.editData.getStatus().equals(tenantStatus.start)){
					this.actionBillEdit.setEnabled(true);
				}else{
					this.actionBillEdit.setEnabled(true);
			    }
				//SLC 2019-09-29
			actionEdit.setVisible(true);
			//已起租不能用billEdit
			if(this.editData.getStatus().equals(tenantStatus.start)){
				this.actionBillEdit.setEnabled(false);
			}else{
				this.actionBillEdit.setEnabled(true);
		    }
			this.actionRentChange.setEnabled(true);
			}
			else{ //合同查询界面
				/*
				 * 合同查询界面不显示生成预制证按钮
				 * @author weishengli
				 * @date 2019.09.06
				 */
				btnGenerateProVoucher.setVisible(false);
				btnGenerateProVoucher.setEnabled(false);
				kDCalculateIncome.setVisible(false);
				//----------------------------------------------
				actionBillEdit.setVisible(false);
				actionEdit.setEnabled(true);
				this.actionRentChange.setVisible(false);
				this.btnSave.setVisible(true);
			}
			this.newExport.setVisible(false);
			this.newExport.setEnabled(false);
			this.newImport.setVisible(false);
			this.newImport.setEnabled(false);
		}
		else{
			
		}
		if(editData.getStatus().equals(tenantStatus.start)){
			this.kDCalculateIncome.setEnabled(true);
		}
		kdtRevEntry.getColumn("beginEnd").getStyleAttributes().setHided(true);
		/*
		 * 生成预制证按钮
		 * @author weishengli
		 * @date 2019.09.06
		 */
		//起租预制证菜单
		this.menuGenerateRentPreVoucher = new KDMenuItem();
		this.menuGenerateRentPreVoucher.setAction(this.actionGenerateRentCreat);
		this.menuGenerateRentPreVoucher.setText(this.btnGenerateRentCreat.getText());
		this.menuGenerateRentPreVoucher.setIcon(EASResource.getIcon("imgTbtn_seeorganize"));
		//租金变更预制证菜单
		this.menuGenerateChangePreVoucher = new KDMenuItem();
		this.menuGenerateChangePreVoucher.setAction(this.actionGenerateChangeManage);
		this.menuGenerateChangePreVoucher.setText(this.btnGenerateChangeManange.getText());
		this.menuGenerateChangePreVoucher.setIcon(EASResource.getIcon("imgTbtn_seeorganize"));
		//下拉
		this.btnGenerateProVoucher.addAssistMenuItem(this.menuGenerateRentPreVoucher);
		this.btnGenerateProVoucher.addAssistMenuItem(this.menuGenerateChangePreVoucher);
		//设置可用
		this.menuGenerateRentPreVoucher.setEnabled(true);
		this.btnGenerateRentCreat.setEnabled(true);
		this.menuGenerateChangePreVoucher.setEnabled(true);
		this.btnGenerateChangeManange.setEnabled(true);
		
//		initCtrlComponent();
	}

	
	@Override
	public void actionBillEdit_actionPerformed(ActionEvent e) throws Exception {
		// TODO Auto-generated method stub
		super.actionEdit_actionPerformed(e);
		this.kdtRentEntry.getStyleAttributes().setLocked(false);
		this.kdtRevEntry.getStyleAttributes().setLocked(false);
		
		this.kdtRentEntry_detailPanel.getAddNewLineButton().setEnabled(true);
		this.kdtRentEntry_detailPanel.getInsertLineButton().setEnabled(true);
		this.kdtRentEntry_detailPanel.getRemoveLinesButton().setEnabled(true);
		
		this.kdtRevEntry_detailPanel.getAddNewLineButton().setEnabled(true);
		this.kdtRevEntry_detailPanel.getInsertLineButton().setEnabled(true);
		this.kdtRevEntry_detailPanel.getRemoveLinesButton().setEnabled(true);
		setContractDisplay();
		setOnly2EntryEnable();
		this.newExport.setVisible(true);
		this.newImport.setVisible(true);
		this.actionBillEdit.setVisible(false);

	}
	
	//根据关联业务合同编号带出承租人
	 protected void initCtrlComponent() throws Exception
	  {

		 txtrelateBizNo.addFocusListener(new FocusListener(){

			
			public void focusGained(FocusEvent e) {
				
			}
			
			public void focusLost(FocusEvent e) {
				try {
					TenantContractCollection tc = TenantContractFactory.getRemoteInstance().getTenantContractCollection("select tenant.*,* where number = '"+txtrelateBizNo.getText()+"'");
					if(tc.size()>0){
						TenantContractInfo ti = tc.get(0);
						CustomerInfo at = ti.getTenant();
						prmttenant.setValue(at);
					}else{
						prmttenant.setValue(null);
						MsgBox.showError("关联业务合同编号不存在");
						}
				} catch (Exception e2) {
					e2.printStackTrace();
				}
			}
			 
		 });
	  }
	 
	@Override
	protected boolean isModifySave() {
		return true;  //关闭界面时候调用保存，而不是提交
	}
	
	@Override
	protected void kdtRentEntry_tableClicked(KDTMouseEvent e) throws Exception {
		super.kdtRentEntry_tableClicked(e);
	}

	@Override
	protected void kdtRentEntry_tableSelectChanged(KDTSelectEvent e)
	throws Exception {
		super.kdtRentEntry_tableSelectChanged(e);
	//	int index = kdtRentEntry.getSelectManager().getActiveRowIndex();
	//	if(kdtRentEntry.getCell(index, "revRent").getValue()!=null){
	//		this.kdtRentEntry_detailPanel.getRemoveLinesButton().setVisible(false);
	//	}
	}
	
	@Override
	protected void kdtRevEntry_tableClicked(KDTMouseEvent e) throws Exception {
		super.kdtRevEntry_tableClicked(e);

	}
	
	@Override
	protected void kdtRevEntry_tableSelectChanged(KDTSelectEvent e)
			throws Exception {
		super.kdtRevEntry_tableSelectChanged(e);
	//	int index = kdtRevEntry.getSelectManager().getActiveRowIndex();
	//	if(kdtRevEntry.getCell(index, "cancelAmount").getValue()!=null){
	//		this.kdtRevEntry_detailPanel.getRemoveLinesButton().setVisible(false);
	//	}
	}
	
	@Override
	public void actionRentChange_actionPerformed(ActionEvent e)
			throws Exception {
		if(this.editData==null||this.editData.getId()==null){
		MsgBox.showWarning("请先保存单据");	
		}
		else{
        String id=	this.editData.getId().toString();
        
        UIContext uiContext=new UIContext();
		uiContext.put("contractId", id);
        IUIFactory uiFactory = null;
	    uiFactory = UIFactory.createUIFactory(UIFactoryName.MODEL);
	    IUIWindow uiWindow = uiFactory.create("com.kingdee.eas.custom.businessbills.client.RentChangeUI", uiContext, null,OprtState.ADDNEW);
	    uiWindow.show();

	   ObjectUuidPK pk = new ObjectUuidPK(id);
	    IObjectValue obj = getValue(pk);
	    setDataObject(obj);
	    loadFields();
		}
	}
	
	@Override
	protected void newExport_actionPerformed(ActionEvent e) throws Exception {
		String[] key={"Issue","TaxRate","AppDate","AppRent","AppPrincipal","AppInterest"};
		String[] value={"期次","税率","应收日期","应收租金","应收本金","应收利息"};
		String name="租金";
		excelUtil.Template(key, value, name);
		super.newExport_actionPerformed(e);
	}
	/**
	 * 批量导入
	 */
	@Override
	protected void newImport_actionPerformed(ActionEvent e) throws Exception {
		int rowIndex = -1;
		try {
			String resultMsg = "";
			List<Map<String, Object>> list = excelUtil.setExcelImport(3);
			Map<String, TenantContractEntryCollection> tenant = new HashMap<String, TenantContractEntryCollection>();
			if(list != null){
				for (int i = 0; i < list.size(); i++) {
					String issue ="";
					IRow row = this.kdtRentEntry.addRow();
					rowIndex = row.getRowIndex();
					Map<String, Object> map = list.get(i);
					if(map.get("AppDate") != null){
						if(map.get("AppDate") instanceof Date){
							row.getCell("appDate").setValue(((Date)map.get("AppDate")));
						}else{
							if(excelUtil.isValidDate(map.get("AppDate").toString())){
								SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
								row.getCell("appDate").setValue(format.parse(map.get("AppDate").toString()));
							}else{
								kdtRentEntry.removeRow(row.getRowIndex());
								throw new EASBizException(new NumericExceptionSubItem("","合同编码为："+map.get("FNumber")+"租金序列的应收日期格式有误"));
							}
						}
					}else{
						throw new EASBizException(new NumericExceptionSubItem("","合同编码为："+map.get("FNumber")+"租金序列的应收日期为空"));
					}
					if(map.get("AppRent")!=null){
						BigDecimal	AppRent = stringToBigdec(map, "AppRent");
						row.getCell("appRent").setValue(AppRent);
					}
					if(map.get("AppPrincipal")!=null){
						BigDecimal AppPrincipal = stringToBigdec(map, "AppPrincipal");
						row.getCell("appPrincipal").setValue(AppPrincipal);
					}
					if(map.get("AppInterest")!=null){
						BigDecimal AppInterest = stringToBigdec(map, "AppInterest");
						row.getCell("appInterest").setValue(AppInterest);
					}
					if(map.get("Issue")!=null){
						if(isNumeric(map.get("Issue").toString())){
							Long number =Math.round(new Double(map.get("Issue").toString()));
							issue = number.toString();
						}else{
							issue = map.get("Issue").toString();
						}
						row.getCell("issue").setValue(issue);
					}else{
						kdtRentEntry.removeRow(row.getRowIndex());
						throw new EASBizException(new NumericExceptionSubItem("","期次不能为空"));
					}
					if(map.get("TaxRate")!=null){
						BigDecimal taxRate = BigDecimal.ZERO;
						if(isNumeric(map.get("TaxRate").toString())){
							BigDecimal number = stringToBigdec(map,"TaxRate");
							if(number.compareTo(BigDecimal.ONE) == -1){
								taxRate =number.multiply(new BigDecimal(100));
							}else{
								taxRate = stringToBigdec(map, "TaxRate");
							}
						}else{
							throw new EASBizException(new NumericExceptionSubItem("","请确认税率格式是否正确"));
						}
						row.getCell("taxRateStr").setValue(taxRate);
						row.getCell("noTaxInterest").setValue(   row.getCell("appInterest").getValue() ==null?BigDecimal.ZERO:((BigDecimal) row.getCell("appInterest").getValue()) .multiply(new BigDecimal(100)).divide(taxRate.add(new BigDecimal(100)), 2, RoundingMode.HALF_EVEN)      );
					}
					for (int j = 0; j < kdtRentEntry.getRowCount(); j++) {
						if(kdtRentEntry.getRow(j).getCell("issue").getValue()!=null&& issue!=null){
							if(issue.equals(kdtRentEntry.getRow(j).getCell("issue").getValue())&&j!=row.getRowIndex()){
								
								row.getCell("revRent").setValue( this.kdtRentEntry.getRow(j).getCell("revRent").getValue());
								row.getCell("revDate").setValue( this.kdtRentEntry.getRow(j).getCell("revDate").getValue());	
								row.getCell("revPrincipal").setValue( this.kdtRentEntry.getRow(j).getCell("revPrincipal").getValue());
								row.getCell("revInterest").setValue( this.kdtRentEntry.getRow(j).getCell("revInterest").getValue());
								row.getCell("eleasingId").setValue( this.kdtRentEntry.getRow(j).getCell("eleasingId").getValue());
								row.getCell("revPunish").setValue( this.kdtRentEntry.getRow(j).getCell("revPunish").getValue());
								row.getCell("notRent").setValue( 	((BigDecimal)row.getCell("appRent").getValue()).subtract(
										((BigDecimal)this.kdtRentEntry.getRow(j).getCell("revRent").getValue())==null?BigDecimal.ZERO:(BigDecimal)this.kdtRentEntry.getRow(j).getCell("revRent").getValue()));
								kdtRentEntry.removeRow(j);
								/*if("".equals(resultMsg)){
									resultMsg = resultMsg + "期次"+issue+"存在重复数据请检查";
								}else{
									resultMsg = resultMsg+"/期次"+issue+"存在重复数据请检查";
								}*/
								break;
							}
						}
					}
				}
			}else{
				throw new EASBizException(new NumericExceptionSubItem("","Excel中数据为空"));
			}
			if("".equals(resultMsg)){
				MsgBox.showConfirm2("数据导入成功");
			}else{
				MsgBox.showError(resultMsg);
			}
		} catch (Exception e2) {
			if(rowIndex>=0){
				kdtRentEntry.removeRow(rowIndex);
			}
			throw new EASBizException(new NumericExceptionSubItem("","数据导入异常，异常原因："+e2.getLocalizedMessage()));
		}
		super.newImport_actionPerformed(e);

	}

	private BigDecimal stringToBigdec(Map<String, Object> map,String text) throws EASBizException {
		try {
			String abc = "";
			if(map.get(text) instanceof String){	
				abc = (String) map.get(text);
			}else{
				abc =  map.get(text).toString();
			}
			if(isNumeric(new BigDecimal(map.get(text).toString()).toPlainString())){
				double a = Double.parseDouble(abc);
				System.out.println(a);
				BigDecimal bigDecimal = BigDecimal.ZERO;
				bigDecimal = new BigDecimal(a);
				bigDecimal = bigDecimal.setScale(2,BigDecimal.ROUND_HALF_EVEN);
				return bigDecimal;
			}else{
				throw new EASBizException(new NumericExceptionSubItem("","请确认金额字段的数据格式"));
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new EASBizException(new NumericExceptionSubItem("","金额类型转换失败，失败原因："+e.getLocalizedMessage()));
		}


	}

	public boolean isNumeric(String str) {
		Pattern pattern = Pattern.compile("^(\\-|\\+)?\\d+(\\.\\d+)?$");
		Matcher isNum = pattern.matcher(str);
		if (!isNum.matches()) {
			return false;
		}
		Double qty = new Double(str);
		/*if (qty == 0) {
			return false;
		}*/
		return true;
	}

	private void disableAllEntryButton() {
		this.kdtCashEntry_detailPanel.getAddNewLineButton().setVisible(false);
		this.kdtCashEntry_detailPanel.getInsertLineButton().setVisible(false);
		this.kdtCashEntry_detailPanel.getRemoveLinesButton().setVisible(false);
		this.kdtOtherEntrys_detailPanel.getAddNewLineButton().setVisible(false);
		this.kdtOtherEntrys_detailPanel.getInsertLineButton().setVisible(false);
		this.kdtOtherEntrys_detailPanel.getRemoveLinesButton().setVisible(false);
		this.kdtRentEntry_detailPanel.getAddNewLineButton().setVisible(false);
		this.kdtRentEntry_detailPanel.getInsertLineButton().setVisible(false);
		this.kdtRentEntry_detailPanel.getRemoveLinesButton().setVisible(false);
		this.kdtRevEntry_detailPanel.getAddNewLineButton().setVisible(false);
		this.kdtRevEntry_detailPanel.getInsertLineButton().setVisible(false);
		this.kdtRevEntry_detailPanel.getRemoveLinesButton().setVisible(false);
		this.kdtRevCalEntry_detailPanel.getAddNewLineButton().setVisible(false);
		this.kdtRevCalEntry_detailPanel.getInsertLineButton().setVisible(false);
		this.kdtRevCalEntry_detailPanel.getRemoveLinesButton().setVisible(false);
	}


	//收入分布合计
	@Override
	protected void setTableToSumField() {
		super.setTableToSumField();
		//      setTableToSumField(kdtRentEntry, new String[] {"appRent","appPrincipal","appInterest","noTaxInterest","revRent","notRent","revPunish"});//数组中传入要统计的列
		//      setTableToSumField(kdtRevCalEntry, new String[] {"noTaxInterest","noTaxHandFee","noTaxConsultFee","noTaxAccrualBud","rebateAmount","noTaxHandFeeBud","noTaxConsultFeeBud"});//数组中传入要统计的列
		FootSumUtil.apendFootRow(kdtRentEntry, new String[]{"appRent","appPrincipal","appInterest","noTaxInterest","revRent","notRent","revPunish"});
		FootSumUtil.apendFootRow(kdtRevCalEntry, new String[]{"noTaxInterest","noTaxHandFee","noTaxConsultFee","noTaxAccrualBud","rebateAmount","noTaxHandFeeBud","noTaxConsultFeeBud"});
	}

	/**
	 * 根据选中的收付情况行，弹出相关网银
	 * @throws BOSException
	 * @throws UIException
	 */
	private void setTableByEBank() throws BOSException, UIException {
		int activeRowIndex = kdtRevEntry.getSelectManager().getActiveRowIndex();
		if(activeRowIndex==-1){
			MsgBox.showInfo("请在检验基础资产明细中选择一条分录");
			SysUtil.abort();
		}

		IRow row = kdtRevEntry.getRow(activeRowIndex);
		TenantContractInfo info = this.editData;
		String biznumber = info.getNumber().toString();//业务合同编号
		String ebankNumber = (String) row.getCell("ebankNumber").getValue();//网银编码
		CostTypeInfo costType = (CostTypeInfo) row.getCell("costType").getValue();//款项类型
		RevDirectionEnum payWay = (RevDirectionEnum)row.getCell("payWay").getValue();//收付方向
		if(ebankNumber == null){
			MsgBox.showInfo("该分录没有对应的收付款信息");
			SysUtil.abort();
		}
		if(costType == null){
			MsgBox.showInfo("该分录款项类型为空");
			SysUtil.abort();
		}
		if(payWay == null){
			MsgBox.showInfo("该分录收付方向为空");
			SysUtil.abort();
		}
		Map map = new UIContext(this);
		String[]  strs = ebankNumber.split(",");
		Set<String> set = new HashSet<String>();
		for (int i = 0; i < strs.length; i++) {
			set.add(strs[i]);
		}
		map.put("bizParam", "ABOUTEBANK");
		String type = "";
		List<Object> list = new ArrayList<Object>();
		for (String eBankNumber : set) {
			if(RevDirectionEnum.PAYMENT.equals(payWay)||RevDirectionEnum.PAYMENT_deduction.equals(payWay)){
				PaymentManagementEntryCollection payCollect ;
				payCollect = PaymentManagementEntryFactory.getRemoteInstance().getPaymentManagementEntryCollection("select bankAccountName.*,* where " +
						" eBankNumber ='"+eBankNumber+"' and bizNumber.number ='"+biznumber+"' and costType.id = '"+costType.getId().toString()+"'");
				list.add(payCollect);
				type = "pay";
			}else{
				ReceiptManagementEntryCollection recCollect;
				recCollect = ReceiptManagementEntryFactory.getRemoteInstance().getReceiptManagementEntryCollection("where " +
						" eBankNumber ='"+eBankNumber+"' and bizNumber.number ='"+biznumber+"' and costType.id = '"+costType.getId().toString()+"'");
				list.add(recCollect);
				type = "rec";
			}

			map.put("type", type);
			map.put("list", list);

		}
		IUIWindow uiWindow = UIFactory.createUIFactory(UIFactoryName.MODEL).create(
				"com.kingdee.eas.custom.bills.client.IncomeSummaryUpdateUI", map, null, null);
		if(uiWindow!=null){
			uiWindow.getUIObject().setUITitle("关联网银");
			uiWindow.show();
		}
	}

	@Override
	protected void aboutEBank_mouseClicked(MouseEvent e) throws Exception {
		setTableByEBank();
		super.aboutEBank_mouseClicked(e);
	}

	/**
	 * 自定义核算项目过滤
	 */
	private void filterProject() {
		BOSUuid number = SysContext.getSysContext().getCurrentCtrlUnit().getId();
		String id = number==null?"":number.toString();
		//prmtjoinNumber.setDisplayFormat("$number$");
		EntityViewInfo entity = new EntityViewInfo(); 
		FilterInfo filter = new FilterInfo();
		//设置过滤条件 
		filter.getFilterItems().add(new FilterItemInfo("group.number","001",CompareType.EQUALS));
//		filter.getFilterItems().add(new FilterItemInfo("cu.id",id,CompareType.EQUALS));
//		filter.setMaskString("#0 and #1");
		filter.setMaskString("#0 ");
		entity.setFilter(filter); 
		prmtproject.setEntityViewInfo(entity);
		
		//显示所有客户
		EntityViewInfo ce = new EntityViewInfo(); 
		FilterInfo cf = new FilterInfo();
		prmttenant.getEntityViewInfo();
		//随便写的过滤条件
		cf.getFilterItems().add(new FilterItemInfo("cu","001",CompareType.ISNOT));
		ce.setFilter(cf); 
		prmttenant.setEntityViewInfo(ce);
	}
	/**
	 * output loadFields method
	 */
	public void loadFields()
	{

		super.loadFields();
		setTableToSumField();
		setRentChangeColor();
		//设置收入分布分录过滤
		int count = kdtRevCalEntry.getRowCount();
		for (int i = 0; i < count; i++) {
			IRow row = kdtRevCalEntry.getRow(i);
			//CFNoTaxInterest  CFNoTaxHandFee   CFNoTaxConsultFee CFNoTaxAccrualBud CFNoTaxConsultFeeBud CFNoTaxHandFeeBud
			Object objInt = row.getCell("noTaxInterest").getValue();
			Object objHan = row.getCell("noTaxHandFee").getValue();
			Object objCon = row.getCell("noTaxConsultFee").getValue();
			Object objIntBud = row.getCell("noTaxAccrualBud").getValue();
			Object objConBud = row.getCell("noTaxConsultFeeBud").getValue();
			Object objHanBud = row.getCell("noTaxHandFeeBud").getValue();
			BigDecimal decimalInt = objInt == null?BigDecimal.ZERO:(BigDecimal)objInt;
			BigDecimal decimalHan = objHan == null?BigDecimal.ZERO:(BigDecimal)objHan;
			BigDecimal decimalCon = objCon == null?BigDecimal.ZERO:(BigDecimal)objCon;
			BigDecimal decimalIntBud = objIntBud == null?BigDecimal.ZERO:(BigDecimal)objIntBud;
			BigDecimal decimalConBud = objConBud == null?BigDecimal.ZERO:(BigDecimal)objConBud;
			BigDecimal decimalHanBud = objHanBud == null?BigDecimal.ZERO:(BigDecimal)objHanBud;
			//BigDecimal sum = decimalInt.add(decimalHan).add(decimalCon).add(decimalIntBud).add(decimalConBud).add(decimalHanBud);
			if(decimalInt.compareTo(BigDecimal.ZERO)==0&&decimalHan.compareTo(BigDecimal.ZERO)==0&&decimalCon.compareTo(BigDecimal.ZERO)==0
					&&decimalIntBud.compareTo(BigDecimal.ZERO)==0&&decimalConBud.compareTo(BigDecimal.ZERO)==0&&decimalHanBud.compareTo(BigDecimal.ZERO)==0){	
				row.getStyleAttributes().setHided(true);
			}
		}
		/*
		if(isChange){
			btnEdit.setEnabled(false);
		}
		else{
			//TenantContractInfo info=editData;
			btnEdit.setEnabled(true);


		}*/
	}

	@Override
	protected void kdtRevEntry_editStopped(KDTEditEvent e) throws Exception {
		super.kdtRevEntry_editStopped(e);
		if(kdtRevEntry.getColumn(e.getColIndex())!=null&&kdtRevEntry.getColumn(e.getColIndex()).getKey().equals("costType")){
			IRow row =kdtRevEntry.getRow(e.getRowIndex());
			if(pkstartDate.getValue()==null){
				MsgBox.showError("起租日不能为空");
				this.pkstartDate.requestFocusInWindow();
				row.getCell("costType").setValue(null);
				//				row.getCell("payWay").setValue(null);
				row.getCell("planDate").setValue(null);
				//			row.getCell(e.getColIndex()).setValue(null);
				SysUtil.abort();
			}
			if(e.getValue()!=null){
				//				CostTypeInfo ci=(CostTypeInfo)e.getValue();
				//				row.getCell("payWay").setValue(ci.getPayWay());
				row.getCell("planDate").setValue(pkstartDate.getValue());
			}
		}
	}

	/**
	 * 校验租金序列期次不重复
	 */
	@Override
	protected void kdtRentEntry_editStopped(KDTEditEvent e) throws Exception {
		super.kdtRentEntry_editStopped(e);
		IRow row = kdtRentEntry.getRow(e.getRowIndex());
		if(kdtRentEntry.getColumn(e.getColIndex())!=null&&kdtRentEntry.getColumn(e.getColIndex()).getKey().equals("issue")){
			Object issue = row.getCell("issue").getValue();
			for (int i = 0; i < kdtRentEntry.getRowCount(); i++) {
				if(kdtRentEntry.getRow(i).getCell("issue").getValue()!=null&& issue!=null){
					if(issue.equals(kdtRentEntry.getRow(i).getCell("issue").getValue())&&i!=e.getRowIndex()){
						row.getCell("issue").setValue(null);
						MsgBox.showError("第"+(i+1)+"行租金序列期次已存在");
						SysUtil.abort();
					}
				}
			}
		}
	}

	/**
	 * 设置租金变更 合计行颜色
	 */
	private void setRentChangeColor() {
		int rentEnrtyRowCount = kdtOtherEntrys.getRowCount();
		for (int i = 0; i < rentEnrtyRowCount; i++) {
			IRow rentRow = kdtOtherEntrys.getRow(i);
			Object issueAfterValue = rentRow.getCell("issueAfter").getValue()==null? "0":rentRow.getCell("issueAfter").getValue();
			if(issueAfterValue.equals("合计：")){
				rentRow.getStyleAttributes().setBackground(new Color(255, 255, 220));
			}
		}
	}
	/**
	 * 设备款值改变事件
	 */
	@Override
	protected void txteuipment_dataChanged(DataChangeEvent e) throws Exception {
		if(isOffline()){
			Object object =  this.pkstartDate.getValue();
			if(object==null&&e.getNewValue()!=null){
				txteuipment.setValue(null);
				throw new EASBizException(new NumericExceptionSubItem("","起租日未填写"));
			}
			addRevRow(e,"KXLX_4");}
		super.txteuipment_dataChanged(e);
	}

	/**
	 * 保证金值改变事件
	 */
	@Override
	protected void txtdeposit_dataChanged(DataChangeEvent e) throws Exception {
		if(isOffline()){
			Object object =  this.pkstartDate.getValue();
			if(object==null&&e.getNewValue()!=null){
				txtdeposit.setValue(null);
				throw new EASBizException(new NumericExceptionSubItem("","起租日未填写"));
			}
			addRevRow(e,"KXLX_2");
		}
		super.txtdeposit_dataChanged(e);
	}

	/**
	 * 首付款值改变事件
	 */
	@Override
	protected void txtinitialPayment_dataChanged(DataChangeEvent e)
	throws Exception {
		if(isOffline()){
			Object object =  this.pkstartDate.getValue();
			if(object==null&&e.getNewValue()!=null){
				txtinitialPayment.setValue(null);
				throw new EASBizException(new NumericExceptionSubItem("","起租日未填写"));
			}
			addRevRow(e,"KXLX_11");
		}
		super.txtinitialPayment_dataChanged(e);
	}

	/**
	 * 留购价值改变事件
	 */
	@Override
	protected void txthirePurchase_dataChanged(DataChangeEvent e)
	throws Exception {
		if(isOffline()){
			Object object =  this.pkstartDate.getValue();
			if(object==null&&e.getNewValue()!=null){
				txthirePurchase.setValue(null);
				throw new EASBizException(new NumericExceptionSubItem("","起租日未填写"));
			}
			addRevRow(e,"KXLX_10");
		}
		super.txthirePurchase_dataChanged(e);
	}

	/**
	 * 净融资额值改变事件
	 */
	@Override
	protected void txtnetfinancing_dataChanged(DataChangeEvent e)
	throws Exception {
		//addRevRow(e,"feetype4");
		super.txtnetfinancing_dataChanged(e);
	}

	/**
	 * 手续费值改变事件
	 */
	@Override
	protected void txtcharge_dataChanged(DataChangeEvent e) throws Exception {
		if(isOffline()){
			Object object =  this.pkstartDate.getValue();
			if(object==null&&e.getNewValue()!=null){
				txtcharge.setValue(null);
				throw new EASBizException(new NumericExceptionSubItem("","起租日未填写"));
			}
			addRevRow(e,"KXLX_3");
		}
		super.txtcharge_dataChanged(e);
	}

	/**
	 * 咨询费值改变事件
	 */
	@Override
	protected void txtconsult_dataChanged(DataChangeEvent e) throws Exception {
		if(isOffline()){
			Object object =  this.pkstartDate.getValue();
			if(object==null&&e.getNewValue()!=null){
				txtconsult.setValue(null);
				throw new EASBizException(new NumericExceptionSubItem("","起租日未填写"));
			}
			addRevRow(e,"KXLX_9");
		}
		super.txtconsult_dataChanged(e);
	}

	/**
	 * 返利收入值改变事件
	 */
	@Override
	protected void txtrebate_dataChanged(DataChangeEvent e) throws Exception {
		if(isOffline()){
			Object object =  this.pkstartDate.getValue();
			if(object==null&&e.getNewValue()!=null){
				txtrebate.setValue(null);
				throw new EASBizException(new NumericExceptionSubItem("","起租日未填写"));
			}
			addRevRow(e,"KXLX_8");
		}
		super.txtrebate_dataChanged(e);
	}

	/**
	 * 其他收入值改变事件
	 */
	@Override
	protected void txtotherAmount_dataChanged(DataChangeEvent e)
	throws Exception {
		if(isOffline()){
			Object object =  this.pkstartDate.getValue();
			if(object==null&&e.getNewValue()!=null){
				txtotherAmount.setValue(null);
				throw new EASBizException(new NumericExceptionSubItem("","起租日未填写"));
			}
			addRevRow(e,"KXLX_12");
		}
		super.txtotherAmount_dataChanged(e);
	}

	/**
	 * 保险费收入值改变事件
	 */
	@Override
	protected void txtpremiumIn_dataChanged(DataChangeEvent e) throws Exception {
		Object object =  this.pkstartDate.getValue();
		if(isOffline()){
			if(object==null&&e.getNewValue()!=null){
				txtpremiumIn.setValue(null);
				throw new EASBizException(new NumericExceptionSubItem("","起租日未填写"));
			}
			addRevRow(e,"KXLX_6");
		}
		super.txtpremiumIn_dataChanged(e);
	}

	/**
	 * 保险费支出值改变事件
	 */
	@Override
	protected void txtpremiumOut_dataChanged(DataChangeEvent e)
	throws Exception {
		if(isOffline()){
			Object object =  this.pkstartDate.getValue();
			if(object==null&&e.getNewValue()!=null){
				txtpremiumOut.setValue(null);
				throw new EASBizException(new NumericExceptionSubItem("","起租日未填写"));
			}
			addRevRow(e,"KXLX_7");
		}
		super.txtpremiumOut_dataChanged(e);
	}

	/**
	 * 其他支出值改变事件
	 */
	@Override
	protected void txtotherOut_dataChanged(DataChangeEvent e) throws Exception {
		if(isOffline()){
			Object object =  this.pkstartDate.getValue();
			if(object==null&&e.getNewValue()!=null){
				txtotherOut.setValue(null);
				throw new EASBizException(new NumericExceptionSubItem("","起租日未填写"));
			}
			addRevRow(e,"KXLX_5");
		}
		super.txtotherOut_dataChanged(e);
	}

	/**
	 * 收付情况分录根据表头添加信息自动带出部分内容
	 * @param e
	 */
	private void addRevRow(DataChangeEvent e,String costTypeNumber) {
		Object object = e.getNewValue();
		Object oldObj = e.getOldValue();
		BigDecimal decimal = object == null?BigDecimal.ZERO:new BigDecimal(object.toString());
		BigDecimal decimalOld = oldObj == null?BigDecimal.ZERO:new BigDecimal(oldObj.toString());
		IRow row = null;
		try{
			if(decimal.compareTo(BigDecimal.ZERO)==1&&decimal.compareTo(decimalOld)!=0){
				int count = kdtRevEntry.getRowCount();
				for (int i = 0; i < count; i++) {
					IRow revRow = null;
					revRow = kdtRevEntry.getRow(i);
					CostTypeInfo costTypeInfo = (CostTypeInfo) revRow.getCell("costType").getValue();
					String id = costTypeInfo == null? "":costTypeInfo.getId().toString();
					if(!"".equals(id.trim())){
						CostTypeCollection collection = CostTypeFactory.getRemoteInstance().getCostTypeCollection("where id = '"+id+"'");
						if(collection.size()>0){
							if(collection.get(0).getNumber().equals(costTypeNumber)){
								kdtRevEntry.removeRow(i);
							}
						}
					}
				}
				row =  kdtRevEntry.addRow();
				row.getCell("taxAmount").setValue(decimal);
				row.getCell("planDate").setValue(pkstartDate.getValue());
				CostTypeCollection collection = CostTypeFactory.getRemoteInstance().getCostTypeCollection("where number = '"+costTypeNumber+"'");
				if(collection.size()>0){
					row.getCell("costType").setValue(collection.get(0));
					row.getCell("payWay").setValue(collection.get(0).getPayWay());
				}
			}else if(decimal.compareTo(BigDecimal.ZERO)!=1){
				List<Integer> list = new ArrayList<Integer>();
				int count = kdtRevEntry.getRowCount();
				for (int i = 0; i < count; i++) {
					IRow revRow = null;
					revRow = kdtRevEntry.getRow(i);
					CostTypeInfo costTypeInfo = (CostTypeInfo) revRow.getCell("costType").getValue();
					String id = costTypeInfo == null? "":costTypeInfo.getId().toString();
					if(!"".equals(id.trim())){
						CostTypeCollection collection = CostTypeFactory.getRemoteInstance().getCostTypeCollection("where id = '"+id+"'");
						if(collection.size()>0){
							if(collection.get(0).getNumber().equals(costTypeNumber)&&decimal.compareTo(BigDecimal.ZERO)==0){
								list.add(i);
							}
						}
					}
				}
				for (int i = 0; i < list.size(); i++) {
					kdtRevEntry.removeRow(list.get(i));
				}
			}
		}catch (Exception exception) {
			exception.getMessage();
			if(row!=null){
				kdtRevEntry.removeRow(row.getRowIndex());
			}
		}
	}

	@Override
	protected void exportData_actionPerformed(ActionEvent e) throws Exception {
		ArrayList para = getExportParam();
		if(para == null || para.size() <= 0)
			throw new FrameWorkException(FrameWorkException.EXPORTDATAPARANULL);
		Object tmp = para.get(0);
		if(tmp instanceof DatataskParameter)
		{
			DatataskParameter dp = (DatataskParameter)tmp;
			dp.putContextParam("mainQueryPK", new MetaDataPK("com.kingdee.eas.custom.businessbills.app.TenantContractQuery"));
			//              dp.putContextParam("mainQuery", mainQuery);
		}
		DatataskCaller dc = new DatataskCaller();
		dc.setParentComponent(this);
		dc.invoke(para, 1);
	}

	protected ArrayList getExportParam(){
		DatataskParameter param = new DatataskParameter();
		param.solutionName = "eas.cus.test";
		param.alias = InvClientUtils.getResource("租赁合同");
		param.varList = new ArrayList();
		param.datataskMode = 1;
		ArrayList paramList = new ArrayList();
		paramList.add(param);
		return paramList;
	}

	/**
	 * output storeFields method
	 */
	public void storeFields()
	{
		super.storeFields();
	}

	/**
	 * 合同界面显示
	 */
	private void setContractDisplay() {
		//基本信息
		this.actionAttachment.setVisible(false);
		
		prmtcompany.setEnabled(true);
		prmtdept.setEnabled(true);
		status.setEnabled(false);
		if(!isChange){
			txtNumber.setEnabled(true);
			txtNumber.setEditable(true);
		}
		prmttenant.setEnabled(true);
		pkstartDate.setEnabled(true);
		//		pkstartDate.setEditable(true);
		pkendDate.setEnabled(true);
		txtadjustInterestWay.setEnabled(true);
		txtadjustInterestTime.setEnabled(true);
		txteuipment.setEditable(true);
		txtdeposit.setEditable(true);
		txtinitialPayment.setEditable(true);
		txthirePurchase.setEditable(true);
		txtnetfinancing.setEditable(true);
		txtcharge.setEditable(true);
		txtconsult.setEditable(true);
		txtrebate.setEditable(true);
		txtotherAmount.setEditable(true);
		txtpremiumIn.setEditable(true);
		txtpremiumOut.setEditable(true);
		interestState.setEditable(true);
		txtotherOut.setEditable(true);
		txtrelateBizNo.setEditable(true);
		txtpackage.setEnabled(false);
		pkpackageDate.setEnabled(false);
		pkpublishDate.setEnabled(false);
		pkexportDate.setEnabled(false);
		pkimportDate.setEnabled(false);
		txtprovince.setEditable(true);
		
		//辅助信息
		txtprojectName.setEditable(true);
		txtprojectNumber.setEditable(true);
		prmtdepartment.setEditable(true);
		prmtsubDepartment.setEditable(true);
		txtprojectNum.setEditable(true);
		txtpayType.setEditable(true);
		txtalsoRentInt.setEditable(true);
		txtInvestment.setEditable(true);
		//分录--租金序列
		kdtRentEntry.getColumn("taxRateStr").getStyleAttributes().setLocked(false);
		kdtRentEntry.getColumn("issue").getStyleAttributes().setLocked(false);
		kdtRentEntry.getColumn("appDate").getStyleAttributes().setLocked(false);
		kdtRentEntry.getColumn("appRent").getStyleAttributes().setLocked(false);
		kdtRentEntry.getColumn("appPrincipal").getStyleAttributes().setLocked(false);
		kdtRentEntry.getColumn("appInterest").getStyleAttributes().setLocked(false);
		//分录--收付情况
		kdtRevEntry.getColumn("costType").getStyleAttributes().setLocked(false);
		kdtRevEntry.getColumn("payWay").getStyleAttributes().setLocked(false);
		kdtRevEntry.getColumn("revObject").getStyleAttributes().setLocked(false);
		kdtRevEntry.getColumn("planDate").getStyleAttributes().setLocked(false);
		kdtRevEntry.getColumn("taxAmount").getStyleAttributes().setLocked(false);
		//开票
		invType.setEditable(true);
		chkisElectronicInvoice.setEditable(true);
		taxerTyper.setEditable(true);
		txttaxCoding.setEditable(true);
		txttelephone.setEditable(true);
		txtcardBank.setEditable(true);
		txtopenBank.setEditable(true);
		txtaddress.setEditable(true);
		
	}
	
	private void setPartEditable(){ //界面只可以编辑8个字段
		
		setContractDisplay();//初始化所有控件
		
		disableAllEntryButton();//禁用所有分录按钮

		this.actionAttachment.setVisible(false);
		this.actionEdit.setVisible(false);
		
		prmtcompany.setEnabled(false);
		prmtdept.setEnabled(false);
		status.setEnabled(false);
		prmttenBizType.setEnabled(false);
		prmttenant.setEnabled(false);
		pkstartDate.setEnabled(false);
		pkendDate.setEnabled(false);
		interestState.setEnabled(false);
		txtpackage.setEnabled(false);
		pkpackageDate.setEnabled(false);
		pkpublishDate.setEnabled(false);
		pkexportDate.setEnabled(false);
		pkimportDate.setEnabled(false);

		txtNumber.setEnabled(false);
		prmtdepartment.setEnabled(false);
		prmtsubDepartment.setEnabled(false);


		txtdepartStr.setEnabled(false);
		txtbizDepartStr.setEnabled(false);
		txtsubBizDepartStr.setEnabled(false);
		
		txtrelateBizNo.setEnabled(false);
		
		txteuipment.setEnabled(false);
		txtdeposit.setEnabled(false);
        txtinitialPayment.setEnabled(false);
        txthirePurchase.setEnabled(false);
        txtnetfinancing.setEnabled(false);
        txtcharge.setEnabled(false);
        txtconsult.setEnabled(false);
        txtotherAmount.setEnabled(false);
        txtotherOut.setEnabled(false);
        txtpremiumIn.setEnabled(false);
        txtpremiumOut.setEnabled(false);
        txtrebate.setEnabled(false);
        txtprovince.setEnabled(false);
		invType.setEnabled(false);
		taxerTyper.setEnabled(false);
		
		txtprojectName.setEnabled(false);
		txtprojectNumber.setEnabled(false);
		prmtproject.setEnabled(false);
	   txtpayType.setEnabled(false);
	   txtalsoRentInt.setEnabled(false);
	   
	   txttelephone.setEnabled(false);
	   txtaddress.setEnabled(false);
	   txttaxCoding.setEnabled(false);
	   txtcardBank.setEnabled(false);
	   txtopenBank.setEnabled(false);
		
		kdtRentEntry.getStyleAttributes().setLocked(true);
		kdtRevEntry.getStyleAttributes().setLocked(true);
		kdtCashEntry.getStyleAttributes().setLocked(true);
		kdtOtherEntrys.getStyleAttributes().setLocked(true);
		kdtRevCalEntry.getStyleAttributes().setLocked(true);
		
	}
	
	private void setOnly2EntryEnable(){
		kdtRentEntry.getStyleAttributes().setLocked(false);
		kdtRevEntry.getStyleAttributes().setLocked(false);
		kdtCashEntry.getStyleAttributes().setLocked(true);
		kdtOtherEntrys.getStyleAttributes().setLocked(true);
		kdtRevCalEntry.getStyleAttributes().setLocked(true);
		
		
		this.kdtRentEntry_detailPanel.getAddNewLineButton().setVisible(true);
		this.kdtRentEntry_detailPanel.getInsertLineButton().setVisible(true);
		this.kdtRentEntry_detailPanel.getRemoveLinesButton().setVisible(true);
		
		this.kdtRevEntry_detailPanel.getAddNewLineButton().setVisible(true);
		this.kdtRevEntry_detailPanel.getInsertLineButton().setVisible(true);
		this.kdtRevEntry_detailPanel.getRemoveLinesButton().setVisible(true);
		
		this.kdtCashEntry_detailPanel.getAddNewLineButton().setVisible(false);
		this.kdtCashEntry_detailPanel.getInsertLineButton().setVisible(false);
		this.kdtCashEntry_detailPanel.getRemoveLinesButton().setVisible(false);
		this.kdtOtherEntrys_detailPanel.getAddNewLineButton().setVisible(false);
		this.kdtOtherEntrys_detailPanel.getInsertLineButton().setVisible(false);
		this.kdtOtherEntrys_detailPanel.getRemoveLinesButton().setVisible(false);
		this.kdtRevCalEntry_detailPanel.getAddNewLineButton().setVisible(false);
		this.kdtRevCalEntry_detailPanel.getInsertLineButton().setVisible(false);
		this.kdtRevCalEntry_detailPanel.getRemoveLinesButton().setVisible(false);
		
	}
	

	@Override
	protected void verifyInput(ActionEvent e) throws Exception {
		isExistsName();
		
		if(this.getUIContext().containsKey("isChange")){
			isChange=(Boolean)this.getUIContext().get("isChange");			
		}
		else{
			isChange=false;
		}

		if(this.getUIContext().containsKey("isSpecialChange")){
			isSpecialChange=(Boolean)this.getUIContext().get("isSpecialChange");			
		}
		else{
			isSpecialChange=false;
		}
		if(isSpecialChange||isChange){
			if(this.editData.getChangeDate()==null){	
				MsgBox.showError("变更日期不能为空");
				this.contchangeDate.requestFocusInWindow();
				SysUtil.abort();
			}
		}
		if(editData.getCompany()==null){
			MsgBox.showError("公司简称不能为空");
			this.prmtcompany.requestFocusInWindow();
			SysUtil.abort();
		}
		if(editData.getBizTypeDisplay()==null){
			MsgBox.showError("业务类型不能为空");
			this.prmtbizTypeDisplay.requestFocusInWindow();
			SysUtil.abort();
		}
		if(editData.getNumber()==null){
			MsgBox.showError("业务合同编码不能为空");
			this.prmttenBizType.requestFocusInWindow();
			SysUtil.abort();
		}
		if(editData.getTenantStr()==null){
			MsgBox.showError("承租人不能为空");
			this.txttenantStr.requestFocusInWindow();
			SysUtil.abort();
		}
		if(editData.getStartDate()==null){
			MsgBox.showError("起租日不能为空");
			this.pkstartDate.requestFocusInWindow();
			SysUtil.abort();
		}
		if(editData.getProject()==null){
			MsgBox.showError("项目不能为空");
			this.prmtproject.requestFocusInWindow();
			SysUtil.abort();
		}
		for (Iterator iterator = editData.getEntrys().iterator(); iterator.hasNext();) {
			TenantContractEntryInfo entry = (TenantContractEntryInfo) iterator.next();
			if(entry.getIssue()==null){
				MsgBox.showWarning(this, "期次不能为空！");
				SysUtil.abort();
			}
			if(entry.getAppDate()==null){
				MsgBox.showWarning(this, "应收日期不能为空！");
				SysUtil.abort();
			}
			if(entry.getAppRent()==null){
				MsgBox.showWarning(this, "应收租金不能为空！");
				SysUtil.abort();
			}
			if(entry.getAppPrincipal()==null){
				MsgBox.showWarning(this, "应收本金不能为空！");
				SysUtil.abort();
			}
			if(entry.getAppInterest()==null){
				MsgBox.showWarning(this, "应收利息不能为空！");
				SysUtil.abort();
			}
		}	
		for (Iterator iterator = editData.getAssEntrys().iterator(); iterator.hasNext();) {
			TenantContractAssEntryInfo entry = (TenantContractAssEntryInfo) iterator.next();
			if(entry.getCostType()==null){
				MsgBox.showWarning(this, "款项类型不能为空！");
				SysUtil.abort();
			}
			if(entry.getPayWay()==null){
				MsgBox.showWarning(this, "收付方向不能为空！");
				SysUtil.abort();
			}
			//		    if(entry.getBeginEnd() ==null){
			//		        MsgBox.showWarning(this, "期初期末不能为空！");
			//		        SysUtil.abort();
			//		    }
			if(entry.getPlanDate()==null){
				MsgBox.showWarning(this, "计划日期不能为空！");
				SysUtil.abort();
			}
			if(entry.getTaxAmount()==null){
				MsgBox.showWarning(this, "金额不能为空！");
				SysUtil.abort();
			}
		}
		super.verifyInput(e);
	}

	/**
	 * 
	 * 已存在该编码的话，警告并中断程序
	 * @throws Exception
	 */
	private void isExistsName() throws Exception {
		FilterInfo filter = new FilterInfo();
		filter.getFilterItems().add(new FilterItemInfo("number", editData.getNumber()));
		filter.getFilterItems().add(new FilterItemInfo("isLast",1,CompareType.EQUALS));
		if(editData.getId() != null){
			filter.getFilterItems().add(new FilterItemInfo("id", editData.getId(), CompareType.NOTEQUALS));
		}
		boolean exists = TenantContractFactory.getRemoteInstance().exists(filter);
		if(exists){
			MsgBox.showWarning(this, "合同编号重复，请重新录入！");
			SysUtil.abort();
		}

	}
	
	/**
	 * 测算收入分布按钮
	 */
	@Override
	protected void kDCalculateIncome_actionPerformed(ActionEvent e)
			throws Exception {
		final TenantContractInfo tenantContractInfo = (TenantContractInfo) this.editData;
		LongTimeDialog  dialog = new LongTimeDialog(new Frame());
		dialog.setTitle("测算收入分布");
		((JLabel)dialog.getContentPane().getComponent(1)).setText("正在测算收入分布......");
		dialog.setLongTimeTask(new ILongTimeTask() {
			public Object exec() throws Exception {
				StringBuffer errorMsg = new StringBuffer();
				try {
					tenantContractInfo.put("culateIncome", true);
					TenantContractFactory.getRemoteInstance().submit(tenantContractInfo);
				} catch (Exception e2) {
					final Writer result = new StringWriter();
					final PrintWriter print = new PrintWriter(result);
					e2.printStackTrace(print);
					return errorMsg.append(result.toString());
				}
				return errorMsg;
			}
			public void afterExec(Object obj) throws Exception {
				//反馈信息
				StringBuffer isSuccess = (StringBuffer) obj;
				if (isSuccess.length() > 0) {
					MsgBox.showDetailAndOK(null, "测算收入分布失败，请查看详细信息！", isSuccess.toString(), 5);
				}else{
					MsgBox.showInfo("收入分布测算成功！");
				}
			}
		});
		dialog.show();
     this.setDataObject(getValue(new ObjectUuidPK(this.editData.getId())));
     this.setOprtState(OprtState.VIEW);
     this.loadFields();
		super.kDCalculateIncome_actionPerformed(e);
	}
	
	/**
	 * 生成起租预制证
	 * @author weishengli
	 * @date 2019.09.06
	 */
	public void actionGenerateRentCreat_actionPerformed(ActionEvent e)throws Exception {
		LongTimeDialog  dialog = new LongTimeDialog(new Frame());
		dialog.setTitle("生成起租预制证");
		((JLabel)dialog.getContentPane().getComponent(1)).setText("正在生成起租预制证......");
		dialog.setLongTimeTask(new ILongTimeTask() {
			public Object exec() throws Exception {
				return new GenerateVoucherTempUtil().generateVoucherTemp(editData.getId().toString(),"XMQZ_XXQZ",null);
			}
			public void afterExec(Object obj) throws Exception {
				//反馈信息
				String isSuccess = (String) obj;
				if (isSuccess.length() > 0) {
					MsgBox.showDetailAndOK(null, "部分单据生成预制证失败，请查看详细信息！", isSuccess, 5);
				}else{
					MsgBox.showInfo("生成起租预制证成功！");
					//更新合同状态·变为起租状态
					editData.setStatus(tenantStatus.start);
					//前置·更新条件·状态
		    		SelectorItemCollection sc = new SelectorItemCollection();
		    		sc.add(new SelectorItemInfo("status"));
					TenantContractFactory.getRemoteInstance().updatePartial(editData, sc);
					//刷新界面
					refreshCurPage();
				}
			}
		});
		dialog.show();
		//HXH 手工合同起租的同时测算收入分布
		TenantContractInfo tenantContractInfo = (TenantContractInfo) this.editData;
		tenantContractInfo.put("handWork", true);
		TenantContractFactory.getRemoteInstance().submit(tenantContractInfo);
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
	 * 生成租金变更预制证
	 * @author weishengli
	 * @date 2019.09.06
	 */
	public void actionGenerateChangeManage_actionPerformed(ActionEvent e) throws Exception {
		final ChangeManageCollection changeManageCollection = ChangeManageFactory.getRemoteInstance().getChangeManageCollection("where contract = '"+this.editData.getId()+"' and description = '租金变更'");
		if (changeManageCollection.size() > 0) {
			//弹窗
			LongTimeDialog  dialog = new LongTimeDialog(new Frame());
			dialog.setTitle("生成租金变更预制证");
			((JLabel)dialog.getContentPane().getComponent(1)).setText("正在生成租金变更预制证......");
			dialog.setLongTimeTask(new ILongTimeTask() {
				public Object exec() throws Exception {
					StringBuffer errorMsg = new StringBuffer("");
					for (int i = 0; i < changeManageCollection.size(); i++) {
						String generateVoucherTemp = new GenerateVoucherTempUtil().generateVoucherTemp(changeManageCollection.get(i).getId().toString(),"Eleasing_BizChage_ChangeManage",null);
						errorMsg.append(generateVoucherTemp);
					}
					return errorMsg.toString();
				}
				public void afterExec(Object obj) throws Exception {
					//反馈信息
					String isSuccess = (String) obj;
					if (isSuccess.length() > 0) {
						MsgBox.showDetailAndOK(null, "部分单据生成预制证失败，请查看详细信息！", isSuccess, 5);
					}else{
						MsgBox.showInfo("生成租金变更预制证成功！");
					}
				}
			});
			dialog.show();
		}else{
			MsgBox.showWarning("找不到对应的合同变更单！");
		}
	}

	@Override
	public void actionEdit_actionPerformed(ActionEvent arg0) throws Exception {
		super.actionEdit_actionPerformed(arg0);
		TenantContractInfo info = (TenantContractInfo)this.editData;
		//判断如果为手工合同
		if("手工新增".equals(info.getSourceSys())){
		this.txtsuppliers.setEditable(true);
		//hxh 2019-12-16手工新增合同起租日不允许修改
		this.contstartDate.setEnabled(false);
		}
	}
	
	//手工新增合同   通过关联项目带出起租日
	@Override
	protected void prmtproject_dataChanged(DataChangeEvent e) throws Exception {
		// TODO Auto-generated method stub
		TenantContractInfo info = (TenantContractInfo)this.editData;
		if("手工新增".equals(info.getSourceSys())){
			GeneralAsstActTypeInfo  actTypeInfo = (GeneralAsstActTypeInfo) e.getNewValue();
			if(actTypeInfo!=null){
				TenantContractCollection relateTenCollection = TenantContractFactory.getRemoteInstance().getTenantContractCollection("where number = '"+actTypeInfo.getNumber()+"' and isLast = 1");
				if(relateTenCollection==null||relateTenCollection.size()==0){
					//System.out.println("合同编号："+info.getNumber()+"未找到对应的关联主合同");
					throw new EASBizException(new NumericExceptionSubItem("","未找到关联主合同数据"));
				}else{
					pkstartDate.setValue(relateTenCollection.get(0).getStartDate());
				}
			}else{
				pkstartDate.setValue(null);
			}
		}
		super.prmtproject_dataChanged(e);
	}
	
	@Override
	public void actionSave_actionPerformed(ActionEvent e) throws Exception
	{

		//this.editData.put("isChange", isChange);
		//this.editData.put("isSpecialChange", isSpecialChange);
		//if(this.editData.getId()==null) //新增视为起租 //并不
		//{
			//this.editData.put("isStart", true);
		//}
//		this.editData.getAssEntrys().sort("planDate");
		if(!isRentChange&&!isChange&&!isSpecialChange){
		super.actionSave_actionPerformed(e);
		}
		else if(isRentChange){
			storeFields();
			TenantContractFactory.getRemoteInstance().change(this.editData,ContractChangeTypeEnum.rentChange, null);
			loadData();
		}
		else if(isSpecialChange){
			storeFields();
			TenantContractFactory.getRemoteInstance().change(this.editData,ContractChangeTypeEnum.spChange, null);
			loadData();
		}
		else if(isChange){
			storeFields();
			TenantContractFactory.getRemoteInstance().change(this.editData,ContractChangeTypeEnum.change, null);
			loadData();
		}
	}
	
	/**
	 * output getBizInterface method
	 */
	protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
	{
		return com.kingdee.eas.custom.businessbills.TenantContractFactory.getRemoteInstance();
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
		com.kingdee.eas.custom.businessbills.TenantContractInfo objectValue = new com.kingdee.eas.custom.businessbills.TenantContractInfo();
		objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));
		objectValue.setIsLast(true);
		objectValue.setVersion(BigDecimal.ONE);
		objectValue.setStatus(tenantStatus.preStart);
		objectValue.setSourceSys("手工新增");
		//		objectValue.setInterestState(com.kingdee.eas.custom.businessbills.interestState.start);
		return objectValue;
	}

}