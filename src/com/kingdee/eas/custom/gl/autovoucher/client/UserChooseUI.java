/**
 * output package name
 */
package com.kingdee.eas.custom.gl.autovoucher.client;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.apache.log4j.Logger;

import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.ctrl.kdf.table.ICell;
import com.kingdee.bos.ctrl.kdf.table.IColumn;
import com.kingdee.bos.ctrl.kdf.table.IRow;
import com.kingdee.bos.ctrl.kdf.table.KDTSelectBlock;
import com.kingdee.bos.ctrl.kdf.table.KDTable;
import com.kingdee.bos.ctrl.kdf.table.util.KDTableUtil;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.eas.base.permission.UserInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.autovoucher.AutoSubmitVoucherFacadeFactory;
import com.kingdee.eas.custom.gl.autovoucher.CreatorAutoSumitConfigCollection;
import com.kingdee.eas.custom.gl.autovoucher.CreatorAutoSumitConfigFactory;
import com.kingdee.eas.custom.gl.autovoucher.CreatorAutoSumitConfigInfo;
import com.kingdee.eas.custom.gl.autovoucher.ICreatorAutoSumitConfig;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.util.StringUtils;

/**
 * output class name
 */
public class UserChooseUI extends AbstractUserChooseUI
{
    private static final Logger logger = CoreUIObject.getLogger(UserChooseUI.class);
    private Map<String, UserInfo> creatorMap = new HashMap<String, UserInfo>();
    /**
     * output class constructor
     */
    public UserChooseUI() throws Exception
    {
        super();
        initParams();
    }

    private void initParams() {
    	ICreatorAutoSumitConfig instance = null;
		// TODO Auto-generated method stub
		try {
			instance = CreatorAutoSumitConfigFactory.getRemoteInstance();
			CreatorAutoSumitConfigCollection col = instance.getCreatorAutoSumitConfigCollection("select id, voucherUser.id, voucherUser.name");
			for (int i = 0; i < col.size(); i++) {
				CreatorAutoSumitConfigInfo info = col.get(i);
				creatorMap.put(info.getId().toString(), info.getVoucherUser());
			}
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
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

	private void initCompent() {
		// TODO Auto-generated method stub
		btnConfirm.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				confirm();
			}

		});
		btnUp.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				up();
			}

		});
		btnDown.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				down();
			}

		});
		
		
	}
	private void swapRow(boolean isUp){
		KDTable table = this.kDTable1;
		int rowCount = table.getRowCount();
		if (rowCount == 1) {
			MsgBox.showInfo("当前就一条数据，无需调整");
			return;
		}
    	int[] selectedRows = KDTableUtil.getSelectedRows(table);
		if (selectedRows.length != 1) {
			MsgBox.showInfo("请选择某条具体的记录行，有且只有一条");
			return;
		}
		int selectRow = selectedRows[0];
		IRow rowSrc = table.getRow(selectRow);
		int index = rowSrc.getRowIndex();
		ICell cellName = rowSrc.getCell("userName");
		if ((isUp && index == 0) || (!isUp && index == rowCount - 1)) {
			return;
		}
		int indexDest = isUp ? selectRow - 1 : selectRow + 1;
		IRow rowDest = table.getRow(indexDest);
		String idTemp = rowDest.getCell("id").getValue().toString();
		String userIdTemp = rowDest.getCell("userId").getValue().toString();
		String userNameTemp = rowDest.getCell("userName").getValue().toString();
		
		rowDest.getCell("id").setValue(rowSrc.getCell("id").getValue());
		rowDest.getCell("userId").setValue(rowSrc.getCell("userId").getValue());
		rowDest.getCell("userName").setValue(rowSrc.getCell("userName").getValue());
		
		rowSrc.getCell("id").setValue(idTemp);
		rowSrc.getCell("userId").setValue(userIdTemp);
		rowSrc.getCell("userName").setValue(userNameTemp);
		
		
		KDTSelectBlock block = new KDTSelectBlock();
		block.setTop(indexDest);
		block.setBottom(indexDest);
		block.setLeft(0);
		block.setRight(table.getColumnCount());
		block.setTable(table);
		table.getSelectManager().select(block, true);
	}
	private void up() {
		// TODO Auto-generated method stub
		swapRow(true);
		
	}
	private void down() {
		// TODO Auto-generated method stub
		swapRow(false);
	}
	private void confirm() {
		// TODO Auto-generated method stub
		 KDTable table = this.kDTable1;
		 int rowCount = table.getRowCount();
		 Set<String> configSet = new HashSet<String>();
		 String[] userId = new String[rowCount];
		 for (int i = 0; i < rowCount; i++) {
			 IRow row = table.getRow(i);
			 userId[i] = row.getCell("userId").getValue().toString();
			 configSet.add(row.getCell("id").getValue().toString());
		 }
		 try {
			AutoSubmitVoucherFacadeFactory.getRemoteInstance().setSort(JSONObject.toJSONString(userId));
			AutoSubmitVoucherFacadeFactory.getRemoteInstance().threadExec(configSet);
			MsgBox.showInfo("启动成功");
			getUIWindow().close();
		} catch (EASBizException e) {
			MsgBox.showError("操作失败！" + e.getMessage());
			return;
		} catch (BOSException e) {
			MsgBox.showError("操作失败！" + e.getMessage());
			return;
		}
//		 MsgBox.showInfo(JSONObject.toJSONString(userId));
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
		column.getStyleAttributes().setHided(true);
		column = this.kDTable1.addColumn();
		column.setKey("userId");
		column.getStyleAttributes().setHided(true);
		column = this.kDTable1.addColumn();
		column.setKey("userName");
		column.setWidth(100);


		this.kDTable1.addHeadRow();
		IRow headRow1 = this.kDTable1.getHeadRow(0);
		headRow1.getCell("id").setValue("ID");
		headRow1.getCell("userId").setValue("userId");
		headRow1.getCell("userName").setValue("制单人");
	}

	private void loadData() {
		// TODO Auto-generated method stub
		Map map = getUIContext();
		if (map == null || map.size() == 0) {
			MsgBox.showError("UIContext初始化出错，请联系管理员！");
			return;
		}
		if (map.get("IDs") == null) {
			MsgBox.showError("UIContext获取参数IDs出错，请联系管理员！");
			return;
		}
		String[] IDs = (String[]) map.get("IDs");
		
		drowTable(IDs);
	}
	
	private void drowTable(String[] IDs) {
		// TODO Auto-generated method stub
		if (IDs == null) {
			return;
		}
		if (creatorMap == null || creatorMap.size() == 0) {
			MsgBox.showError("未查询到凭证制单人配置信息");
			return;
		}
		for (int i = 0; i < IDs.length; i++) {
			String id = IDs[i];
			if (StringUtils.isEmpty(id)) {
				continue;
			}
			IRow row = this.kDTable1.addRow();
			row.getCell("id").setValue(id);
			row.getCell("userId").setValue(this.creatorMap.get(id).getId().toString());
			row.getCell("userName").setValue(this.creatorMap.get(id).getName());
		}
	}
}