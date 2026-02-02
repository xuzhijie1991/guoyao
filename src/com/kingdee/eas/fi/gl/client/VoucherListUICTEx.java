package com.kingdee.eas.fi.gl.client;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.ctrl.kdf.table.IColumn;
import com.kingdee.bos.ctrl.kdf.table.KDTable;
import com.kingdee.bos.ctrl.kdf.table.event.KDTDataRequestEvent;
import com.kingdee.bos.ctrl.kdf.table.util.KDTableUtil;
import com.kingdee.bos.ctrl.swing.KDWorkButton;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.sql.KSqlUtil;
import com.kingdee.bos.ui.face.IUIWindow;
import com.kingdee.bos.ui.face.UIException;
import com.kingdee.bos.ui.face.UIFactory;
import com.kingdee.eas.base.permission.IPermission;
import com.kingdee.eas.base.permission.PermissionFactory;
import com.kingdee.eas.basedata.org.CtrlUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.OprtState;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.common.client.UIFactoryName;
import com.kingdee.eas.custom.gl.ebd.basedata.ReverseAndMergePeriodCollection;
import com.kingdee.eas.custom.gl.ebd.basedata.ReverseAndMergePeriodFactory;
import com.kingdee.eas.custom.gl.ebd.client.ReverseAndMergeOffSetUI;
import com.kingdee.eas.fi.gl.VoucherCollection;
import com.kingdee.eas.fi.gl.VoucherFactory;
import com.kingdee.eas.fi.gl.VoucherInfo;
import com.kingdee.eas.framework.client.IIDList;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.MsgBox;

public class VoucherListUICTEx extends VoucherListUI {


	private KDWorkButton btnSetIsReverse;
	private KDWorkButton btnSetIsMergeOffSet;

	/**
	 * 生产的数据中心编码
	 */
	private String prodDC = "GY001";
//	private String prodDC = "DB_001_100";
	
	public VoucherListUICTEx() throws Exception {
		jbInit();
	}

	@Override
	public void onLoad() throws Exception {
		super.onLoad();
		
	}
	
	
	
	/**
	 * 添加 预提冲销、合并抵消按钮
	 */
	private void jbInit(){
		this.btnSetIsReverse = new KDWorkButton();
		btnSetIsReverse.setName("btnSetIsReverse");
		btnSetIsReverse.setText("预提冲销");
		btnSetIsReverse.setToolTipText("预提冲销");
		btnSetIsReverse.addActionListener(new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent e) {
				setCustomFlag("预提冲销");
			}
		});
		this.btnSetIsMergeOffSet = new KDWorkButton();
		btnSetIsMergeOffSet.setName("btnSetIsMergeOffSet");
		btnSetIsMergeOffSet.setText("合并抵消");
		btnSetIsMergeOffSet.setToolTipText("合并抵消");
		btnSetIsMergeOffSet.addActionListener(new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent e) {
				//TODO 权限验证
				setCustomFlag("合并抵消");
			}
		});
	}

	@Override
	public void actionQuery_actionPerformed(ActionEvent evt) throws Exception {
		// TODO Auto-generated method stub
		super.actionQuery_actionPerformed(evt);
	}
	
	
	@Override
	protected void execQuery() {
		// TODO Auto-generated method stub
		super.execQuery();
		String mainQuery = getMainQueryPK().getFullName();
		boolean isVisible = true;
		if ("com.kingdee.eas.fi.gl.app.VoucherShowHeadQuery".equals(mainQuery)) {
			isVisible = false;
		}
		btnSetIsReverse.setVisible(isVisible);
		btnSetIsMergeOffSet.setVisible(isVisible);
		IColumn column1 = this.tblMain.getColumn("IsReverse");
		IColumn column2 = this.tblMain.getColumn("IsMergeOffSet");
		if (column1 != null && column2 != null) {
			column1.getStyleAttributes().setHided(!isVisible);
			column2.getStyleAttributes().setHided(!isVisible);
		}
		
		String dcNum = SysContext.getSysContext().getDCNumber();
		if (!prodDC.equals(dcNum)) {
			if (column1 != null && column2 != null) {
				column1.getStyleAttributes().setHided(true);
				column2.getStyleAttributes().setHided(true);
			}
		}
		
		
		
	}
	
	@Override
	public void initUIToolBarLayout() {
		super.initUIToolBarLayout();
		String dcNum = SysContext.getSysContext().getDCNumber();
		if (prodDC.equals(dcNum)) {
			this.toolBar.add(btnSetIsReverse);
			this.toolBar.add(btnSetIsMergeOffSet);
		}
	}
	
	
	 
	private void setCustomFlag(String flagTitle){
		String permissionStr = "预提冲销".equals(flagTitle) ? "reverseAndMergePeriod_reverse" : "reverseAndMergePeriod_merge";
		if (!isHasPer(permissionStr)) {
			MsgBox.showDetailAndOK(this, flagTitle+"标记出错", "无操作权限，请联系管理员添加对应的权限后再操作！", 5);
			return;
		}
		//校验是否选中行
		checkSelected();
		try {
			//获取选中的分录行，判断是否允许进行标记操作
			ArrayList selectedIdValues = getSelectedIdValues();
	    	EntityViewInfo entityViewInfo = new EntityViewInfo();
	    	FilterInfo filterInfo = new FilterInfo();
	    	filterInfo.getFilterItems().add(new FilterItemInfo("id",new HashSet(selectedIdValues),CompareType.INCLUDE));
	    	int dealPeriod = getReverseAndMergePeriod();
	    	filterInfo.getFilterItems().add(new FilterItemInfo("period.number",dealPeriod,CompareType.LESS));
	    	entityViewInfo.setFilter(filterInfo);
	    	SelectorItemCollection selectors = new SelectorItemCollection();
	    	selectors.add(new SelectorItemInfo("number"));
	    	selectors.add(new SelectorItemInfo("voucherType.name"));
	    	selectors.add(new SelectorItemInfo("period.number"));
	    	entityViewInfo.setSelector(selectors);
	    	VoucherCollection voucherCollection = VoucherFactory.getRemoteInstance().getVoucherCollection(entityViewInfo);
	    	StringBuffer errorMessage = new StringBuffer();
	    	VoucherInfo voucherInfo = null;
	    	if (voucherCollection.size() > 0) {
	    		for (int i = 0; i < voucherCollection.size(); i++) {
	    			voucherInfo = voucherCollection.get(i);
		    		errorMessage.append("所选凭证："+voucherInfo.getVoucherType().getName()+voucherInfo.getNumber()+"所属会计期间："+voucherInfo.getPeriod().getNumber()+
		    				"早于'预提冲销/合并抵消'可操作的最早会计期间："+dealPeriod+"，请联系管理员调整维护标后再操作！\n");
				}
	    		MsgBox.showDetailAndOK(this, flagTitle+"标记出错", errorMessage.toString(), 5);
	    		return;
	    	}
			//获取页面分录ID信息 需使用DEP在凭证查询分录
			ArrayList selectIDlist = getSelectedFieldValues("entryid");
			ArrayList selectBillIDlist = getSelectedFieldValues("id");
			Map map = new HashMap();
			map.put("idList", selectIDlist);
			map.put("billIdList", selectBillIDlist);
			map.put("flagTitle", flagTitle);
			map.put("Owner", this);
			IUIWindow uiWindow = UIFactory.createUIFactory(
						UIFactoryName.NEWWIN).create(com.kingdee.eas.custom.gl.ebd.client.ReverseAndMergeOffSetUI.class.getName(),
								map, null, OprtState.VIEW);
			uiWindow.show();
		} catch (Exception e) {
			e.printStackTrace();
			MsgBox.showDetailAndOK(this, flagTitle+"标记出错", e.getMessage(), 5);
		}
	}
	
	
	/**
	 * @return
	 * @throws BOSException
	 * 获取操作管理单元的最早会计期间
	 */
	private int getReverseAndMergePeriod() throws BOSException{
		CtrlUnitInfo currentCtrlUnit = SysContext.getSysContext().getCurrentCtrlUnit();
    	ReverseAndMergePeriodCollection reverseAndMergePeriodCollection = ReverseAndMergePeriodFactory.getRemoteInstance().getReverseAndMergePeriodCollection("select period.number where cu.id = '"+currentCtrlUnit.getId()+"' ");
    	if (reverseAndMergePeriodCollection.size() > 0) {
    		return reverseAndMergePeriodCollection.get(0).getPeriod().getNumber();
    	}else{
    		return 0;
    	}
	}
	
	private boolean isHasPer(String itemStr) {
		String userId = SysContext.getSysContext().getCurrentUserInfo().getId()
				.toString();
		String orgId = SysContext.getSysContext().getCurrentOrgUnit().getId()
				.toString();
		try {
			IPermission permission = PermissionFactory.getRemoteInstance();
			return permission.hasFunctionPermission(new ObjectUuidPK(userId),
					new ObjectUuidPK(orgId), itemStr);
		} catch (EASBizException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}
}
