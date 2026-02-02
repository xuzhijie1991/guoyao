/**
 * output package name
 */
package com.kingdee.eas.custom.gl.cf.basedata.client;

import java.awt.event.*;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.metadata.IMetaDataLoader;
import com.kingdee.bos.metadata.MetaDataLoaderFactory;
import com.kingdee.bos.metadata.entity.EntityObjectInfo;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ui.face.IUIWindow;
import com.kingdee.bos.ui.face.ItemAction;
import com.kingdee.bos.ui.face.UIException;
import com.kingdee.bos.ui.face.UIFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.query.SQLExecutorFactory;
import com.kingdee.eas.common.client.OprtState;
import com.kingdee.eas.common.client.UIFactoryName;
import com.kingdee.eas.custom.commonutil.utils.ClientUtils;
import com.kingdee.eas.custom.gl.cf.basedata.EleasingCodeBizPksEntryCollection;
import com.kingdee.eas.custom.gl.cf.basedata.EleasingCodeBizPksEntryInfo;
import com.kingdee.eas.framework.*;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.bos.ctrl.kdf.table.IColumn;
import com.kingdee.bos.ctrl.kdf.table.IRow;
import com.kingdee.bos.ctrl.kdf.table.KDTable;
import com.kingdee.bos.ctrl.kdf.table.event.KDTMouseEvent;
import com.kingdee.bos.ctrl.kdf.table.event.KDTMouseListener;
import com.kingdee.bos.ctrl.kdf.table.util.KDTableUtil;
import com.kingdee.bos.ctrl.swing.KDDialog;

/**
 * output class name
 */
public class EleasingCodeBizPksEditUI extends AbstractEleasingCodeBizPksEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(EleasingCodeBizPksEditUI.class);
    
    /**
     * output class constructor
     */
    public EleasingCodeBizPksEditUI() throws Exception
    {
        super();
    }
    /**
     * output loadFields method
     */
    public void loadFields()
    {
        super.loadFields();
    }
    @Override
    public void onLoad() throws Exception {
    	// TODO Auto-generated method stub
    	super.onLoad();
    	initCompent();
    	drawTable();
    	queryData();
    }
    private void initCompent() {
		// TODO Auto-generated method stub
    	ItemAction[] actionBtns = new ItemAction[] { this.actionAddNew,
				this.actionEdit, this.actionCopy, this.actionRemove, 
				this.actionCreateTo, this.actionTraceUp, this.actionTraceDown,
				this.actionWorkFlowG, this.actionAuditResult, this.actionSave,
				this.actionSubmit, this.actionCreateFrom, this.actionAttachment,
				this.actionMultiapprove, this.actionNextPerson, this.actionWorkflowList};
		ClientUtils.removeBtn(actionBtns);
		
//    	this.actionAddNew.setVisible(false);
//		this.actionAddNew.setEnabled(false);
//		this.actionEdit.setVisible(false);
//		this.actionEdit.setEnabled(false);
//        this.actionRemove.setVisible(false);
//        this.actionRemove.setEnabled(false);
//        this.actionCopy.setVisible(false);
//        this.actionCopy.setEnabled(false);
        this.actionToolBarCustom.setVisible(false);
        this.menuFile.remove(menuItemSave);
        this.menuEdit.setVisible(false);
        this.menuWorkflow.setVisible(false);
        this.menuBiz.setVisible(false);
        this.menuFile.setVisible(false);
//        this.actionSave.setVisible(false);
//        this.actionSubmit.setVisible(false);
        
        this.kdtEntrys.addKDTMouseListener(new KDTMouseListener() {
			public void tableClicked(KDTMouseEvent e) {
				// 单击
				if (e.getClickCount() == 1) {
//					oneClick();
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
		final int[] selectedRows = KDTableUtil.getSelectedRows(this.kdtEntrys);
		if (selectedRows.length != 1) {
			MsgBox.showInfo("请选择某条具体的记录行");
			abort();
		}
		int selerow = selectedRows[0];
		String billId = this.kdtEntrys.getRow(selerow).getCell("bizPk").getValue()
				.toString();
		
		BOSUuid uuid = BOSUuid.read(billId);
		BOSObjectType objectType = uuid.getType();
		IMetaDataLoader remoteMetaDataLoader = MetaDataLoaderFactory.getRemoteMetaDataLoader();
		EntityObjectInfo entity = remoteMetaDataLoader.getEntity(objectType);
		String realName = entity.getRealName();
		//表名 entity.getTable().getAlias();
		//实体名字 entity.getAlias()
		Map uiContext = new HashMap();
		uiContext.put("ID", billId);
		uiContext.put("Owner", this);
		IUIWindow window = null;
		try {
			window = UIFactory.createUIFactory(UIFactoryName.MODEL).create(
					"com.kingdee.eas.custom.gl.cf.client." + realName
							+ "EditUI", uiContext, null, OprtState.VIEW);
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
    
	private void queryData() {
		// TODO Auto-generated method stub
		EleasingCodeBizPksEntryCollection entrys = this.editData.getEntrys();
		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < entrys.size(); i++) {
			EleasingCodeBizPksEntryInfo entryInfo = entrys.get(i);
			String bizPk = entryInfo.getBizPk();
			sb.append("'").append(bizPk).append("'");
			if (i != entrys.size() - 1) {
				//非最后一个
				sb.append(",");
			}
		}
		String sql = "/*dialect*/select * from cv_zc_acrVoucher where FID in (" + sb.toString() + ")";
		IRowSet rs = null;
		try {
			 rs = SQLExecutorFactory.getRemoteInstance(sql ).executeSQL();
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if (rs != null) {
			try {
				while (rs.next()) {
					IRow row = this.kdtEntrys.addRow();
					row.getCell("bizPk").setValue(rs.getString("fid"));
					row.getCell("billType").setValue(rs.getString("BILLTYPE"));
					row.getCell("number").setValue(rs.getString("number"));
					row.getCell("contractNum").setValue(rs.getString("contractNum"));
					
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	
	private void drawTable() {
		// TODO Auto-generated method stub
    	this.kdtEntrys.getStyleAttributes().setLocked(true);
    	this.kdtEntrys.removeRows();
		IColumn column = null;
		column = this.kdtEntrys.getColumn("bizPk");
		column.setWidth(200);
		column = this.kdtEntrys.addColumn();
		column.setKey("number");
		column.setWidth(200);
		column = this.kdtEntrys.addColumn();
		column.setKey("billType");
		column.setWidth(100);
		column = this.kdtEntrys.addColumn();
		column.setKey("contractNum");
		column.setWidth(250);
		IRow headRow1 = this.kdtEntrys.getHeadRow(0);
		headRow1.getCell("number").setValue("单据编号");
		headRow1.getCell("billType").setValue("单据类型");
		headRow1.getCell("contractNum").setValue("业务合同编号");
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
        return com.kingdee.eas.custom.gl.cf.basedata.EleasingCodeBizPksFactory.getRemoteInstance();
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
        com.kingdee.eas.custom.gl.cf.basedata.EleasingCodeBizPksInfo objectValue = new com.kingdee.eas.custom.gl.cf.basedata.EleasingCodeBizPksInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));
		
        return objectValue;
    }

}