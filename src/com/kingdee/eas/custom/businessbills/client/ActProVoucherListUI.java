/**
 * output package name
 */
package com.kingdee.eas.custom.businessbills.client;

//import org.apache.log4j.Logger;
import java.awt.event.ActionEvent;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import com.kingdee.bos.ctrl.kdf.table.KDTMergeManager;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.MetaDataPK;
import com.kingdee.bos.metadata.data.SortType;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.metadata.entity.SorterItemCollection;
import com.kingdee.bos.metadata.entity.SorterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.eas.base.commonquery.client.CommonQueryDialog;
import com.kingdee.eas.base.commonquery.client.CustomerQueryPanel;
import com.kingdee.eas.base.permission.UserInfo;
import com.kingdee.eas.base.permission.UserOrgPermFactory;
import com.kingdee.eas.base.uiframe.client.MainStatusBar;
import com.kingdee.eas.basedata.assistant.ISystemStatusCtrol;
import com.kingdee.eas.basedata.assistant.PeriodFactory;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolFactory;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.businessbills.ActProVoucherEntryCollection;
import com.kingdee.eas.custom.businessbills.ActProVoucherEntryInfo;
import com.kingdee.eas.custom.businessbills.ActProVoucherFactory;
import com.kingdee.eas.custom.businessbills.ActProVoucherInfo;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.voucherState;
import com.kingdee.eas.framework.SystemEnum;
import com.kingdee.eas.scm.common.client.SCMPromptBoxFactory;
import com.kingdee.eas.util.client.MsgBox;

/**
 * output class name
 */
public class ActProVoucherListUI extends AbstractActProVoucherListUI
{
    /**
	 * 序列化串行标记
	 */
	private static final long serialVersionUID = 51952606407699376L;
	//private static final Logger logger = CoreUIObject.getLogger(ActProVoucherListUI.class);
    //查询界面对象
    CustomerQueryPanel filterUI;
    
    /**
     * output class constructor
     */
    public ActProVoucherListUI() throws Exception
    {
    	super();
    	//20191114界面按钮调整
    	this.btnAttachment.setVisible(false);
    	this.btnAuditResult.setVisible(false);
    	//获取当前登录用户
    	UserInfo currentUserInfo = SysContext.getSysContext().getCurrentUserInfo();
    	//判断是否有预制证删除权限
    	boolean hasPerm = hasPerm(currentUserInfo.getId().toString(),"8938a229-ca27-4272-96a2-ff62bf730ee2PERMITEM");
    	hasPerm = true;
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
    	//作废按钮显示
    	btnDeleteByStatus.setText("作废预制证");
    	//
    	isShowEntry();
    }

    @Override
    protected List getQueryPKFields() {
    	List queryPKFields = super.getQueryPKFields();
    	if(queryPKFields.contains("entrys.id")){
    		queryPKFields.remove("entrys.id");
    	}
    	return queryPKFields;
    }
    
    
    /**
     * 界面展示
     */
    @Override
    public void onShow() throws Exception {
    	super.onShow();
    /*	//换行处理
    	for (int i = 0; i < tblMain.getRowCount(); i++) {
    		String v = (String)tblMain.getRow(i).getCell("event").getValue();
			String string = v.replace(" / ", "\r\n");
			tblMain.getRow(i).getCell("event").setValue(string);
		}*/
    }
    @Override
    protected void setSortForQuery(SorterItemInfo sortItem,
    		SorterItemInfo oldSortItem) throws Exception {
    	//获取当前主查询
    	EntityViewInfo mainQuery = getMainQuery();
    	//获取对应过滤器
    	FilterInfo filter = mainQuery.getFilter();
    	//是否设置只显示基本信息
    	FilterItemInfo isShowBase = new FilterItemInfo("id",null,CompareType.NOTEMPTY);
    	//是否携带标记
    	boolean isShowBaseBoo = filter.getFilterItems().contains(isShowBase);
    	if(isShowBaseBoo && oldSortItem.getPropertyName().contains("entrys")){
    		oldSortItem = null;
    	}
    	super.setSortForQuery(sortItem, oldSortItem);
    }
    /**
     * 界面重载
     */
    @Override
    public void onLoad() throws Exception {
    	//只显示基本信息-不带分录Query
    	if (isShowEntry()) {
    		this.mainQueryPK = new MetaDataPK("com.kingdee.eas.custom.businessbills.app.ActproVoucherWithoutEntryQuery");
    	}else{
    		this.mainQueryPK = new MetaDataPK("com.kingdee.eas.custom.businessbills.app.ActProVoucherQuery");
    	}
    	//页面设置按钮可见
    	super.onLoad();
    	//生成凭证按钮
    	btnVoucher.setVisible(true);
    	btnVoucher.setEnabled(true);
    	tblMain.checkParsed();
    	//还原按钮可用
    	btnReduction.setEnabled(true);
    	btnReduction.setVisible(false);
    	//制定列宽
    	tblMain.getColumn("voucherState").setWidth(60);
    	// 指明要对凭证状态分组，科目编码不分组
    	tblMain.getColumn("voucherState").setGroup(true);
    	tblMain.getColumn("voucherState").setMergeable(true);
    	tblMain.getColumn("entrys.account.longName").setGroup(false);
    	tblMain.getColumn("entrys.account.longName").setMergeable(false);
    	// 指定KDTable要进行数据分组
    	tblMain.getGroupManager().setGroup(true);
    	tblMain.getMergeManager().setMergeMode(KDTMergeManager.GROUP_MERGE);
    	//分组
    	tblMain.getGroupManager().group();
    	//设置排序
    	tblMain.getColumn("entrys.seq").setSortable(true);
    	//获取当前主查询
    	EntityViewInfo mainQuery = getMainQuery();
    	//获取对应过滤器
    	FilterInfo filter = mainQuery.getFilter();
    	//是否设置只显示基本信息
    	FilterItemInfo isShowBase = new FilterItemInfo("id",null,CompareType.NOTEMPTY);
    	//是否携带标记
    	boolean isShowBaseBoo = filter.getFilterItems().contains(isShowBase);
    	//获取排序器
    	SorterItemCollection sorter = mainQuery.getSorter();
    	if(sorter != null && !isShowBaseBoo){
    		sorter.add(new SorterItemInfo("entrys.seq"));
    	}
    	//是否展示
    	if (!isShowBaseBoo) {
    			hideOrShowEntry(false);
    	}else{
    			hideOrShowEntry(true);
    	}
    	//设置界面显示（制证人）
    	FilterItemInfo isPreVoucher = new FilterItemInfo("voucherState","2",CompareType.EQUALS);
    	//是否显示制证人
    	if(filter.getFilterItems().contains(isPreVoucher)){
    		//过滤条件中包含预制证状态
    		tblMain.getColumn("creatVoucherUserName").getStyleAttributes().setHided(true);
    	}else{
    		tblMain.getColumn("creatVoucherUserName").getStyleAttributes().setHided(false);
    	}
    	//tblMain.getStyleAttributes().setWrapText(true);
    	//期间显示
    	CompanyOrgUnitInfo companyInfo= SysContext.getSysContext().getCurrentFIUnit();//获取当前公司组织
    	ISystemStatusCtrol iSSC = SystemStatusCtrolFactory.getRemoteInstance();
    	String oql = " where company='"+companyInfo.getId()
    	+ "' and systemStatus.name ="+ SystemEnum.GENERALLEDGER_VALUE;
    	PeriodInfo currentPeriod = null;
    	if (iSSC.exists(oql)) {
    		SystemStatusCtrolInfo ssc = iSSC.getSystemStatusCtrolInfo(oql);
    		if (ssc != null) {
    			currentPeriod = ssc.getCurrentPeriod();
    			if (currentPeriod != null) {
    				currentPeriod = PeriodFactory.getRemoteInstance().getPeriodInfo(new ObjectUuidPK(currentPeriod.getId()));
    				MainStatusBar mainStatusBar2 = getMainStatusBar();
    				mainStatusBar2.setCurPeriod("当前期间:",currentPeriod.getPeriodYear()+"年第"+currentPeriod.getPeriodNumber()+"期");
    			}
    		}
    	}
    }
    
    
    /**
     * 刷新操作
     */
    @Override
    protected void refresh(ActionEvent e) throws Exception {
    	//获取当前主查询
    	EntityViewInfo mainQuery = getMainQuery();
    	//获取对应过滤器
    	FilterInfo filter = mainQuery.getFilter();
    	//是否设置只显示基本信息
    	FilterItemInfo isShowBase = new FilterItemInfo("id",null,CompareType.NOTEMPTY);
    	//是否携带标记
    	boolean isShowBaseBoo = filter.getFilterItems().contains(isShowBase);
    	//只显示基本信息-不带分录Query
    	if (isShowBaseBoo) {
    		this.mainQueryPK = new MetaDataPK("com.kingdee.eas.custom.businessbills.app.ActproVoucherWithoutEntryQuery");
    		//重置排序器By不带分录
    		SorterItemCollection sorter = getMainQuery().getSorter();
    		SorterItemInfo itemInfo2 = new SorterItemInfo("id");
    		itemInfo2.setSortType(SortType.ASCEND);
    		sorter.add(itemInfo2 );
    		getMainQuery().setSorter(sorter);
    		getMainQuery().setFilter(filter);
    	}else{
    		this.mainQueryPK = new MetaDataPK("com.kingdee.eas.custom.businessbills.app.ActProVoucherQuery");
    		//重置排序器By带分录
    		SorterItemCollection sorter = getMainQuery().getSorter();
    		SorterItemInfo itemInfo2 = new SorterItemInfo("id");
    		itemInfo2.setSortType(SortType.ASCEND);
    		sorter.add(itemInfo2 );
    		SorterItemInfo itemInfo = new SorterItemInfo("entrys.seq");
			itemInfo.setSortType(SortType.ASCEND);
			sorter.add(itemInfo);
			getMainQuery().setSorter(sorter);
			getMainQuery().setFilter(filter);
    	}
    	//是否展示
    	if (!isShowBaseBoo) {
    			hideOrShowEntry(false);
    	}else{
    			hideOrShowEntry(true);
    	}
    	//设置界面显示（制证人）
    	FilterItemInfo isPreVoucher = new FilterItemInfo("voucherState","2",CompareType.EQUALS);
    	//是否显示制证人
    	if(filter.getFilterItems().contains(isPreVoucher)){
    		//过滤条件中包含预制证状态
    		tblMain.getColumn("creatVoucherUserName").getStyleAttributes().setHided(true);
    	}else{
    		tblMain.getColumn("creatVoucherUserName").getStyleAttributes().setHided(false);
    	}
    	super.refresh(e);
    }
    
    
    
    /**
     * 隐藏或显示表体信息
     * @param isHide	是否隐藏
     * @date 2019.11.04
     * @author weishengli
     */
    private void hideOrShowEntry(boolean isHide) {
    	//隐藏或显示
    	tblMain.getColumn("entrys.account.longName").getStyleAttributes().setHided(isHide);
    	tblMain.getColumn("entrys.debit").getStyleAttributes().setHided(isHide);
    	tblMain.getColumn("entrys.credit").getStyleAttributes().setHided(isHide);
    	tblMain.getColumn("entrys.remark").getStyleAttributes().setHided(isHide);
    	tblMain.getColumn("entrys.asstActTypeName1").getStyleAttributes().setHided(isHide);
    	tblMain.getColumn("entrys.asstActTypeName2").getStyleAttributes().setHided(isHide);
	}

	/**
     * 过滤
     */
    /*@Override
    protected IQueryExecutor getQueryExecutor(IMetaDataPK arg0,EntityViewInfo arg1) {
    	//条件承载
    	EntityViewInfo evi =new EntityViewInfo();
    	 //设置过滤
    	FilterInfo filter = new FilterInfo();
    	filter.getFilterItems().add(new FilterItemInfo("event","销项开票%",CompareType.NOTLIKE));
    	filter.getFilterItems().add(new FilterItemInfo("event","进项认证%",CompareType.NOTLIKE));
    	filter.setMaskString("#0 or #1 ");
    	evi.setFilter(filter);
    	return super.getQueryExecutor(arg0, evi);
    }*/
    
    /**
     * 先弹出查询框
     */
    protected boolean initDefaultFilter() {
    	return true;
    }

    /**
     * 获取自定义查询过滤框
     * @return
     * @throws Exception
     */
    private CustomerQueryPanel getFilerUI() throws Exception {
    	filterUI = new ActProVoucherFilterUI();
    	return filterUI;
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
    		SCMPromptBoxFactory scmF7Factory = new SCMPromptBoxFactory(getFilerUI(), getMainBizOrgType());
    		abc.setPromptBoxFactory(scmF7Factory);
    		abc.addUserPanel(getFilerUI());
    	} catch (Exception e) {
    	}
    	return abc;
    }
    
   /* *//**
     * 执行查询sql前操作
     *//*
    @Override
    protected void beforeExcutQuery(EntityViewInfo arg0) {
    	super.beforeExcutQuery(arg0);
    	//设置排序
    	tblMain.getColumn("entrys.seq").setSortable(true);
    	EntityViewInfo mainQuery = getMainQuery();
    	SorterItemCollection sorter = mainQuery.getSorter();
    	if(sorter != null){
    		sorter.add(new SorterItemInfo("entrys.seq"));
    	}
    }*/
    
    /**
     * 组织
     */
    @Override
	protected FilterInfo getDefaultFilterForQuery() {
		FilterInfo filter = new FilterInfo();
		CompanyOrgUnitInfo companyFI = SysContext.getSysContext().getCurrentFIUnit();
		String id = companyFI.getId().toString();
		String longName = companyFI.getLongNumber().toString() + "%";
		// 是否是虚体
		// 是：true 否：false
		if (!companyFI.isIsBizUnit()) {
			filter.getFilterItems().add(new FilterItemInfo("CU.longNumber", longName,CompareType.LIKE));
		}else if("GKZL!SHZL%".equals(longName)){//租赁公司下可以查看所有组织的预制证：2020.04.22-askBy 国药-杨雯静
			filter.getFilterItems().add(new FilterItemInfo("CU.longNumber", "GKZL%", CompareType.LIKE));
		}else {
			filter.getFilterItems().add(new FilterItemInfo("CU.id", id, CompareType.EQUALS));
		}
		return filter;
	}
    
    /**
     * 作废按钮·软删除
     * @author weishengli
     * @date 2010-10-15
     * @description 预制凭证记录删除操作标记，不是实质上的数据库删除(删除标记弃用，使用预制证状态显示)
     */
    public void actionToVoid_actionPerformed(ActionEvent e) throws Exception {
    	//选择的单据元素
		checkSelected();
		ArrayList<?> selectedIdValues = getSelectedIdValues();
		int showConfirm = MsgBox.showConfirm2("是否确认作废所选预制证？");
		if (showConfirm == 0) {
			//提示信息承载
			StringBuffer sb = new StringBuffer("所选单据中：\n");
			for (int i = 0; i < selectedIdValues.size(); i++) {
				ActProVoucherInfo actProVoucher = ActProVoucherFactory.getRemoteInstance().getActProVoucherInfo("where id = '"+selectedIdValues.get(i).toString()+"'");
				//是否生成凭证
				boolean fivouchered = actProVoucher.isFivouchered();
				//是否被作废
				if ("4".equals(actProVoucher.getVoucherState().getValue())) {//已被作废
					sb.append("[所选第"+(i+1)+"条数据已是作废状态]\n");
				} else 	if(fivouchered){//已生成凭证
					sb.append("[所选第"+(i+1)+"条数据已生成凭证，请先删除凭证]\n");
				}else{
					actProVoucher.setIsDelete(true);//作废标记弃用，此处预留用作状态对照
					actProVoucher.setVoucherState(voucherState.delete);
					//修改状态
					SelectorItemCollection sc = new SelectorItemCollection();
					sc.add(new SelectorItemInfo("voucherState"));
					sc.add(new SelectorItemInfo("isDelete"));
					ActProVoucherFactory.getRemoteInstance().updatePartial(actProVoucher, sc);
				}
			}
			if (sb.length() >7) {
				MsgBox.showInfo(sb.toString()+"其他单据作废成功！");
			}else{
				MsgBox.showInfo("所选预制证作废成功！");
			}
			//刷新
			super.refresh(e);
		}
    }
    
    /**
     * 还原预制证
     */
    @Override
    public void actionReduction_actionPerformed(ActionEvent e) throws Exception {
    	//选择的单据元素
		checkSelected();
		ArrayList<?> selectedIdValues = getSelectedIdValues();
		int showConfirm = MsgBox.showConfirm2("是否确认还原所选预制证？");
		if (showConfirm == 0) {
			//提示信息承载
			StringBuffer sb = new StringBuffer("所选单据中：\n");
			for (int i = 0; i < selectedIdValues.size(); i++) {
				ActProVoucherInfo actProVoucher = ActProVoucherFactory.getRemoteInstance().getActProVoucherInfo("where id = '"+selectedIdValues.get(i).toString()+"'");
				//是否被作废
				if (!"4".equals(actProVoucher.getVoucherState().getValue())) {
					actProVoucher.setIsDelete(false);
					actProVoucher.setVoucherState(voucherState.pro);
					//修改状态
					SelectorItemCollection sc = new SelectorItemCollection();
					sc.add(new SelectorItemInfo("isDelete"));
					sc.add(new SelectorItemInfo("voucherState"));
					ActProVoucherFactory.getRemoteInstance().updatePartial(actProVoucher, sc);
				} else {
					sb.append("[-编号："+actProVoucher.getNumber()+"-]\n");
				}
			}
			if (sb.length() >7) {
				MsgBox.showInfo(sb.toString()+"已是正常状态，无需还原，其他单据还原成功！");
			}else{
				MsgBox.showInfo("所选预制证还原成功！");
			}
			//刷新
			super.refresh(e);
		}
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
	 * 生成凭证反写属性
	 */
	@Override
	public void actionVoucher_actionPerformed(ActionEvent e)throws Exception {
		//选择的单据元素
//		checkSelected();
//		ArrayList<?> selectedIdValues = getSelectedIdValues();
		super.actionVoucher_actionPerformed(e);
		//提示信息承载
		//StringBuffer errorMsg = new StringBuffer(""); 
//		for (int i = 0; i < selectedIdValues.size(); i++) {
//			ActProVoucherInfo actProVoucher = ActProVoucherFactory.getRemoteInstance().getActProVoucherInfo("where id = '"+selectedIdValues.get(i).toString()+"'");
//			//是否被作废
//		/*	if("4".equals(actProVoucher.getVoucherState().getValue())){
//				errorMsg.append("所选该单据第"+(i+1)+"条已是作废状态，不能生成凭证！\n");
//			}else if (actProVoucher.isFivouchered()) {*/
//				actProVoucher.setVoucherState(voucherState.vouchered);
//				actProVoucher.setCreatVoucherUserName(SysContext.getSysContext().getCurrentUserInfo().getName());
//				//修改状态
//				SelectorItemCollection sc = new SelectorItemCollection();
//				sc.add(new SelectorItemInfo("voucherState"));
//				sc.add(new SelectorItemInfo("creatVoucherUserName"));
//				ActProVoucherFactory.getRemoteInstance().updatePartial(actProVoucher, sc);
//			/*}*/
//		}
		/*if(errorMsg.length() > 0){
			MsgBox.showInfo(errorMsg.toString());
		}*/
		//刷新
//		super.refresh(e);
	}
	
	/**
	 * 删除凭证反写属性
	 */
	@Override
	public void actionDelVoucher_actionPerformed(ActionEvent e) throws Exception {
		//选择的单据元素
//		checkSelected();
//		ArrayList<?> selectedIdValues = getSelectedIdValues();
		super.actionDelVoucher_actionPerformed(e);
//		//提示信息承载
//		for (int i = 0; i < selectedIdValues.size(); i++) {
//			ActProVoucherInfo actProVoucher = ActProVoucherFactory.getRemoteInstance().getActProVoucherInfo("where id = '"+selectedIdValues.get(i).toString()+"'");
//			//是否被作废
//			if (!actProVoucher.isFivouchered()) {
//				actProVoucher.setVoucherState(voucherState.pro);
//				actProVoucher.setCreatVoucherUserName("");
//				//修改状态
//				SelectorItemCollection sc = new SelectorItemCollection();
//				sc.add(new SelectorItemInfo("voucherState"));
//				sc.add(new SelectorItemInfo("creatVoucherUserName"));
//				ActProVoucherFactory.getRemoteInstance().updatePartial(actProVoucher, sc);
//			}
//		}
//		//刷新
//		super.refresh(e);
	}

	/**
	 * 标准删除Action
	 * @author weishengli
	 * @date 2019.11.26
	 * @description 标准删除凭证的时候需要对应预收租金科目反写（减去值或置为0）
	 */
	@Override
	public void actionRemove_actionPerformed(ActionEvent e) throws Exception {
//		//选择的单据元素
//		checkSelected();
//		ArrayList<?> selectedIdValues = getSelectedIdValues();
//		//提示信息承载
//		for (int i = 0; i < selectedIdValues.size(); i++) {
//			//预制证信息
//			ActProVoucherInfo actProVoucher = ActProVoucherFactory.getRemoteInstance().getActProVoucherInfo("select *,entrys.*,entrys.account.*  where id = '"+selectedIdValues.get(i).toString()+"'");
//			//预制证分录
//			ActProVoucherEntryCollection entrys = actProVoucher.getEntrys();
//			if(entrys.size() > 0){
//				//遍历分录
//				for (int j = 0; j < entrys.size(); j++) {
//					//分录对象
//					ActProVoucherEntryInfo actProVoucherEntryInfo = entrys.get(j);
//					//科目编码
//					String accountNumber =actProVoucherEntryInfo.getAccount().getNumber();
//					//借贷方金额
//					BigDecimal debit = actProVoucherEntryInfo.getDebit();
//					BigDecimal credit = actProVoucherEntryInfo.getCredit();
//					//预收租金科目
//					if("2203001001".equals(accountNumber)){
//						/*
//						 * 将预收租金对应的合同中字段值进行反写
//						 */
////						TenantContractInfo tenantContractInfo = TenantContractFactory.getRemoteInstance().getTenantContractInfo("where number = '"+actProVoucher.getNumber()+"' and  isLast = '1'");
////						if(tenantContractInfo != null){
////							BigDecimal totalPreRent = tenantContractInfo.getBigDecimal("preRent");
////							if(debit != null && !debit.equals(BigDecimal.ZERO)){
////								totalPreRent = totalPreRent.subtract(debit);
////							}else if(credit != null && !credit.equals(BigDecimal.ZERO)){
////								totalPreRent = totalPreRent.subtract(credit);
////							}
////							//预收减少
////							tenantContractInfo.setBigDecimal("preRent", totalPreRent);
////							//更新合同预收租金总额字段
////							SelectorItemCollection sc2 = new SelectorItemCollection();
////							sc2.add(new SelectorItemInfo("preRent"));
////							TenantContractFactory.getRemoteInstance().updatePartial(tenantContractInfo, sc2);
////						}
//					}
//				}
//			}
//		}
//		//此处删除对应预收租金的需要注意，直接确认，不能点击取消
		super.actionRemove_actionPerformed(e);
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
        return com.kingdee.eas.custom.businessbills.ActProVoucherFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.businessbills.ActProVoucherInfo objectValue = new com.kingdee.eas.custom.businessbills.ActProVoucherInfo();
		
        return objectValue;
    }

}