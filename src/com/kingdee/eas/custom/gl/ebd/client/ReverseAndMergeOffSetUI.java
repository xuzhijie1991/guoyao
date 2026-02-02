/**
 * output package name
 */
package com.kingdee.eas.custom.gl.ebd.client;

import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

import org.apache.log4j.Logger;

import com.kingdee.bos.ctrl.kdf.table.IRow;
import com.kingdee.bos.ctrl.kdf.table.KDTable;
import com.kingdee.bos.ctrl.kdf.table.util.KDTableUtil;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.eas.base.core.SqlResult;
import com.kingdee.eas.base.forewarn.YesOrNo;
import com.kingdee.eas.custom.commonutil.facade.DBUtilsFacadeFactory;
import com.kingdee.eas.fi.gl.client.VoucherListUI;
import com.kingdee.eas.fm.common.FMIsqlFacadeFactory;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.StringUtils;

/**
 * output class name
 */
public class ReverseAndMergeOffSetUI extends AbstractReverseAndMergeOffSetUI
{
    private static final Logger logger = CoreUIObject.getLogger(ReverseAndMergeOffSetUI.class);
    
	
	private int cycle_index = 0;
	
	final private int CYCLE_COUNT = 10000;
    
    /**
     * output class constructor
     */
    public ReverseAndMergeOffSetUI() throws Exception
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
    	super.onLoad();
    	String flagTitle = (String)getUIContext().get("flagTitle");
		lblTitle.setBoundLabelText(flagTitle);
		setUITitle(flagTitle);
    }

    @Override
    public void actionOk_actionPerformed(ActionEvent e) throws Exception {
    	super.actionOk_actionPerformed(e);
    	String flagTitle = (String)getUIContext().get("flagTitle");

		Object object = this.getUIContext().get("Owner");
    	//确定需要更新的数据字段
    	String updateField = "";
    	if ("预提冲销".equals(flagTitle)){
    		updateField = "IsReverse";
    	}else if ("合并抵消".equals(flagTitle)) {
    		updateField = "IsMergeOffSet";
    	}
    	String updateValue = "10";
    	if (kDComboBox1.getSelectedIndex() == 1) {
    		updateValue = "null";
    	}
    	//通过前台获取的分录ID进行操作业务操作
    	ArrayList idList = (ArrayList)getUIContext().get("idList");
    	ArrayList billIdList = (ArrayList)getUIContext().get("billIdList");
    	
//    	EntityViewInfo entityViewInfo = new EntityViewInfo();
    	FilterInfo filterInfo = new FilterInfo();
    	filterInfo.getFilterItems().add(new FilterItemInfo("FID",new HashSet(idList),CompareType.INCLUDE));
    	FilterInfo filterInfo1 = new FilterInfo();
    	filterInfo1.getFilterItems().add(new FilterItemInfo("fbillid",new HashSet(billIdList),CompareType.INCLUDE));
    	
    	//TODO 应后台进行分批处理
    	String updateSql = "update T_gl_voucherEntry set CF"+updateField+" = "+updateValue+" where "+filterInfo.toSql();
    	DBUtilsFacadeFactory.getRemoteInstance().executeSqlVoid(updateSql);
//    	FMIsqlFacadeFactory.getRemoteInstance().executeSql(updateSql);

    	//知道查什么么？我也不知道查什么
    	String groupSql = "/*dialect*/select max(cf" + updateField + ") res , fbillid from T_GL_VOUCHERENTRY \n" +
    	"where "+filterInfo1.toSql() + " \n"+
    	"group by fbillid";
    	IRowSet rowSet = DBUtilsFacadeFactory.getRemoteInstance().executeQuery(groupSql);
    	Map<String, String> billResult = new HashMap<String, String>();
    	while (rowSet.next()) {
    		 String result = rowSet.getString("res");
    		 String billid = rowSet.getString("fbillid");
    		 billResult.put(billid, result);
    		 String updateBillSql = "update T_gl_voucher set CF" + updateField 
    		 	+ " = " + result + " where fid = '" + billid + "'";
    		 DBUtilsFacadeFactory.getRemoteInstance().executeSqlVoid(updateBillSql);
    		 
    	}
//    	uiWindow.close();
    	//TODO 关闭窗口前刷新父窗体

//    	destroyWindow(e);
    	MsgBox.showInfo("操作成功");
    	uiWindow.close();
    	refreshTableFront(updateField, updateValue, billResult);
    }
    
    private void refreshTableFront(String updateField, String updateValue, Map<String, String> map) {
		// TODO Auto-generated method stub
    	String billField = updateField + "Head";
    	VoucherListUI oUI = (VoucherListUI) this.getUIContext().get("Owner");
    	KDTable kdTable = oUI.getMainTable();
    	int[] rowIndexArr = KDTableUtil.getSelectedRows(kdTable);
  	  for (int i = 0; i < rowIndexArr.length; i++) {
  		  int rowIndex = rowIndexArr[i];
  		String billId = kdTable.getCell(rowIndex, "id").getValue().toString();
  		 int rowFirstNum = getFirstRowNum(kdTable, rowIndex, billId);
  		kdTable.getCell(rowFirstNum, billField).setValue(getYesOrNoAlias(map.get(billId)));
  		kdTable.getCell(rowIndex, updateField).setValue(getYesOrNoAlias(updateValue));
  	  }
	}
    private int getFirstRowNum(KDTable kdTable, int rowNum, String id){
		 cycle_index++;
		 if (cycle_index >= this.CYCLE_COUNT) {
			 MsgBox.showDetailAndOK(this, "标记出错", "循环次数过多，已强制停止运行", 5);
			 SysUtil.abort();
		 }
	    	//如果是第一行直接返回
	    	if (rowNum == 0) { return rowNum;} 
	    	int newRowIndex = rowNum - 1;
	    	String billId = kdTable.getCell(newRowIndex, "id").getValue().toString();
	    	if (id.equals(billId)) {
	    		return getFirstRowNum(kdTable, newRowIndex, id);
	    	} else {
	    		return rowNum;
	    	}
	    }
    private String getYesOrNoAlias(String value){
    	if ("null".equals(value) || StringUtils.isEmpty(value)) {
      		return null;
      	  } else {
      		return YesOrNo.getEnum(Integer.valueOf(value)).getAlias();
      	  }
    }

	@Override
    public void actionCancle_actionPerformed(ActionEvent e) throws Exception {
    	super.actionCancle_actionPerformed(e);
    	uiWindow.close();
    }
    
    public boolean destroyWindow(ActionEvent event){
    	VoucherListUI oUI = (VoucherListUI) this.getUIContext().get("Owner");
  	  
  	  KDTable kdTable = oUI.getMainTable();
    	  int rowIndex = KDTableUtil.getSelectedRows(kdTable)[0];
    	  
    	  try {
       	   oUI.actionRefresh_actionPerformed(event);
       	  } catch (Exception e) {
       	   e.printStackTrace();
       	  }
    	  kdTable.getSelectManager().select(rowIndex, 20);
    	  kdTable.getLayoutManager().scrollToShow(rowIndex + 20, 20);
    	  return super.destroyWindow();
    	 }
    

}