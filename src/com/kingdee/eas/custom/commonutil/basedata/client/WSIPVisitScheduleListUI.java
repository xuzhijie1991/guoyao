/**
 * output package name
 */
package com.kingdee.eas.custom.commonutil.basedata.client;

import java.awt.event.*;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.metadata.data.SortType;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.SorterItemInfo;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ui.face.ItemAction;
import com.kingdee.bos.ctrl.kdf.table.ICell;
import com.kingdee.bos.ctrl.kdf.table.KDTSelectBlock;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.commonutil.basedata.CommonLogFactory;
import com.kingdee.eas.custom.commonutil.basedata.ICommonLog;
import com.kingdee.eas.custom.commonutil.basedata.IWSIPVisitSchedule;
import com.kingdee.eas.custom.commonutil.basedata.WSIPVisitScheduleFactory;
import com.kingdee.eas.custom.commonutil.utils.ClientUtils;
import com.kingdee.eas.framework.*;
import com.kingdee.eas.util.client.MsgBox;

/**
 * output class name
 */
public class WSIPVisitScheduleListUI extends AbstractWSIPVisitScheduleListUI {
	private static final Logger logger = CoreUIObject
			.getLogger(WSIPVisitScheduleListUI.class);

	/**
	 * output class constructor
	 */
	public WSIPVisitScheduleListUI() throws Exception {
		super();
	}

	@Override
	public void onLoad() throws Exception {
		// TODO Auto-generated method stub
		super.onLoad();
		tblMain.getColumn("number").setWidth(200);
		tblMain.getColumn("bizDate").setWidth(200);
		tblMain.getColumn("interfaceName").setWidth(400);
		tblMain.getColumn("clientIP").setWidth(200);

		// tblMain.getColumn("simpleName").getStyleAttributes().setHided(true);
		//tblMain.getColumn("lastUpdateTime").getStyleAttributes().setHided(true
		// );
		// tblMain.getColumn("simpleName").getStyleAttributes().setHided(true);
		//tblMain.getColumn("lastUpdateTime").getStyleAttributes().setHided(true
		// );
		tblMain.getColumn("auditor.name").getStyleAttributes().setHided(true);
		//tblMain.getColumn("lastUpdateUser.name").getStyleAttributes().setHided
		// (
		// true);
		tblMain.getColumn("bizDate").getStyleAttributes().setNumberFormat(
				"yyyy-MM-dd HH:mm:ss");
		
		ItemAction[] actionBtns = new ItemAction[] { this.actionAuditResult,
				this.actionAddNew, this.actionEdit, this.actionRemove,
				this.actionCreateTo, this.actionWorkFlowG, this.actionAuditResult,
				this.actionTraceUp, this.actionTraceDown, this.actionAttachment };
		ClientUtils.removeBtn(actionBtns);
		tblMain.addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				// TODO Auto-generated method stub
				int code = e.getKeyCode();
				if (e.isShiftDown() && e.isControlDown() && e.isAltDown()
						&& code == 68) {
					int size = tblMain.getSelectManager().size();
					if (size > 0) {
						ICell cellstr;
						Object strObj = null;
						KDTSelectBlock block = null;
						int result = MsgBox.showConfirm2("是否删除所选中的数据？");
						if (result == 0) {
							for (int i = 0; i < size; i++) {
								block = tblMain.getSelectManager().get(i);
								for (int j = block.getTop(); j <= block
										.getBottom(); j++) {
									cellstr = tblMain.getRow(j).getCell("id");
									strObj = cellstr.getValue();
									try {
										WSIPVisitScheduleFactory
												.getRemoteInstance().delete(
														new ObjectUuidPK(strObj
																.toString()));
									} catch (EASBizException e1) {
										// TODO Auto-generated catch block
										e1.printStackTrace();
									} catch (BOSException e1) {
										// TODO Auto-generated catch block
										e1.printStackTrace();
									}
								}
							}

						}
					}
					tblMain.refresh();
				}
			}
		});
	}

	/**
	 * output storeFields method
	 */
	public void storeFields() {
		super.storeFields();
	}

	/**
	 * output tblMain_tableClicked method
	 */
	protected void tblMain_tableClicked(
			com.kingdee.bos.ctrl.kdf.table.event.KDTMouseEvent e)
			throws Exception {
		super.tblMain_tableClicked(e);
	}

	/**
	 * output tblMain_tableSelectChanged method
	 */
	protected void tblMain_tableSelectChanged(
			com.kingdee.bos.ctrl.kdf.table.event.KDTSelectEvent e)
			throws Exception {
		super.tblMain_tableSelectChanged(e);
	}

	/**
	 * output getBizInterface method
	 */
	protected com.kingdee.eas.framework.ICoreBase getBizInterface()
			throws Exception {
		return com.kingdee.eas.custom.commonutil.basedata.WSIPVisitScheduleFactory
				.getRemoteInstance();
	}

	/**
	 * output createNewData method
	 */
	protected com.kingdee.bos.dao.IObjectValue createNewData() {
		com.kingdee.eas.custom.commonutil.basedata.WSIPVisitScheduleInfo objectValue = new com.kingdee.eas.custom.commonutil.basedata.WSIPVisitScheduleInfo();

		return objectValue;
	}
	 @Override
	    protected void beforeExcutQuery(EntityViewInfo arg0) {
	    	// TODO Auto-generated method stub
	    	SorterItemInfo sorter = new SorterItemInfo("createTime");
	    	sorter.setSortType(SortType.DESCEND);
	    	arg0.getSorter().add(sorter);
	    	super.beforeExcutQuery(arg0);
	    }
}