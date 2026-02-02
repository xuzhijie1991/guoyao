/**
 * output package name
 */
package com.kingdee.eas.custom.gl.autovoucher.client;

import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import javax.swing.JLabel;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.ctrl.kdf.table.KDTable;
import com.kingdee.bos.ctrl.kdf.table.util.KDTableUtil;
import com.kingdee.bos.ctrl.swing.KDDialog;
import com.kingdee.bos.ctrl.swing.KDWorkButton;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ui.face.IUIWindow;
import com.kingdee.bos.ui.face.UIException;
import com.kingdee.bos.ui.face.UIFactory;
import com.kingdee.eas.base.multiapprove.SqlFacadeFactory;
import com.kingdee.eas.base.permission.client.longtime.ILongTimeTask;
import com.kingdee.eas.base.permission.client.longtime.LongTimeDialog;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.OprtState;
import com.kingdee.eas.common.client.UIFactoryName;
import com.kingdee.eas.custom.gl.autovoucher.AutoSubmitVoucherFacadeFactory;
import com.kingdee.eas.custom.gl.autovoucher.util.AVCommonUtils;
import com.kingdee.eas.fm.common.FMIsqlFacadeFactory;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.jdbc.rowset.IRowSet;

/**
 * output class name
 */
public class CreatorAutoSumitConfigListUI extends AbstractCreatorAutoSumitConfigListUI
{
	private KDWorkButton btnCheckRunning = new KDWorkButton();
	private KDWorkButton btnRunning = new KDWorkButton();
	private KDWorkButton btnDisable = new KDWorkButton();
	private KDWorkButton btnRunning1 = new KDWorkButton();
    private static final Logger logger = CoreUIObject.getLogger(CreatorAutoSumitConfigListUI.class);
    
    /**
     * output class constructor
     */
    public CreatorAutoSumitConfigListUI() throws Exception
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
        super.tblMain_tableSelectChanged(e);
    }

    /**
     * output menuItemImportData_actionPerformed method
     */
    protected void menuItemImportData_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
        super.menuItemImportData_actionPerformed(e);
    }
    @Override
	public void onLoad() throws Exception {
		super.onLoad();

		tblMain.getColumn("bizDate").getStyleAttributes().setHided(true);
		tblMain.getColumn("auditor.name").getStyleAttributes().setHided(true);
		tblMain.getColumn("createTime").getStyleAttributes().setHided(false);
		tblMain.getHeadRow(0).getCell("creator.name").setValue("创建人");
		
		tblMain.getColumn("createTime").setWidth(200);
		
		btnCheckRunning.setVisible(true);
		btnCheckRunning.setEnabled(true);
		btnCheckRunning.setName("btnCheckRunning");
		btnCheckRunning.setText("自动事务校验");
		btnCheckRunning.setIcon(EASResource.getIcon("imgTbtn_archivesreturn"));
		btnCheckRunning.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				checkRunning();
			}

		});
		btnRunning.setVisible(true);
		btnRunning.setEnabled(true);
		btnRunning.setName("btnRunning");
		btnRunning.setText("启动手动事务");
		btnRunning.setIcon(EASResource.getIcon("imgTbtn_startupserve"));
		btnRunning.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					runSw();
				} catch (EASBizException e1) {
					// TODO Auto-generated catch block
					MsgBox.showInfo("启动事务失败，请联系管理员！" + e1.getMessage());
					abort();
				} catch (BOSException e1) {
					// TODO Auto-generated catch block
					MsgBox.showInfo("启动事务失败，请联系管理员！" + e1.getMessage());
					abort();
				}
			}

		});
		btnRunning1.setVisible(true);
		btnRunning1.setEnabled(true);
		btnRunning1.setName("btnRunning1");
		btnRunning1.setText("启动事务(可排序)");
		btnRunning1.setIcon(EASResource.getIcon("imgTbtn_startupserve"));
		btnRunning1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				userChoose();
			}

		});
		
		btnDisable.setVisible(true);
		btnDisable.setEnabled(true);
		btnDisable.setName("btnDisable");
		btnDisable.setText("变更状态");
		btnDisable.setIcon(EASResource.getIcon("imgTbtn_prolinechangetable"));
		btnDisable.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				disableCreator();
			}

		});
    }
    
    private void userChoose(){
    	KDTable table = this.tblMain;
    	final int[] selectedRows = KDTableUtil.getSelectedRows(table);
		if (selectedRows.length == 0) {
			MsgBox.showInfo("请选择某条具体的记录行");
			abort();
		}
		int totalCount = selectedRows.length;
		String[] configIDs = new String[totalCount];
		Set<String> nameDisableSet = new HashSet<String>();
		for (int i = 0; i < totalCount; i++) {
			int selerow = selectedRows[i];
			Object idObj = table.getRow(selerow).getCell(
				"id").getValue();
			if (idObj == null) {
				MsgBox.showInfo("操作异常，第" + (i + 1) + "行的ID为空，请刷新页面再操作试试");
				abort();
			}
			Object stateObj = table.getRow(selerow).getCell(
				"disable").getValue();
			if (stateObj != null && Boolean.valueOf(stateObj.toString())) {
				Object voucherNameObj = table.getRow(selerow).getCell(
				"voucherUser.name").getValue();
				nameDisableSet.add(voucherNameObj.toString());
			} else {
				configIDs[i] = idObj.toString();
			}
		}
		int rs = 0;
		if (nameDisableSet.size() == totalCount) {
			MsgBox.showInfo("选择的用户都已被禁用，无法继续操作！");
			return;
		}
		if (nameDisableSet.size() > 0) {
			rs = MsgBox.showConfirm2("其中" + nameDisableSet.toString() + "已被禁用，本次不处理该用户的凭证！是否继续？");
		}
		if (rs == 0) {
			Map uiContext = new HashMap();
			uiContext.put("IDs", configIDs);
			uiContext.put("Owner", this);
			IUIWindow window = null;
			try {
				window = UIFactory.createUIFactory(UIFactoryName.MODEL).create(
						"com.kingdee.eas.custom.gl.autovoucher.client.UserChooseUI", uiContext, null, OprtState.VIEW);
				if (window instanceof KDDialog) {
					((KDDialog) window).setResizable(true);
					((KDDialog) window).setTitle("请确认凭证制单人提交顺序");
				}
			} catch (UIException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			if (window != null) {
				window.show();
			}
		}
		
    }
    private void disableCreator() {
		// TODO Auto-generated method stub
    	KDTable table = this.tblMain;
    	int[] selectedRows = KDTableUtil
			.getSelectedRows(table);
		if (selectedRows.length == 0) {
			MsgBox.showInfo("请选择记录行");
			abort();
		}
		int totalCount = selectedRows.length;
		 
		for (int i = 0; i < totalCount; i++) {
			int selerow = selectedRows[i];
			Object idObj = table.getRow(selerow).getCell(
					"id").getValue();
			if (idObj == null) {
				MsgBox.showInfo("第" + (i + 1) + "行数据ID异常，请联系管理员");
				abort();
			}
			Object disableObj = table.getRow(selerow).getCell(
				"disable").getValue();
			String updateSql = "update T_AUT_CreatorAutoSumitConfig set FDisable = " + (Boolean.valueOf(disableObj.toString()) ? 0 : 1)
				+ " where FID = '" + idObj.toString()
				+ "'";
			try {
				SqlFacadeFactory.getRemoteInstance().executeSql(updateSql);
			} catch (BOSException e) {
				MsgBox.showInfo("第" + (i + 1) + "行数据变更状态异常，请联系管理员：" + e.getMessage());
				abort();
			}
			table.refresh();
		}
	}
    private void runSw() throws EASBizException, BOSException {
		// TODO Auto-generated method stub
    	String permissionStr = "creatorConfig_manual";
		if (!AVCommonUtils.isHasPer(permissionStr)) {
			MsgBox.showError("您无该操作权限，请联系管理员进行分配[凭证制单人配置启动事务]权限项！");
			return;
		}
    	KDTable table = this.tblMain;
    	int[] selectedRows = KDTableUtil
			.getSelectedRows(table);
		if (selectedRows.length == 0) {
			MsgBox.showInfo("请选择记录行");
			abort();
		} else {
			int totalCount = selectedRows.length;
			Set<String> nameSet = new HashSet<String>();
			Set<String> nameDisableSet = new HashSet<String>();
			Set<String> nameAllSet = new HashSet<String>();
			Set<ObjectUuidPK> idSet = new HashSet<ObjectUuidPK>();
			for (int i = 0; i < totalCount; i++) {
				int selerow = selectedRows[i];
				Object voucherNameObj = table.getRow(selerow).getCell(
						"voucherUser.name").getValue();
				Object idObj = table.getRow(selerow).getCell(
					"id").getValue();
				if (voucherNameObj == null) {
					continue;
				}
				Object stateObj = table.getRow(selerow).getCell(
					"disable").getValue();
				nameAllSet.add(voucherNameObj.toString());
				if (stateObj != null && Boolean.valueOf(stateObj.toString())) {
					nameDisableSet.add(voucherNameObj.toString());
				} else {
					nameSet.add(voucherNameObj.toString());
					idSet.add(new ObjectUuidPK(idObj.toString()));
				}
			}
			StringBuffer sb = new StringBuffer("");
//			sb.append("本次选择有").append(nameAllSet.toString());
			if (nameDisableSet.size() > 0) {
				sb.append("其中").append(nameDisableSet.toString()).append("已被禁用，本次不处理该用户的凭证！！");
			}
			sb.append("\n是否提交" + nameSet.toString() + "的所有暂存凭证？");
			int rs = MsgBox.showConfirm2(sb.toString());
			if (rs == 0) {
				AutoSubmitVoucherFacadeFactory.getRemoteInstance().threadExec(idSet);
				MsgBox.showInfo("启动成功");
			}
		}
	}
    
    private void checkRunning() {
		// TODO Auto-generated method stub
    	LongTimeDialog dialog = new LongTimeDialog(new Frame());
		dialog.setTitle("事务校验");
		((JLabel) dialog.getContentPane().getComponent(1))
				.setText("正在查询后台凭证自动化事务......");
		dialog.setLongTimeTask(new ILongTimeTask() {
			public Object exec() throws Exception {
				String sql = "/*dialect*/select fscheduledtime,  fstartedtime, ftitle  from T_JOB_INST  where ftitle like '凭证自动提交%' and fstate in ('Running', 'Created')";
//				sql = "/*dialect*/select fscheduledtime,  fstartedtime, ftitle  from T_JOB_INST where ftitle = '用户行为分析_230817020000'";
				IRowSet rowSet = FMIsqlFacadeFactory.getRemoteInstance().executeQuery(sql, new Object[]{});
				Map<String, String> result = new HashMap<String, String>();
				if (rowSet.next()) {
					Date startedTime = rowSet.getDate("fstartedtime") == null ? rowSet.getDate("fscheduledtime") : rowSet.getDate("fstartedtime");
					String title = rowSet.getString("ftitle");
					String queryVoucher = "/*dialect*/select count(1) total from T_GL_Voucher " +
					"where FBizStatus = 0 and FCreateTime < '" + startedTime + "'";
					System.out.println(queryVoucher);
					rowSet = FMIsqlFacadeFactory.getRemoteInstance().executeQuery(queryVoucher, new Object[]{});
					if (rowSet.next()) {
						int total = rowSet.getInt("total");
//						total = 2000;
						String min = "";
						if (total > 120) {
							int xsMax = total/100 + 70;
//							if (total > 1000) {
//								xsMax = 100;
//							}
							int xsMin = total/100 + 100;
							int minMax = total/xsMax + 1;
							int minMin = total/xsMin + 1;
							if (minMin == minMax) {
								min = minMax + "";
							} else {
								min = minMin + "到" + minMax;
							}
						} else {
							min = "1";
						}
						result.put("msg", "存在正在运行的后台，预计" + min + "分钟后结束");
					} else {
						result.put("msg", "存在正在运行的后台，请稍等一两分钟再校验");
					}
					result.put("title", title);
				} else {
					Thread.sleep(1000);
					result.put("msg", "后台暂时没有自动提交凭证事务运行，可以正常手动提交凭证");
					result.put("title", null);
				}
				return result;
			}

			public void afterExec(Object obj) throws Exception {
				// 反馈信息
				Map result = (Map) obj;
				Object t = result.get("title");
				String msg = result.get("msg").toString();
				if (t == null) {
					MsgBox.showInfo(msg);
				} else {
					MsgBox.showDetailAndOK(null, msg, "后台事务标题：" + t.toString(), 1);
				}
			}
		});
		dialog.show();
	}
    @Override
	public void initUIToolBarLayout() {
		// TODO Auto-generated method stub
		super.initUIToolBarLayout();
		this.toolBar.add(btnDisable);
//		this.toolBar.add(btnRunning);
		this.toolBar.add(btnRunning1);
//		this.toolBar.add(btnCheckRunning);
	}
    
    
    
    
    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.gl.autovoucher.CreatorAutoSumitConfigFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.gl.autovoucher.CreatorAutoSumitConfigInfo objectValue = new com.kingdee.eas.custom.gl.autovoucher.CreatorAutoSumitConfigInfo();
		
        return objectValue;
    }

}