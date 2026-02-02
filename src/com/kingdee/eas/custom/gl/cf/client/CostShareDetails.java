/**
 * output package name
 */
package com.kingdee.eas.custom.gl.cf.client;

import java.awt.event.*;
import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ui.face.IUIWindow;
import com.kingdee.bos.ui.face.UIException;
import com.kingdee.bos.ui.face.UIFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.bos.ctrl.kdf.table.IColumn;
import com.kingdee.bos.ctrl.kdf.table.IRow;
import com.kingdee.bos.ctrl.kdf.table.KDTDefaultCellEditor;
import com.kingdee.bos.ctrl.kdf.table.event.KDTMouseEvent;
import com.kingdee.bos.ctrl.kdf.table.event.KDTMouseListener;
import com.kingdee.bos.ctrl.kdf.table.util.KDTableUtil;
import com.kingdee.bos.ctrl.swing.KDCheckBox;
import com.kingdee.bos.ctrl.swing.KDDialog;
import com.kingdee.bos.dao.IObjectCollection;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.framework.DynamicObjectFactory;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.OprtState;
import com.kingdee.eas.common.client.UIFactoryName;
import com.kingdee.eas.custom.gl.cf.CostShareCollection;
import com.kingdee.eas.custom.gl.cf.CostShareFactory;
import com.kingdee.eas.custom.gl.cf.CostShareInfo;
import com.kingdee.eas.custom.gl.cf.LoanTypeEnum;
import com.kingdee.eas.custom.gl.cf.PaymentCAPEntryInfo;
import com.kingdee.eas.custom.gl.cf.YesOrNoEnum;
import com.kingdee.eas.framework.*;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.util.StringUtils;
import com.kingdee.util.enums.EnumUtils;

/**
 * output class name
 */
public class CostShareDetails extends AbstractCostShareDetails
{
    private static final Logger logger = CoreUIObject.getLogger(CostShareDetails.class);
    
    /**
     * output class constructor
     */
    public CostShareDetails() throws Exception
    {
        super();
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
    	// TODO Auto-generated method stub
    	super.onLoad();
    	addColumns();
    	initCompent();
    	loadData();
    }

	private void loadData() {
		// TODO Auto-generated method stub
		Map map = getUIContext();
		if (map == null || map.size() == 0) {
			MsgBox.showError("UIContext初始化出错，请联系管理员！");
			return;
		}
		if (map.get("billID") == null || map.get("id") == null || map.get("entryID") == null) {
			MsgBox.showError("UIContext获取参数单据ID，分录ID，源分录ID出错，请联系管理员！");
			return;
		}
		String billID = map.get("billID").toString();
		//分录ID
		String id = map.get("id").toString();
		String entryID = map.get("entryID").toString();
		
		genParentDetails(billID);
		genEntryDetails(id, entryID);
	}

	
	private void genEntryDetails(String entryID, String sourceEntryID){
		BOSObjectType bosType = BOSUuid.read(entryID).getType();
		IObjectCollection col = null;
		try {
			col = DynamicObjectFactory.getRemoteInstance().getCollection(
					bosType,
					"select expenseType, "
					+ "payObj \n" 
					+ "where id ='" 
					+ entryID + "'");
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		if (col == null || col.size() == 0) {
			MsgBox.showError("查询单据明细信息失败，请联系管理员！", entryID);
			return;
		}
		IObjectValue objectValue = col.getObject(0);
		if (objectValue == null) {
			MsgBox.showError("查询单据明细信息失败，请联系管理员！", entryID);
			return;
		}
//		String contractNum = objectValue.getString("contractNum");
//		kDTextField1.setText(contractNum);
		kDTextField11.setText(entryID);
		
		if (StringUtils.isEmpty(sourceEntryID)) {
			MsgBox.showError("查询分摊数据失败，请联系管理员！", sourceEntryID);
			return;
		}
		//查询分摊数据
		String oql = "select id, amortTotalCount, amortedCount, amortAmount, amortMonth where sourceBillId = '" 
			+ sourceEntryID + "' order by amortedCount asc";
		CostShareCollection csCol = null;
		try {
			csCol = CostShareFactory.getRemoteInstance().getCostShareCollection(oql);
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if (csCol == null || csCol.size() == 0){
			MsgBox.showInfo("暂无分摊数据");
			return;
		}
		for (int i = 0; i < csCol.size(); i++) {
			CostShareInfo costShareInfo = csCol.get(i);
			if (costShareInfo == null) {
				continue;
			}
			IRow row = this.kDTable1.addRow();
			row.getCell("id").setValue(costShareInfo.getId().toString());
			row.getCell("amortTotalCount").setValue(costShareInfo.getAmortTotalCount());
			row.getCell("amortedCount").setValue(costShareInfo.getAmortedCount());
			row.getCell("amortAmount").setValue(costShareInfo.getAmortAmount());
			row.getCell("amortMonth").setValue(costShareInfo.getAmortMonth());
			
			
			
		}
	}
	
	private void genParentDetails(String billID){
		BOSObjectType bosType = BOSUuid.read(billID).getType();
		IObjectCollection col = null;
		try {
			col = DynamicObjectFactory.getRemoteInstance().getCollection(
					bosType,
					"select contractNum, isSameIndustry, isPledge, isBail, bank.id, bank.name, "
					+ "loanType, periodDate, number \n" 
					+ "where id ='" 
					+ billID + "'");
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		if (col == null || col.size() == 0) {
			MsgBox.showError("查询单据主信息失败，请联系管理员！", billID);
			return;
		}
		IObjectValue objectValue = col.getObject(0);
		if (objectValue == null) {
			MsgBox.showError("查询单据主信息失败，请联系管理员！", billID);
			return;
		}
		String contractNum = objectValue.getString("contractNum");
		kDTextField1.setText(contractNum);
		String isSameIndustryStr = objectValue.getString("isSameIndustry");
		kDTextField2.setText(EnumUtils.getEnumByValue(YesOrNoEnum.class, isSameIndustryStr).getAlias());
		String isPledgeStr =  objectValue.getString("isPledge");
		kDTextField3.setText(EnumUtils.getEnumByValue(YesOrNoEnum.class, isPledgeStr).getAlias());
		String isBailStr =  objectValue.getString("isBail");
		kDTextField6.setText(EnumUtils.getEnumByValue(YesOrNoEnum.class, isBailStr).getAlias());
		
		IObjectValue bank = objectValue.getObjectValue("bank");
		kDTextField7.setText(bank.getString("name"));
		
		String loanTypeStr =  objectValue.getString("loanType");
		kDTextField8.setText(EnumUtils.getEnumByValue(LoanTypeEnum.class, loanTypeStr).getAlias());
		
		kDTextField9.setText(objectValue.getString("periodDate"));
		kDTextField10.setText(objectValue.getString("number"));
	}
	
	private void initCompent() {
		// TODO Auto-generated method stub
		this.kDTextField1.setEnabled(false);
		this.kDTextField2.setEnabled(false);
		this.kDTextField3.setEnabled(false);
		this.kDTextField6.setEnabled(false);
		this.kDTextField7.setEnabled(false);
		this.kDTextField8.setEnabled(false);
		this.kDTextField9.setEnabled(false);
		this.kDTextField10.setEnabled(false);
		this.kDTextField11.setEnabled(false);
		
		this.kDTable1.addKDTMouseListener(new KDTMouseListener() {
			public void tableClicked(KDTMouseEvent e) {
				// 单击
				if (e.getClickCount() == 1) {

				}
				// 双击
				else if (e.getClickCount() == 2) {
					// ...do something
					viewBill();
				}
			}
		});
	}
	private void viewBill() {
		// TODO Auto-generated method stub
		final int[] selectedRows = KDTableUtil.getSelectedRows(this.kDTable1);
		if (selectedRows.length != 1) {
			MsgBox.showInfo("请选择某条具体的记录行");
			SysUtil.abort();
		}
		int selerow = selectedRows[0];
		IRow row = this.kDTable1.getRow(selerow);
//		String entryID = row.getCell("ID").getValue()
//				.toString();
		Object billId = row.getCell("id").getValue();
		if (billId == null) {
			MsgBox.showInfo("选择的明细无分摊数据");
			SysUtil.abort();
		}
		Map uiContext = new HashMap();
		uiContext.put("ID", billId.toString());
		uiContext.put("Owner", this);
		IUIWindow window = null;
		try {
			window = UIFactory.createUIFactory(UIFactoryName.MODEL).create(
					"com.kingdee.eas.custom.gl.cf.client.CostShareEditUI", uiContext, null, OprtState.VIEW);
			if (window instanceof KDDialog) {
				((KDDialog) window).setResizable(true);
			}
		} catch (UIException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		if (window != null) {
			window.show();
		}
	}
	private void addColumns() {
		// TODO Auto-generated method stub
		this.kDTable1.removeRows();
		this.kDTable1.removeHeadRows();
		this.kDTable1.removeColumns();
		this.kDTable1.getStyleAttributes().setLocked(true);
		IColumn column = null;
		column = this.kDTable1.addColumn();
		column.setKey("id");
		column.setWidth(100);
		column.getStyleAttributes().setHided(true);
		column = this.kDTable1.addColumn();
		column.setKey("amortTotalCount");
		column.setWidth(100);
		column = this.kDTable1.addColumn();
		column.setKey("amortedCount");
		column.setWidth(100);
		column = this.kDTable1.addColumn();
		column.setKey("amortAmount");
		column.setWidth(200);
		
		column = this.kDTable1.addColumn();
		column.setKey("amortMonth");
		column.setWidth(80);


		this.kDTable1.addHeadRow();
		IRow headRow1 = this.kDTable1.getHeadRow(0);
		headRow1.getCell("id").setValue("ID");
		headRow1.getCell("amortTotalCount").setValue("总摊销期数");
		headRow1.getCell("amortedCount").setValue("当前摊销期数");
		headRow1.getCell("amortAmount").setValue("摊销金额");
		headRow1.getCell("amortMonth").setValue("摊销月份");
	}
	
}