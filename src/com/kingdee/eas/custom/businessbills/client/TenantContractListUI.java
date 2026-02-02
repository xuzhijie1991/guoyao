/**
 * output package name
 */
package com.kingdee.eas.custom.businessbills.client;

import java.awt.event.ActionEvent;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.ctrl.kdf.table.event.KDTDataRequestEvent;
import com.kingdee.bos.dao.query.IQueryExecutor;
import com.kingdee.bos.metadata.IMetaDataPK;
import com.kingdee.bos.metadata.MetaDataPK;
import com.kingdee.bos.metadata.data.SortType;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SorterItemCollection;
import com.kingdee.bos.metadata.entity.SorterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ui.face.IUIFactory;
import com.kingdee.bos.ui.face.IUIWindow;
import com.kingdee.bos.ui.face.UIFactory;
import com.kingdee.eas.base.commonquery.client.CommonQueryDialog;
import com.kingdee.eas.base.commonquery.client.CustomerQueryPanel;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.OprtState;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.common.client.UIContext;
import com.kingdee.eas.common.client.UIFactoryName;
import com.kingdee.eas.custom.businessbills.ChangeManageFactory;
import com.kingdee.eas.custom.businessbills.ContractChangeTypeEnum;
import com.kingdee.eas.custom.businessbills.FactoringUtil;
import com.kingdee.eas.custom.businessbills.RefFeeTypeUtil;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.tenantStatus;
import com.kingdee.eas.custom.util.excelUtil;
import com.kingdee.eas.framework.FrameWorkException;
import com.kingdee.eas.scm.common.client.SCMPromptBoxFactory;
import com.kingdee.eas.scm.im.inv.client.InvClientUtils;
import com.kingdee.eas.tools.datatask.DatataskParameter;
import com.kingdee.eas.tools.datatask.client.DatataskCaller;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.util.NumericExceptionSubItem;

/**
 * output class name
 */
public class TenantContractListUI extends AbstractTenantContractListUI
{
    private static final Logger logger = CoreUIObject.getLogger(TenantContractListUI.class);
    CustomerQueryPanel filterUI;
    //KDWorkButton btnGenerateProVoucher = new KDWorkButton();
    
    /**
     * output class constructor
     */
    public TenantContractListUI() throws Exception
    {
        super();
        //2019.11.25合同界面修改
        btnRentChange.setToolTipText("租金变更，仅可修改租金序列分录，生成相应变更记录！");
        btnRentChange.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
        btnSpecialChange.setToolTipText("手工修改，仅可修改资金计划分录，不生成相应变更记录！");
        btnSpecialChange.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
        btnBizChange.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
        tblMain.getColumn("number").setWidth(130);
        //20191114界面内容修改
         tblMain.getColumn("company.name").getStyleAttributes().setLocked(true);
         tblMain.getColumn("status").getStyleAttributes().setLocked(true);
         tblMain.getColumn("number").getStyleAttributes().setLocked(true);
         tblMain.getColumn("version").getStyleAttributes().setLocked(true);
         tblMain.getColumn("tenant.name").getStyleAttributes().setLocked(true);
         tblMain.getColumn("tenBizType.name").getStyleAttributes().setLocked(true);
         tblMain.getColumn("bizTypeDisplay.name").getStyleAttributes().setLocked(true);
      /*  btnGenerateProVoucher.setVisible(true);
		btnGenerateProVoucher.setEnabled(true);
		btnGenerateProVoucher.setName("btnGenerateProVoucher");
		btnGenerateProVoucher.setText("生成预制证");
		btnGenerateProVoucher.addActionListener(new ActionListener(){
			//@Override
			public void actionPerformed(ActionEvent e) {
				LongTimeDialog  dialog = new LongTimeDialog(new Frame());
				dialog.setTitle("生成预制证");
				((JLabel)dialog.getContentPane().getComponent(1)).setText("正在生成预制证......");
				dialog.setLongTimeTask(new ILongTimeTask() {
					public Object exec() throws Exception {
						//选择的单据元素
						checkSelected();
						ArrayList<?> selectedIdValues = getSelectedIdValues();
						StringBuffer errorMsg = new StringBuffer();
						for (int i = 0; i < selectedIdValues.size(); i++) {
							  String generateVoucherTemp = new GenerateVoucherTempUtil().generateVoucherTemp(selectedIdValues.get(i).toString(),"XMQZ_XXQZ",null);
							  //更新合同状态
							  TenantContractInfo info = TenantContractFactory.getRemoteInstance().getTenantContractInfo("where id='"+selectedIdValues.get(i).toString()+"'");
							  info.setStatus(tenantStatus.start);
							  SelectorItemCollection sc=new SelectorItemCollection();
							  sc.add("status");
							  TenantContractFactory.getRemoteInstance().updatePartial(info, sc);
							  if (generateVoucherTemp.length() > 0) {
								errorMsg.append(generateVoucherTemp);
							}
						}
						return errorMsg;
					}
					public void afterExec(Object obj) throws Exception {
						//反馈信息
						StringBuffer isSuccess = (StringBuffer) obj;
						if (isSuccess.length() > 0) {
							MsgBox.showDetailAndOK(null, "部分单据生成预制证失败，请查看详细信息！", isSuccess.toString(), 5);
						}else{
							MsgBox.showInfo("生成预制证成功！");
						}
					}
				});
				dialog.show();
			}
		});*/
		btnTraceDown.setVisible(true);
		btnTraceDown.setEnabled(true);
    }

    /**
     * 获取自定义查询过滤框
     * @return
     * @throws Exception
     */
    private CustomerQueryPanel getFilerUI()throws Exception {
    	filterUI = new ContractFilterUI();
    	return filterUI;
	}
    
    /**
     * 初始化工具菜单栏
     */
    /*@Override
	public void initUIToolBarLayout() {
		super.initUIToolBarLayout();
		this.toolBar.add(btnGenerateProVoucher);
	}*/
    
    /**
     * 根据创建日期倒叙
     */
    @Override
    protected void beforeExcutQuery(EntityViewInfo ev) {
//    	SorterItemCollection sortCol = new SorterItemCollection();
//    	SorterItemInfo sort1 = new SorterItemInfo("startDate");		
//    	sort1.setSortType(SortType.DESCEND);
//    	sortCol.add(sort1);
//    	ev.setSorter(sortCol);
//    	ev.getSorter().add(new SorterItemInfo("startDate"));
    	super.beforeExcutQuery(ev);
    }
    
    /**
     * 列表界面打开是否打开过滤框
     */
    //manager:合同新增
    //history：历史合同
    //空 ：合同查询
    @Override
    protected boolean initDefaultFilter() {
    	Object obj = getUIContext().get("UIClassParam") ;
    	//合同新增时显示过滤
        if(obj!=null&&"manager".equals(obj.toString())){
        	return false;
        }else{
        	return true;
        }
    }
    
    
    /**
     * 获取自定义查询界面
     */
    @Override
    protected CommonQueryDialog initCommonQueryDialog() {
    	CommonQueryDialog abc = super.initCommonQueryDialog();
    	abc.setWidth(500);
    	abc.setHeight(400);
    	try {
    		SCMPromptBoxFactory scmF7Factory =
    			new SCMPromptBoxFactory(getFilerUI(), getMainBizOrgType());
    		abc.setPromptBoxFactory(scmF7Factory);
    		abc.addUserPanel(getFilerUI());
    	} catch (Exception e) {
    	}
    	return abc;
    }
    
    @Override
    public void actionBizClose_actionPerformed(ActionEvent e) throws Exception {
    	// TODO Auto-generated method stub
    	int  rowIndex=this.tblMain.getSelectManager().getActiveRowIndex();
    	if(rowIndex<0){
    		
    		MsgBox.showWarning("请先选择行");
    		this.abort();
    	}
 
    	
    	Object id=this.tblMain.getRow(this.tblMain.getSelectManager().getActiveRowIndex()).getCell("id").getValue();
    	
    	TenantContractCollection tc=TenantContractFactory.getRemoteInstance().getTenantContractCollection("where id='"+id+"'");
    	if(tc.size()<0)
    	{
    		MsgBox.showWarning("发生错误，id为"+id+"的租赁合同已经不存在");
    		this.abort();
    		
    	}
    	
    	TenantContractInfo info=tc.get(0);
    	if(!info.getStatus().equals(tenantStatus.start))
    	{
      		MsgBox.showWarning("该租赁合同未起租，不能关闭");
    		this.abort();
    	}
    	
    	
    	info.setStatus(tenantStatus.end);
    	
    	SelectorItemCollection sc=new SelectorItemCollection();
    	
    	sc.add("status");
    	
    	int rs=MsgBox.showConfirm2("是否确认关闭合同"+info.getNumber()+"？");
    	
    	if(rs==0){
    	
    	try{
    	TenantContractFactory.getRemoteInstance().updatePartial(info, sc);
    	}catch(Exception ee){
    		MsgBox.showWarning("更新合同状态失败"+ee.getMessage());
    	}  	
    	
    	}
    	actionRefresh.actionPerformed(e);
    	super.actionBizClose_actionPerformed(e);

    }
    
    @Override
    public void actionBizCancel_actionPerformed(ActionEvent e) throws Exception {
    	// TODO Auto-generated method stub
    	int  rowIndex=this.tblMain.getSelectManager().getActiveRowIndex();
    	if(rowIndex<0){
    		
    		MsgBox.showWarning("请先选择行");
    		this.abort();
    	}
 
    	
    	Object id=this.tblMain.getRow(this.tblMain.getSelectManager().getActiveRowIndex()).getCell("id").getValue();
    	
    	TenantContractCollection tc=TenantContractFactory.getRemoteInstance().getTenantContractCollection("where id='"+id+"'");
    	if(tc.size()<0)
    	{
    		MsgBox.showWarning("发生错误，id为"+id+"的租赁合同已经不存在");
    		this.abort();
    		
    	}
    	
    	TenantContractInfo info=tc.get(0);
    	if(!info.getStatus().equals(tenantStatus.sign))
    	{
      		MsgBox.showWarning("该租赁合同状态不是签约，不能撤销");
    		this.abort();
    	}
    	
    	
    	info.setStatus(tenantStatus.stop);
    	
    	SelectorItemCollection sc=new SelectorItemCollection();
    	
    	sc.add("status");
    	
    	int rs=MsgBox.showConfirm2("是否确认撤销合同"+info.getNumber()+"？");
    	
    	if(rs==0){
    	
    	try{
    	TenantContractFactory.getRemoteInstance().updatePartial(info, sc);
    	}catch(Exception ee){
    		MsgBox.showWarning("更新合同状态失败"+ee.getMessage());
    	}  	
    	
    	}
    	actionRefresh.actionPerformed(e);
    	super.actionBizCancel_actionPerformed(e);

    }
    
    @Override
    public void actionStart_actionPerformed(ActionEvent e) throws Exception {
    	// TODO Auto-generated method stub
    
    	
    	
    	int  rowIndex=this.tblMain.getSelectManager().getActiveRowIndex();
    	if(rowIndex<0){
    		
    		MsgBox.showWarning("请先选择行");
    		this.abort();
    	}
 
    	
    	Object id=this.tblMain.getRow(this.tblMain.getSelectManager().getActiveRowIndex()).getCell("id").getValue();
    	
    	TenantContractCollection tc=TenantContractFactory.getRemoteInstance().getTenantContractCollection("select *,entrys.*,entrys.taxRate.*,tenBizType.*,AssEntrys.*,AssEntrys.costType.*,AssEntrys.taxRate.* where id='"+id+"'");
    	if(tc.size()<0)
    	{
    		MsgBox.showWarning("发生错误，id为"+id+"的租赁合同已经不存在");
    		this.abort();
    		
    	}
    	
    	TenantContractInfo info=tc.get(0);
    	if(!info.getStatus().equals(tenantStatus.sign))
    	{
      		MsgBox.showWarning("该租赁合同状态不是签约，不能起租");
    		this.abort();
    	}
    	
    	
    	info.setStatus(tenantStatus.start);
    	
    	SelectorItemCollection sc=new SelectorItemCollection();
    	info.put("isStart", true);
    	sc.add("status");
    	
    	int rs=MsgBox.showConfirm2("是否确认起租合同"+info.getNumber()+"？");
    	
    	if(rs==0){
    	
    	try{
    	TenantContractFactory.getRemoteInstance().start(info, null);
    	}catch(Exception ee){
    		MsgBox.showWarning("更新合同状态失败"+ee.getMessage());
    	}  	
    	
    	}
    	actionRefresh.actionPerformed(e);
     	super.actionStart_actionPerformed(e);
    }
    
    @Override
    protected void prepareUIContext(UIContext uiContext, ActionEvent e) {
    	// TODO Auto-generated method stub
        if(e.getActionCommand()!=null){
        	
        	if(e.getActionCommand().equals("com.kingdee.eas.custom.businessbills.client.AbstractTenantContractListUI$ActionBizChange"))
        	{
        		uiContext.put("isChange", true);
        	}
        	else if(e.getActionCommand().equals("com.kingdee.eas.custom.businessbills.client.AbstractTenantContractListUI$ActionSpecialChange"))
        	{
        		uiContext.put("isChange", true);
        		uiContext.put("isSpecialChange", true);
        	}
        	else if(e.getActionCommand().equals("com.kingdee.eas.custom.businessbills.client.AbstractTenantContractListUI$ActionStart")){
        		
        		uiContext.put("isStart", true);
        	}
        	else if(e.getActionCommand().equals("com.kingdee.eas.custom.businessbills.client.AbstractTenantContractListUI$ActionBillEdit")){
        		
        		uiContext.put("partEdit", false);
        	}
        	else if(e.getActionCommand().equals("com.kingdee.eas.custom.businessbills.client.AbstractTenantContractListUI$ActionRentChange"))
        	{
        		/*
        		 * 租金变更按钮功能修改2019.11.25
        		 * @author weishengli
        		 * @date 2019.11.25
        		 */
        		uiContext.put("isRentChange", true);
        	}
         }
        Object obj = getUIContext().get("UIClassParam");
		if(obj!=null){
        	uiContext.put("UIClassParam", obj);
        }
    	super.prepareUIContext(uiContext, e);
    }
    
    @Override
    public void actionBizChange_actionPerformed(ActionEvent e) throws Exception {

    	actionEdit_actionPerformed(e);
    }
    
    @Override
    public void actionBillEdit_actionPerformed(ActionEvent e) throws Exception {
    	// TODO Auto-generated method stub
    	actionEdit_actionPerformed(e);
    }
    
    @Override
    public void actionRentChange_actionPerformed(ActionEvent e)throws Exception {
    	//2019.11.25，租金变更按钮功能调整
    	actionEdit_actionPerformed(e);
       /* if(this.getSelectedIdValues().size()>0){
            String id=	this.getSelectedIdValues().get(0).toString();
            
            UIContext uiContext=new UIContext();
    		uiContext.put("contractId", id);
            IUIFactory uiFactory = null;
    	    uiFactory = UIFactory.createUIFactory(UIFactoryName.MODEL);
    	    IUIWindow uiWindow = uiFactory.create("com.kingdee.eas.custom.businessbills.client.RentChangeUI", uiContext, null,OprtState.ADDNEW);
    	    uiWindow.show();
            }
            else{
            	MsgBox.showWarning("请先选择行");
            	this.abort();
            	return;
            }*/
    }
    
    
    @Override
    public void actionSpecialChange_actionPerformed(ActionEvent e)
    		throws Exception {
    	 actionEdit_actionPerformed(e);
    }
    
    @Override
    public void actionAdjustInvoiceInfo_actionPerformed(ActionEvent e)
    		throws Exception {
    	Object id=this.tblMain.getRow(this.tblMain.getSelectManager().getActiveRowIndex()).getCell("id").getValue();
    	super.actionAdjustInvoiceInfo_actionPerformed(e);
		UIContext uiContext=new UIContext();
		uiContext.put("id", id);
        IUIFactory uiFactory = null;
	    uiFactory = UIFactory.createUIFactory(UIFactoryName.MODEL);
	    IUIWindow uiWindow = uiFactory.create("com.kingdee.eas.custom.businessbills.client.ContractInvoiceInfoAdjust", uiContext, null,OprtState.ADDNEW);
	    uiWindow.show();
    
    
    
    }
 
    @Override
    protected boolean isFootVisible() {
    	return true;
    }
    
    @Override
    public void onLoad() throws Exception {
    	super.onLoad();
    	
    	//暂时放出新增\删除按钮，上线需删除新增
    	this.actionRemove.setVisible(true);
   
        this.tblMain.getGroupManager().setGroup(false);
        this.tblMain.refresh();
        setList(); 
		//获取界面参数
		Object obj = getUIContext().get("UIClassParam") ;
		//判断，根据不同的入口
        if(obj!=null&&"manager".equals(obj.toString())){
        	this.actionEdit.setVisible(false);
        	this.setUITitle("合同新增");
        	this.actionAddNew.setVisible(true);
//        	this.newContractExport.setVisible(true);
//        	this.newContractImport.setVisible(true);
        	this.actionSpecialChange.setVisible(false);
        	this.actionBizChange.setEnabled(true);
        	
        	//SLC 2019-10-08 隐藏租金变更、单据修改按钮
//        	this.actionRentChange.setEnabled(true);
        	this.actionRentChange.setVisible(false);
//        	this.actionBillEdit.setEnabled(true);
        	this.actionBillEdit.setVisible(false);
        	
        	
        	
        	//SLC 2019-09-23
        	this.actionEdit.setVisible(true);
        	this.actionRemove.setVisible(true);
        	
        	// btnGenerateProVoucher.setVisible(true);
        	
        	//SLC 2019-10-08 隐藏 业务部、业务子部
        	tblMain.getColumn("departStr").getStyleAttributes().setHided(true);
        	tblMain.getColumn("bizDepartStr").getStyleAttributes().setHided(true);
        	tblMain.getColumn("subBizDepartStr").getStyleAttributes().setHided(true);
        	tblMain.getColumn("suppliers").getStyleAttributes().setHided(false);
        	tblMain.getColumn("company.name").getStyleAttributes().setHided(false);
        }
        else if(obj!=null&&"history".equals(obj.toString())){
          	this.setUITitle("历史合同清单");
          	this.actionEdit.setVisible(false);
          	this.actionAddNew.setEnabled(false);
        	this.exportData.setVisible(false);
        	this.importData.setVisible(false);
            this.actionSpecialChange.setVisible(false);
        	this.actionBizChange.setVisible(false);
            this.actionRentChange.setVisible(false);
            this.actionBillEdit.setVisible(false);
            //btnGenerateProVoucher.setVisible(false);
        }
        else{
        	this.actionEdit.setVisible(true);
        	this.setUITitle("合同查询");
        	/*this.exportData.setVisible(true);
        	this.importData.setVisible(true);*/
        	
        	//this.actionSpecialChange.setEnabled(true);
        	
        	this.actionBizChange.setVisible(false);
            this.actionRentChange.setVisible(true);
            this.actionRentChange.setEnabled(true);
            this.actionBillEdit.setVisible(false);
            this.actionSpecialChange.setVisible(true);
            this.actionSpecialChange.setEnabled(true);
           // btnGenerateProVoucher.setVisible(false);
        }
        this.actionAdjustInvoiceInfo.setVisible(false);
    	this.actionBizClose.setVisible(false);
    	this.actionBizCancel.setVisible(false);
    	this.actionStart.setVisible(false);
    	//this.btnGenerateProVoucher.setVisible(false);
    	this.actionTraceDown.setVisible(false);
        this.btnTraceDown.setVisible(false);
        this.actionAttachment.setVisible(false);
        this.actionAuditResult.setVisible(false);
       this.menuWorkFlow.setVisible(false);
       this.menuBiz.setVisible(false);
       this.menuEdit.setVisible(false);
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
    
    
    @Override
    //是否忽略组织过滤
    protected boolean isIgnoreCUFilter() {
    	
//    	CompanyOrgUnitInfo companyFI = SysContext.getSysContext().getCurrentFIUnit();
//    	//是否是虚体 
//    	//是：true 否：false 
//    	if(!companyFI.isIsBizUnit()){
//    		return true;
//    	}else{
//    		return false;
//    	}
    	return super.isIgnoreCUFilter();
    }
    
    
    //设置列表界面字段的显示隐藏
	private void setList() {
		tblMain.checkParsed();
		//获取界面参数
		Object obj = getUIContext().get("UIClassParam") ;
		//判断，根据不同的入口，显示不同的字段
        if(obj!=null&&"manager".equals(obj.toString())){
        	tblMain.getColumn("company.name").getStyleAttributes().setHided(true);
        	tblMain.getColumn("status").getStyleAttributes().setHided(true);
        	tblMain.getColumn("department.name").getStyleAttributes().setHided(true);
        	tblMain.getColumn("endDate").getStyleAttributes().setHided(true);
        	tblMain.getColumn("package").getStyleAttributes().setHided(true);
        	tblMain.getColumn("packageDate").getStyleAttributes().setHided(true);
        	tblMain.getColumn("totalRent").getStyleAttributes().setHided(true);
        	tblMain.getColumn("totalInterest").getStyleAttributes().setHided(true);
        	tblMain.getColumn("initialPayment").getStyleAttributes().setHided(true);
        	tblMain.getColumn("deposit").getStyleAttributes().setHided(true);
        	tblMain.getColumn("hirePurchase").getStyleAttributes().setHided(true);
        	tblMain.getColumn("consult").getStyleAttributes().setHided(true);
        	tblMain.getColumn("charge").getStyleAttributes().setHided(true);
        	tblMain.getColumn("rebate").getStyleAttributes().setHided(true);
        	tblMain.getColumn("otherAmount").getStyleAttributes().setHided(true);
        	tblMain.getColumn("premiumIn").getStyleAttributes().setHided(true);
        	tblMain.getColumn("premiumOut").getStyleAttributes().setHided(true);
        	tblMain.getColumn("otherOut").getStyleAttributes().setHided(true);
        	tblMain.getColumn("supplier.name").getStyleAttributes().setHided(true);
        	tblMain.getColumn("adjustInterestWay").getStyleAttributes().setHided(true);
        	tblMain.getColumn("adjustInterestTime").getStyleAttributes().setHided(true);
        	tblMain.getColumn("interestRate").getStyleAttributes().setHided(true);
        	tblMain.getColumn("IRR").getStyleAttributes().setHided(true);
        	tblMain.getColumn("industryG1").getStyleAttributes().setHided(true);
        	tblMain.getColumn("industryG2").getStyleAttributes().setHided(true);
        	tblMain.getColumn("industryG3").getStyleAttributes().setHided(true);
        	tblMain.getColumn("relateBizNo").getStyleAttributes().setHided(true);
        	tblMain.getColumn("euipment").getStyleAttributes().setHided(true);
        	tblMain.getColumn("project.name").getStyleAttributes().setHided(false);
        	tblMain.getColumn("easClose").getStyleAttributes().setHided(true);
        	tblMain.getColumn("suppliers").getStyleAttributes().setHided(true);
        	tblMain.getColumn("isImport").getStyleAttributes().setHided(true);
        	tblMain.getColumn("dept.name").getStyleAttributes().setHided(true);
        }
        else if(obj!=null&&"history".equals(obj.toString())){

        	tblMain.getColumn("version").getStyleAttributes().setHided(false);
        	
        }
        //20191114设置列冻结
   	 	tblMain.getColumn("bizTypeDisplay.name").getStyleAttributes().setLocked(true);
	}
    
    @Override
    protected IQueryExecutor getQueryExecutor(IMetaDataPK metaDataPK,
    		EntityViewInfo info) {
    	/*
       	if(this.tblMain.getFootManager()==null){
        	KDTFootManager fm=new KDTFootManager(this.tblMain);
        	fm.addFootView();
        	
       
        	this.tblMain.setFootManager(fm);
        	IRow footRow=fm.addFootRow(0);
        	 footRow.getStyleAttributes().setHorizontalAlign(com.kingdee.bos.ctrl.kdf.util.style.Styles.HorizontalAlignment.getAlignment("right"));
        	 tblMain.getIndexColumn().setWidthAdjustMode((short)1);
        	 tblMain.getIndexColumn().setWidth(30);
             fm.addIndexText(0, "合计");
       }*/
    	Object obj = getUIContext().get("UIClassParam") ;
    	if(obj!=null&&"manager".equals(obj.toString())){
    		FilterInfo oldFilter = info.getFilter();
    		FilterInfo filter = new FilterInfo(); //设置过滤条件
    		filter.getFilterItems().add(new FilterItemInfo("sourceSys" ,"手工新增",CompareType.EQUALS));
    		filter.getFilterItems().add(new FilterItemInfo("isLast" ,true,CompareType.EQUALS));
    		//TODO
//    		filter.getFilterItems().add(new FilterItemInfo("isDone" ,1,CompareType.EQUALS));
    		try {
				filter.mergeFilter(oldFilter, "AND");
			} catch (BOSException e) {
				e.printStackTrace();
			}
    		info.setFilter(filter);
    	}
    	// Richard-2023-Start
    	else if(obj!=null&&"admin".equals(obj.toString())){
    		FilterInfo oldFilter = info.getFilter();
    		FilterInfo filter = new FilterInfo(); //设置过滤条件
    		filter.getFilterItems().add(new FilterItemInfo("isLast" ,true,CompareType.EQUALS));
    		boolean refFeeEnable = RefFeeTypeUtil.isEnableRefFeeType(null);
    		boolean factoringEnable = FactoringUtil.isEnableFactoring(null);
    		if(refFeeEnable && factoringEnable) {
    			//
    		} else if(refFeeEnable) {
    			filter.getFilterItems().add(new FilterItemInfo("tenbiztype.number","YWLX_4",CompareType.NOTEQUALS));
    			filter.getFilterItems().add(new FilterItemInfo("tenbiztype.number","YWLX_4",CompareType.EQUALS));
    			filter.getFilterItems().add(new FilterItemInfo("status" ,1,CompareType.NOTEQUALS));
        		filter.getFilterItems().add(new FilterItemInfo("isDone" ,1,CompareType.EQUALS));
        		filter.setMaskString("#0 and (#1 or (#2 and (#3 or #4))) ");
    		} else if(factoringEnable) {
    			filter.getFilterItems().add(new FilterItemInfo("tenbiztype.number","YWLX_4",CompareType.EQUALS));
    			filter.getFilterItems().add(new FilterItemInfo("tenbiztype.number","YWLX_4",CompareType.NOTEQUALS));
    			filter.getFilterItems().add(new FilterItemInfo("status" ,1,CompareType.NOTEQUALS));
        		filter.getFilterItems().add(new FilterItemInfo("isDone" ,1,CompareType.EQUALS));
        		filter.setMaskString("#0 and (#1 or (#2 and (#3 or #4))) ");
    		} else {
    			filter.getFilterItems().add(new FilterItemInfo("status" ,1,CompareType.NOTEQUALS));
        		filter.getFilterItems().add(new FilterItemInfo("isDone" ,1,CompareType.EQUALS));
        		filter.setMaskString("#0 and ( #1 or #2 )");
    		}
    		try {
				filter.mergeFilter(oldFilter, "AND");
			} catch (BOSException e) {
				e.printStackTrace();
			}
    		info.setFilter(filter);
    	}
    	// Richard-2023-End
    	else if(obj!=null&&"history".equals(obj.toString())){
    		FilterInfo oldFilter = info.getFilter();
    		FilterInfo filter = new FilterInfo(); //设置过滤条件
    		filter.getFilterItems().add(new FilterItemInfo("isLast" ,false,CompareType.EQUALS));
    		//TODO
//    		filter.getFilterItems().add(new FilterItemInfo("isDone" ,1,CompareType.EQUALS));
    		
    		try {
				filter.mergeFilter(oldFilter, "AND");
			} catch (BOSException e) {
				e.printStackTrace();
			}
    		info.setFilter(filter);	
    	}
    	else{
    		FilterInfo oldFilter = info.getFilter();
    		FilterInfo filter = new FilterInfo(); //设置过滤条件
    		filter.getFilterItems().add(new FilterItemInfo("isLast" ,true,CompareType.EQUALS));
    		//TODO
    		filter.getFilterItems().add(new FilterItemInfo("status" ,1,CompareType.NOTEQUALS));
    		filter.getFilterItems().add(new FilterItemInfo("isDone" ,1,CompareType.EQUALS));
    		filter.setMaskString("#0 and ( #1 or #2 )");
    		try {
				filter.mergeFilter(oldFilter, "AND");
			} catch (BOSException e) {
				e.printStackTrace();
			}
    		info.setFilter(filter);	
    		
    	}
       	IQueryExecutor rs=super.getQueryExecutor(metaDataPK, info); 	
       	return rs;
 
    }
    
    @Override
    protected void afterTableFillData(KDTDataRequestEvent e) {
    	super.afterTableFillData(e);
    	this.tblMain.checkParsed();
    	//FootSumUtil.apendFootRow(this.tblMain, new String[]{"euipment","deposit","initialPayment","hirePurchase","netfinancing","charge","consult","premium","rebate","otherAmount","totalRent","totalInterest","totalInterestNoTax"});
    }
    
    
    
    @Override
    public void loadFields() {
    	super.loadFields();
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
    		dp.putContextParam("mainQuery", mainQuery);
    	}
    	DatataskCaller dc = new DatataskCaller();
    	dc.setParentComponent(this);
    	dc.invoke(para, 1);
    }

    protected ArrayList getExportParam(){
    	DatataskParameter param = new DatataskParameter();
    	param.solutionName = "eas.cus.test";
    	param.alias = InvClientUtils.getResource("test");
    	param.varList = new ArrayList();
    	param.datataskMode = 1;
    	ArrayList paramList = new ArrayList();
    	paramList.add(param);
    	return paramList;
    }
    
    @Override
    protected void importData_actionPerformed(ActionEvent e) throws Exception {
		try {
			//获取解析excel后得到的数据
			List<Map<String, Object>> list = excelUtil.setExcelImport(4);
			System.out.println(list);
			if(list.size()>0&&list.size()<=50){
				for (int i = 0; i < list.size(); i++) {
//					int rowCount =  kDTable1.getRowCount();
					Map<String, Object> map =  list.get(i);
					TenantContractCollection tc  = null;
					TenantContractInfo info = null;
					if(map.get("FNumber")!=null){
						tc = TenantContractFactory.getRemoteInstance().getTenantContractCollection("select *,Tenant.*,TenBizType.*,Entrys.*,entrys.taxRate.*,AssEntrys.*,AssEntrys.costType.*,AssEntrys.taxRate.*,RevCalEntry.* where number = '"+map.get("FNumber")+"' and isLast=1");
						if(tc.size()>0){
							info  = tc.get(0);
						}
					}else{
						throw new EASBizException(new NumericExceptionSubItem("","第"+(i+1)+"行没有找到合同编号为："+map.get("FNumber")+"的合同"));
					}
					if(map.get("FIndustryG1")!=null){
						info.setIndustryG1((String)map.get("FIndustryG1"));
					}
					if(map.get("FIndustryG2")!=null){
						info.setIndustryG2((String)map.get("FIndustryG2"));
					}
					if(map.get("FIndustryG3")!=null){
						info.setIndustryG3((String)map.get("FIndustryG3"));
					}
					if(map.get("FIRR")!=null){
						BigDecimal bigDecimal = stringToBigdec(map,"FIRR");
						info.setIRR(bigDecimal);
					}
					if(map.get("FXIRR")!=null){
						BigDecimal bigDecimal = stringToBigdec(map,"FXIRR");
						info.setXIRR(bigDecimal);
					}
					if(map.get("FInterestRate")!=null){
						BigDecimal bigDecimal = stringToBigdec(map,"FInterestRate");
						info.setInterestRate(bigDecimal);
					}
					if(map.get("FAdjustInterestWay")!=null){
						info.setAdjustInterestWay((String)map.get("FAdjustInterestWay"));
					}
					if(map.get("FAdjustInterestTime")!=null){
						info.setAdjustInterestTime((String)map.get("FAdjustInterestTime"));
					}
					//TenantContractFactory.getRemoteInstance().update(new ObjectUuidPK(info.getId()), info);
					ChangeManageFactory.getRemoteInstance().genChangeMange(info,ContractChangeTypeEnum.change,null,null,true);
				}
			}else if(list.size()>50){
				MsgBox.showConfirm2("每次最多修改五十条数据");
			}else if (list.size()==0){
				MsgBox.showConfirm2("excel中数据为空");
			}
			MsgBox.showConfirm2("数据导入成功！");
		} catch (Exception e2) {
			e2.printStackTrace();
			throw new EASBizException(new NumericExceptionSubItem("","数据导入失败，失败原因:"+e2.getMessage()));
		}

    }

	private BigDecimal stringToBigdec(Map<String, Object> map,String text) {
		String abc = (String) map.get(text);
		if(isNumeric(abc)){
			double a = Double.parseDouble(abc);
			System.out.println(a);
			BigDecimal bigDecimal = BigDecimal.ZERO;
			bigDecimal = new BigDecimal(a);
			return bigDecimal;
		}else{
			return BigDecimal.ZERO;
		}
		
	}
	
	public boolean isNumeric(String str) {
		Pattern pattern = Pattern.compile("^(\\-|\\+)?\\d+(\\.\\d+)?$");
		Matcher isNum = pattern.matcher(str);
		if (!isNum.matches()) {
			return false;
		}
		Double qty = new Double(str);
		if (qty == 0) {
			return false;
		}
		return true;
	}
    /**
     * 模板导出
     */
    @Override
	protected void newContractExport_actionPerformed(ActionEvent e)
			throws Exception {
    	String[] key={"FNumber","Issue","TaxRate","AppDate","AppRent","AppPrincipal","AppInterest"};
    	String[] value={"业务合同编号","期次","税率","应收日期","应收租金","应收本金","应收利息"};
    	String name="合同";
		excelUtil.Template(key, value, name);
		super.newContractExport_actionPerformed(e);
	}
    
    /**
     * 批量导入
     */
	@Override
	protected void newContractImport_actionPerformed(ActionEvent e)
			throws Exception {
		List<Map<String, Object>> list = excelUtil.setExcelImport(3);
		Map<String, TenantContractEntryCollection> tenant = new HashMap<String, TenantContractEntryCollection>();
		if(list != null){
			for (int i = 0; i < list.size(); i++) {
				Map<String, Object> map = list.get(i);
				TenantContractInfo info=new TenantContractInfo();
				if(map.get("FNumber")!=null){
					TenantContractCollection tenantContractCollection = TenantContractFactory.getRemoteInstance().getTenantContractCollection("select *,Tenant.*,TenBizType.*,Entrys.*,entrys.taxRate.*,AssEntrys.*,AssEntrys.costType.*,AssEntrys.taxRate.*,RevCalEntry.* where number='"+map.get("FNumber")+"' and isLast=1");
					if(tenantContractCollection.size()>0){
						TenantContractInfo tenantContractInfo = tenantContractCollection.get(0);
						TenantContractEntryCollection entrys = tenantContractInfo.getEntrys();
						TenantContractEntryInfo tenantContractEntryInfo = new TenantContractEntryInfo();
						if(map.get("AppDate") != null){
							if(map.get("AppDate") instanceof Date){
								tenantContractEntryInfo.setAppDate((Date)map.get("AppDate"));
							}else{
								if(excelUtil.isValidDate(map.get("AppDate").toString())){
									SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
									tenantContractEntryInfo.setAppDate(format.parse(map.get("AppDate").toString()));
								}else{
									throw new EASBizException(new NumericExceptionSubItem("","合同编码为："+map.get("FNumber")+"租金序列的应收日期格式有误"));
								}
							}
						}else{
							throw new EASBizException(new NumericExceptionSubItem("","合同编码为："+map.get("FNumber")+"租金序列的应收日期为空"));
						}
						if(map.get("AppRent")!=null){
							BigDecimal AppRent = stringToBigdec(map, "AppRent");
							tenantContractEntryInfo.setAppRent(AppRent);
						}
						if(map.get("AppPrincipal")!=null){
							BigDecimal AppPrincipal = stringToBigdec(map, "AppPrincipal");
							tenantContractEntryInfo.setAppPrincipal(AppPrincipal);
						}
						if(map.get("AppInterest")!=null){
							BigDecimal AppInterest = stringToBigdec(map, "AppInterest");
							tenantContractEntryInfo.setAppInterest(AppInterest);
						}
						if(map.get("Issue")!=null){
							tenantContractEntryInfo.setIssue(map.get("Issue").toString());
						}else{
							throw new EASBizException(new NumericExceptionSubItem("","合同编码为："+map.get("FNumber")+"的 期次不能为空"));
						}
						if(map.get("TaxRate")!=null){
							BigDecimal taxRate = stringToBigdec(map, "TaxRate");
							tenantContractEntryInfo.setTaxRateStr(taxRate);
						}
						entrys.add(tenantContractEntryInfo);
						TenantContractFactory.getRemoteInstance().save(tenantContractInfo);
					}else{
						throw new EASBizException(new NumericExceptionSubItem("","未找到合同:"+map.get("FNumber").toString()));
					}
				}else{
					throw new EASBizException(new NumericExceptionSubItem("","导入的合同编号不能为空"));
				}
			}
		}else{
			throw new EASBizException(new NumericExceptionSubItem("","Excel中数据为空"));
		}
		MsgBox.showConfirm2("数据导入成功");
		super.newContractImport_actionPerformed(e);
	}

	/**
     * output storeFields method
     */
    public void storeFields()
    {
        super.storeFields();
    }

    /**
     * output tblMain_tableClicked method
     */
    protected void tblMain_tableClicked(com.kingdee.bos.ctrl.kdf.table.event.KDTMouseEvent e) throws Exception
    {
        super.tblMain_tableClicked(e);
    }

    /**
     * output tblMain_tableSelectChanged method
     */
    protected void tblMain_tableSelectChanged(com.kingdee.bos.ctrl.kdf.table.event.KDTSelectEvent e) throws Exception
    {
        int rowIndex =this.tblMain.getSelectManager().getActiveRowIndex();
        if(rowIndex<0){
        	
        	btnEdit.setEnabled(true);
        	  actionBillEdit.setEnabled(false);
        }
        else{
    	Object id=this.tblMain.getRow(rowIndex).getCell("id").getValue();
    	
    	TenantContractCollection tc=TenantContractFactory.getRemoteInstance().getTenantContractCollection("where id='"+id+"'");
    	if(tc.size()<0)
    	{
    		btnEdit.setEnabled(false);
    		  actionBillEdit.setEnabled(false);
    	}
    	
    	TenantContractInfo info=tc.get(0);
    	/*
    	if(info.getStatus().equals(tenantStatus.sign))
    	{
    		btnEdit.setEnabled(true);
    	}
    	else{
    		btnEdit.setEnabled(false);
    	}
    	*/
    	if(info.isIsImport()){
    		actionBizChange.setEnabled(false);
    	}
    	else{
    	    actionBizChange.setEnabled(true);	
    	}
    	
    	if(info.getStatus().equals(tenantStatus.preStart)){
    	
    	  actionBillEdit.setEnabled(true);
    	
        }
        else{
        	  actionBillEdit.setEnabled(false);
        }
        
        }
    	super.tblMain_tableSelectChanged(e);
        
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
    @Override
    protected String getEditUIModal() {
    	// TODO Auto-generated method stub
    	//return super.getEditUIModal();
    	return "com.kingdee.eas.base.uiframe.client.UINewTabFactory";
    }
    /**
     * output actionAddNew_actionPerformed
     */
    public void actionAddNew_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionAddNew_actionPerformed(e);
    }

    /**
     * output actionView_actionPerformed
     */
    public void actionView_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionView_actionPerformed(e);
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
     * output actionCreateTo_actionPerformed
     */
    public void actionCreateTo_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionCreateTo_actionPerformed(e);
    }

    /**
     * output actionCopyTo_actionPerformed
     */
    public void actionCopyTo_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionCopyTo_actionPerformed(e);
    }

    /**
     * output actionTraceUp_actionPerformed
     */
    public void actionTraceUp_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionTraceUp_actionPerformed(e);
    }

    /**
     * output actionTraceDown_actionPerformed
     */
    public void actionTraceDown_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionTraceDown_actionPerformed(e);
    }

    /**
     * output actionVoucher_actionPerformed
     */
    public void actionVoucher_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionVoucher_actionPerformed(e);
    }

    /**
     * output actionDelVoucher_actionPerformed
     */
    public void actionDelVoucher_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionDelVoucher_actionPerformed(e);
    }

    /**
     * output actionAuditResult_actionPerformed
     */
    public void actionAuditResult_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionAuditResult_actionPerformed(e);
    }

    /**
     * output actionViewDoProccess_actionPerformed
     */
    public void actionViewDoProccess_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionViewDoProccess_actionPerformed(e);
    }

    /**
     * output actionMultiapprove_actionPerformed
     */
    public void actionMultiapprove_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionMultiapprove_actionPerformed(e);
    }

    /**
     * output actionNextPerson_actionPerformed
     */
    public void actionNextPerson_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionNextPerson_actionPerformed(e);
    }

    /**
     * output actionWorkFlowG_actionPerformed
     */
    public void actionWorkFlowG_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionWorkFlowG_actionPerformed(e);
    }

    /**
     * output actionSendSmsMessage_actionPerformed
     */
    public void actionSendSmsMessage_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionSendSmsMessage_actionPerformed(e);
    }

    /**
     * output actionSignature_actionPerformed
     */
    public void actionSignature_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionSignature_actionPerformed(e);
    }

    /**
     * output actionWorkflowList_actionPerformed
     */
    public void actionWorkflowList_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionWorkflowList_actionPerformed(e);
    }

    /**
     * output actoinViewSignature_actionPerformed
     */
    public void actoinViewSignature_actionPerformed(ActionEvent e) throws Exception
    {
        super.actoinViewSignature_actionPerformed(e);
    }

    /**
     * output actionNumberSign_actionPerformed
     */
    public void actionNumberSign_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionNumberSign_actionPerformed(e);
    }

    /**
     * output actionTDPrint_actionPerformed
     */
    public void actionTDPrint_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionTDPrint_actionPerformed(e);
    }

    /**
     * output actionTDPrintPreview_actionPerformed
     */
    public void actionTDPrintPreview_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionTDPrintPreview_actionPerformed(e);
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.businessbills.TenantContractFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.businessbills.TenantContractInfo objectValue = new com.kingdee.eas.custom.businessbills.TenantContractInfo();
        return objectValue;
    }

}