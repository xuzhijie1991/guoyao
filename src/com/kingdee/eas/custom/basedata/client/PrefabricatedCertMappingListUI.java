/**
 * @Description 预制证关联映射
 */
package com.kingdee.eas.custom.basedata.client;

import java.awt.event.ActionEvent;

import com.kingdee.bos.ctrl.kdf.table.util.KDTableUtil;
import com.kingdee.bos.metadata.data.SortType;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.SorterItemCollection;
import com.kingdee.bos.metadata.entity.SorterItemInfo;
import com.kingdee.eas.base.commonquery.client.CommonQueryDialog;
import com.kingdee.eas.base.commonquery.client.CustomerQueryPanel;
import com.kingdee.eas.custom.basedata.IPrefabricatedCertMapping;
import com.kingdee.eas.custom.basedata.PrefabricatedCertMappingFactory;
import com.kingdee.eas.custom.basedata.PrefabricatedCertMappingInfo;
import com.kingdee.eas.custom.basedata.PrefabricatedCertMappingRoleDetialCollection;
import com.kingdee.eas.custom.basedata.PrefabricatedCertMappingRoleDetialInfo;
import com.kingdee.eas.scm.common.client.SCMPromptBoxFactory;
import com.kingdee.eas.util.client.MsgBox;

/**
 * 预制证关联映射列表界面ListUI
 * @Author wsl
 * @Date 2019-07-29
 */
public class PrefabricatedCertMappingListUI extends AbstractPrefabricatedCertMappingListUI
{
	//序列化串行标记号
	private static final long serialVersionUID = 5058990847645346487L;
	//日志对象
	//private static final Logger logger = CoreUIObject.getLogger(PrefabricatedCertMappingListUI.class);
	//查询界面对象
    CustomerQueryPanel filterUI;
    /**
     * @see UI构造
     */
    public PrefabricatedCertMappingListUI() throws Exception
    {
        super();
        this.tblMain.getColumn("templateName").setWidth(210);
        this.tblMain.getColumn("RoleDetials.tenBizType.name").setWidth(45);
        this.tblMain.getColumn("RoleDetials.chargeType.name").setWidth(60);
        this.tblMain.getColumn("RoleDetials.payWay.name").setWidth(50);
        this.tblMain.getColumn("RoleDetials.isDefaultSupplier").setWidth(50);
        this.tblMain.getColumn("RoleDetials.isRentend").setWidth(50);
        this.tblMain.getColumn("RoleDetials.isOutTable").setWidth(50);
        this.tblMain.getColumn("RoleDetials.isReady").setWidth(50);
        this.tblMain.getColumn("RoleDetials.debitEntry.longName").setWidth(235);
        this.tblMain.getColumn("RoleDetials.lendingEntry.longName").setWidth(235);
        this.tblMain.getColumn("RoleDetials.debitPro1GetDataSql0").setWidth(235);
    }
    
    public void onLoad() throws Exception {
    	super.onLoad();
    	/*融合单元格*/
    	this.tblMain.addHeadRow(0);
    	this.tblMain.getHeadRow(0).getCell(21).setValue("来源");
    	for(int i=0;i<21;i++){
    		this.tblMain.getHeadMergeManager().mergeBlock(0, i, 1, i);
    	}
    	this.tblMain.getHeadMergeManager().mergeBlock(0, 21, 0, 25);
    	//设置排序
    	EntityViewInfo mainQuery = getMainQuery();
    	SorterItemCollection sorter = mainQuery.getSorter();
    	SorterItemInfo sorterItemInfo1 = new SorterItemInfo("templateName");
    	sorterItemInfo1.setSortType(SortType.ASCEND);
    	SorterItemInfo sorterItemInfo2 = new SorterItemInfo("RoleDetials.seq");
    	sorterItemInfo2.setSortType(SortType.ASCEND);
    	sorter.add(sorterItemInfo1);
    	sorter.add(sorterItemInfo2);
    	mainQuery.setSorter(sorter);
    }

    /**
     * 刷新操作
     */
    @Override
    protected void refresh(ActionEvent e) throws Exception {
    	//设置排序
    	EntityViewInfo mainQuery = getMainQuery();
    	SorterItemCollection sorter = mainQuery.getSorter();
    	SorterItemInfo sorterItemInfo1 = new SorterItemInfo("templateName");
    	sorterItemInfo1.setSortType(SortType.ASCEND);
    	SorterItemInfo sorterItemInfo2 = new SorterItemInfo("RoleDetials.seq");
    	sorterItemInfo2.setSortType(SortType.ASCEND);
    	sorter.add(sorterItemInfo1);
    	sorter.add(sorterItemInfo2);
    	mainQuery.setSorter(sorter);
    	super.refresh(e);
    }
    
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
    	filterUI = new PrefabricatedCertMappingFilterUI();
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
    
    /**
     * @see 存储字段
     */
    public void storeFields()
    {
        super.storeFields();
    }

    /**
     * 编辑的时候不能修改编号
     */
    @Override
    public void actionEdit_actionPerformed(ActionEvent e) throws Exception {
    	super.actionEdit_actionPerformed(e);
    }
    
    /**
     * @see 获取业务接口
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.basedata.PrefabricatedCertMappingFactory.getRemoteInstance();
    }

    /**
     * @see 创建新数据
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.basedata.PrefabricatedCertMappingInfo objectValue = new com.kingdee.eas.custom.basedata.PrefabricatedCertMappingInfo();
		
        return objectValue;
    }
    @Override
    public void actionPrintPreview_actionPerformed(ActionEvent e)
    		throws Exception {
    	// TODO Auto-generated method stub
//    	super.actionPrintPreview_actionPerformed(e);
//    	final int[] selectedRows = KDTableUtil.getSelectedRows(this.tblMain);
//		if (selectedRows.length != 1) {
//			MsgBox.showInfo("请选择某条具体的记录行！");
//			abort();
//		}
//		int selerow = selectedRows[0];
//		String templateName = tblMain.getRow(selerow).getCell("templateName").getValue()
//				.toString();
//		IPrefabricatedCertMapping remoteInstance = PrefabricatedCertMappingFactory.getRemoteInstance();
//		String oql = "select id, number, description, templateView, RoleDetials.id, RoleDetials.seq, RoleDetials.filedName, RoleDetials.filedNumber, RoleDetials.debitEntry.id, RoleDetials.lendingEntry.id, RoleDetials.debitPro1GetDataSql where templateName = '" + templateName +"'";
//		PrefabricatedCertMappingInfo info = remoteInstance.getPrefabricatedCertMappingCollection(oql).get(0);
//		String sql = "INSERT INTO T_BAS_PrefabricatedCertMapping (FNumber, FID, FCreatorID, FCreateTime, FLastUpdateUserID, FLastUpdateTime, FControlUnitID, FTemplateView, FTemplateName, FDescription_L2) VALUES ('" 
//				+ info.getNumber()
//				+"', '" 
//				+ info.getId().toString()
//				+ "', '256c221a-0106-1000-e000-10d7c0a813f413B7DE7F', getdate(), '256c221a-0106-1000-e000-10d7c0a813f413B7DE7F', getdate(), 'IBUAAAAAB9LM567U', '"
//				+ info.getTemplateView()
//				+ "', '" 
//				+ templateName
//				+"', '" 
//				+ info.getDescription()
//				+ "');";
//		System.out.println(sql);
//		StringBuffer sb = new StringBuffer(sql);
//		sb.append("\n");
//		PrefabricatedCertMappingRoleDetialCollection detials = info.getRoleDetials();
//		for (int i = 0; i < detials.size(); i++) {
//			PrefabricatedCertMappingRoleDetialInfo detialInfo = detials.get(i);
//			String av1 = detialInfo.getDebitEntry() == null ? "" : detialInfo.getDebitEntry().getId().toString(), 
//					av2 = detialInfo.getLendingEntry() == null ? "" : detialInfo.getLendingEntry().getId().toString(),
//							con = detialInfo.getDebitPro1GetDataSql() == null ? "" : detialInfo.getDebitPro1GetDataSql();
//			sql =  "INSERT INTO T_BAS_PrefabricatedCMRD (FParentID, FID, FSeq, FFiledName, FFiledNumber, FIsHeader, FDebitEntryID, FLendingEntryID, FDebitPro1GetDataSql, FBillStatus, FIsDefaultSupplier, FIsOutTable, FIsRentend, FIsReady) VALUES ('" 
//				+ info.getId().toString()
//				+"', '" 
//				+ detialInfo.getId().toString() 
//				+ "', " 
//				+ detialInfo.getSeq()
//				+ ", '" 
//				+ detialInfo.getFiledName() 
//				+ "', '" 
//				+ detialInfo.getFiledNumber() 
//				+ "', 1, '" 
//				+ av1
//				+ "', '" 
//				+ av2
//				+ "', '"
//				+ con
//				+ "', 1, 0, 0, 0, 0);";
//			System.out.println(sql);
//			sb.append(sql).append("\n");
//		}
//		MsgBox.showDetailAndOK(this.control, "结果", sb.toString(), 1);
    }
}