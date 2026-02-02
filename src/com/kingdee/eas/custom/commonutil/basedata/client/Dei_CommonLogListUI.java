/**
 * output package name
 */
package com.kingdee.eas.custom.commonutil.basedata.client;

import java.awt.Frame;
import java.awt.event.*;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JLabel;

import org.apache.log4j.Logger;

import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ui.face.IUIWindow;
import com.kingdee.bos.ui.face.ItemAction;
import com.kingdee.bos.ui.face.UIException;
import com.kingdee.bos.ui.face.UIFactory;
import com.kingdee.bos.util.backport.Arrays;
import com.kingdee.bos.ctrl.kdf.table.ICell;
import com.kingdee.bos.ctrl.kdf.table.KDTSelectBlock;
import com.kingdee.bos.ctrl.kdf.table.util.KDTableUtil;
import com.kingdee.bos.ctrl.swing.KDDialog;
import com.kingdee.bos.ctrl.swing.KDWorkButton;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.eas.base.param.ParamControlFactory;
import com.kingdee.eas.base.param.ParamInfo;
import com.kingdee.eas.base.permission.UserInfo;
import com.kingdee.eas.base.permission.client.longtime.ILongTimeTask;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.OprtState;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.common.client.UIFactoryName;
import com.kingdee.eas.custom.commonutil.basedata.CommonLogFactory;
import com.kingdee.eas.custom.commonutil.facade.CommonUtilFacadeFactory;
import com.kingdee.eas.custom.commonutil.facade.DBUtilsFacadeFactory;
import com.kingdee.eas.custom.commonutil.utils.ClientUtils;
import com.kingdee.eas.custom.gl.cf.CapitalBizPostFacadeFactory;
import com.kingdee.eas.custom.gl.cf.ICapitalBizPostFacade;
import com.kingdee.eas.custom.gl.dei.tool.DegitalElecInvoiceFacade;
import com.kingdee.eas.custom.gl.dei.tool.DegitalElecInvoiceFacadeFactory;
import com.kingdee.eas.custom.gl.dei.tool.IDegitalElecInvoiceFacade;
import com.kingdee.eas.framework.*;
import com.kingdee.eas.ma.base.client.LongTimeDialog;
import com.kingdee.eas.util.ExceptionUtil;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.StringUtils;

/**
 * output class name
 */
public class Dei_CommonLogListUI extends AbstractDei_CommonLogListUI {
	private static final Logger logger = CoreUIObject
			.getLogger(Dei_CommonLogListUI.class);
	private KDWorkButton btnCallBack = new KDWorkButton();

	/**
	 * output class constructor
	 */
	public Dei_CommonLogListUI() throws Exception {
		super();
	}

	/**
	 * output storeFields method
	 */
	public void storeFields() {
		super.storeFields();
	}

	@Override
	public void onLoad() throws Exception {
		// TODO Auto-generated method stub
		super.onLoad();
		tblMain.getColumn("number").setWidth(200);
		tblMain.getColumn("name").setWidth(200);
		tblMain.getColumn("createTime").setWidth(200);
		tblMain.getColumn("simpleName").getStyleAttributes().setHided(true);
		tblMain.getColumn("lastUpdateTime").getStyleAttributes().setHided(true);
		tblMain.getColumn("simpleName").getStyleAttributes().setHided(true);
		tblMain.getColumn("lastUpdateTime").getStyleAttributes().setHided(true);
		//tblMain.getColumn("creator.name").getStyleAttributes().setHided(true);
		tblMain.getColumn("lastUpdateUser.name").getStyleAttributes().setHided(
				true);
		tblMain.getColumn("bizDate").setWidth(200);
		tblMain.getColumn("bizDate").getStyleAttributes().setNumberFormat(
				"yyyy-MM-dd HH:mm:ss");
		tblMain.getColumn("description").setWidth(200);
		tblMain.getColumn("requestMsg").setWidth(400);
		tblMain.getColumn("responseMsg").setWidth(400);
		tblMain.getColumn("eleasingCode").setWidth(200);

		ItemAction[] actionBtns = new ItemAction[] { this.actionAttachment,
				this.actionAddNew, this.actionEdit, this.actionRemove };
		ClientUtils.removeBtn(actionBtns);

		Map<String, Object> uiCtx = getUIContext();
		String logType = ((String) uiCtx.get("UIClassParam"));
		if (!StringUtils.isEmpty(logType)) {
			setUITitle(logType + "记录表");
		}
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
									// returnValue.add(new
									// ObjectUuidPK(strObj.toString()));
									try {
										CommonLogFactory.getRemoteInstance()
												.delete(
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
				} else if (e.isShiftDown() && e.isControlDown()
						&& e.isAltDown() && code == 65) {
					// 新增
					addOrEdit(true);
					// btnAddNew.doClick();
				} else if (e.isShiftDown() && e.isControlDown()
						&& e.isAltDown() && code == 69) {
					// 编辑
					addOrEdit(false);
				} else if (e.isShiftDown() && e.isControlDown()
						&& e.isAltDown() && code == 80) {
					// CTRL+SHIFT+ALT+P 下载日志
					try {
						downloadLog();
					} catch (EASBizException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					} catch (BOSException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					} catch (IOException e2) {
						// TODO Auto-generated catch block
						e2.printStackTrace();
					}
				}

			}

		});

		btnCallBack.setVisible(true);
		btnCallBack.setEnabled(true);
		btnCallBack.setName("btnCallBack");
		btnCallBack.setText("重新执行");
		btnCallBack.setIcon(EASResource.getIcon("imgTbtn_archivesreturn"));
		btnCallBack.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					callBack();
				} catch (EASBizException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				} catch (BOSException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				} catch (SecurityException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				} catch (IllegalArgumentException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				} catch (NoSuchMethodException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				} catch (IllegalAccessException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				} catch (InvocationTargetException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			}

		});

	}

	private void downloadLog() throws EASBizException, BOSException,
			IOException {
		// TODO Auto-generated method stub
		int[] selectedRows = KDTableUtil.getSelectedRows(this.tblMain);
		if (selectedRows.length != 1) {
			MsgBox.showInfo("请选择某条具体的记录行");
			abort();
		}
		int selerow = selectedRows[0];
		Object value = this.tblMain.getRow(selerow).getCell("requestMsg")
				.getValue();
		String requestMsg = value == null ? "" : value.toString();
		value = this.tblMain.getRow(selerow).getCell("responseMsg").getValue();
		String responseMsg = value == null ? "" : value.toString();
		if (StringUtils.isEmpty(requestMsg) && StringUtils.isEmpty(responseMsg)) {
			MsgBox.showInfo("请求报文和响应结果都是空，无法下载");
			abort();
		}
		String[] requestMsgArr = requestMsg.split("__");
		if (requestMsgArr.length == 2) {
			String filePath = requestMsgArr[1];
			openFile("requestMsgTemp", filePath);
		}
		String[] responseMsgArr = responseMsg.split("__");
		if (responseMsgArr.length == 2) {
			String filePath = responseMsgArr[1];
			openFile("responseMsgTemp", filePath);
		}
	}

	private void openFile(String fileName, String sourceFilePath)
			throws IOException, EASBizException, BOSException {
		String path = "C:/tempTxt/";
		File pathFile = new File(path);
		if (!pathFile.exists()) {
			pathFile.mkdir();
		}
		String realFile = path + File.separator + fileName + ".txt";
		File file = new File(realFile);
		if (!file.exists()) {
			file.createNewFile();
		}
		String content = CommonUtilFacadeFactory.getRemoteInstance()
				.getTxtContents(sourceFilePath);

		OutputStreamWriter osw = null;
		BufferedWriter bw = null;
		FileOutputStream fileOutputStream = null;
		try {
			fileOutputStream = new FileOutputStream(file);
			osw = new OutputStreamWriter(fileOutputStream);
			bw = new BufferedWriter(osw);
			bw.append(content);
			bw.flush();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			if (fileOutputStream != null) {
				try {
					fileOutputStream.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if (osw != null) {
				try {
					osw.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if (bw != null) {
				try {
					bw.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}

		Runtime.getRuntime().exec(
				"cmd /c start \"\" \""
						+ file.getAbsolutePath().replaceAll("\\\\", "\\\\\\\\")
						+ "\"");
	}

	private void callBack() throws BOSException, SecurityException,
			NoSuchMethodException, IllegalArgumentException,
			IllegalAccessException, InvocationTargetException, EASBizException {
		final ArrayList<?> selectedIdValues = getSelectedIdValues();
		LongTimeDialog dialog = new LongTimeDialog(new Frame());
		dialog.setTitle("执行日志");
		((JLabel) dialog.getContentPane().getComponent(1))
				.setText("正在重新调用日志.....");
		dialog.setLongTimeTask(new ILongTimeTask() {
			public Object exec() {
				JSONObject json = new JSONObject();
				try {
					json = CommonUtilFacadeFactory.getRemoteInstance().batchCall("com.kingdee.eas.custom.gl.dei.tool.DegitalElecInvoiceFacade", selectedIdValues);
				} catch (BOSException e) {
					json.put("title", "执行失败");
					json.put("detail", ExceptionUtil.getExcLinkStackTrace(e));
				}
				return json;
			}

			public void afterExec(Object obj) throws Exception {
				// 反馈信息
				JSONObject jsonObj = (JSONObject)obj;
				MsgBox.showDetailAndOK(null, jsonObj.getString("title"),
						jsonObj.getString("detail"), 1);
			}
		});
		dialog.show();
	}

	public void initUIToolBarLayout() {
		// TODO Auto-generated method stub
		super.initUIToolBarLayout();
		UserInfo userInfo = SysContext.getSysContext().getCurrentUserInfo();
		Map<String, Object> uiCtx = getUIContext();
		String logType = ((String) uiCtx.get("UIClassParam"));
		JSONObject templateJson = null;
		try {
			templateJson = com.kingdee.eas.custom.gl.dei.tool.CommonUtilFacadeFactory
					.getRemoteInstance().getTemplateJson("DEI_MG_USER");
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if (templateJson != null) {
			String userName = templateJson.getString("userName");
			if (!StringUtils.isEmpty(userName)) {
				String[] deiUsers = userName.toUpperCase().split(",");
				if (userInfo != null
						&& Arrays.asList(deiUsers).contains(
								userInfo.getName().toUpperCase())
						&& logType.contains("数电票_")) {
					this.toolBar.add(this.btnCallBack);
					// this.toolBar.add(this.btnViewBill);
				}
			}
		}
	}

	private void addOrEdit(boolean isAddNew) {
		Map uiContext = new HashMap();
		Map<String, Object> uiCtx = getUIContext();
		String interfaceType = ((String) uiCtx.get("UIClassParam"));
		uiContext.put("Owner", this);
		uiContext.put("interfaceType", interfaceType);
		String addNewState = OprtState.ADDNEW;
		if (!isAddNew) {

			int[] selectedRows = KDTableUtil.getSelectedRows(this.tblMain);
			if (selectedRows.length > 0) {
				int selerow = selectedRows[0];
				String billId = this.tblMain.getRow(selerow).getCell("id")
						.getValue().toString();
				uiContext.put("ID", billId);
				addNewState = OprtState.EDIT;
			} else {
				return;
			}
		}
		IUIWindow window = null;
		try {
			window = UIFactory
					.createUIFactory(UIFactoryName.MODEL)
					.create(
							"com.kingdee.eas.custom.commonutil.basedata.client.CommonLogEditUI",
							uiContext, null, addNewState);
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

	@Override
	protected FilterInfo getDefaultFilterForQuery() {
		FilterInfo filter = new FilterInfo();

		Map<String, Object> uiCtx = getUIContext();
		String logType = ((String) uiCtx.get("UIClassParam"));

		if (StringUtils.isEmpty(logType)) {
			return filter;
		}
		FilterInfo fi = new FilterInfo();
		fi.getFilterItems().add(
				new FilterItemInfo("name", "%" + logType + "%",
						CompareType.LIKE));
		if (filter != null) {
			try {
				filter.mergeFilter(fi, "AND");
			} catch (BOSException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return filter;
	}

	/**
	 * output getBizInterface method
	 */
	protected com.kingdee.eas.framework.ICoreBase getBizInterface()
			throws Exception {
		return com.kingdee.eas.custom.commonutil.basedata.CommonLogFactory
				.getRemoteInstance();
	}

	/**
	 * output createNewData method
	 */
	protected com.kingdee.bos.dao.IObjectValue createNewData() {
		com.kingdee.eas.custom.commonutil.basedata.CommonLogInfo objectValue = new com.kingdee.eas.custom.commonutil.basedata.CommonLogInfo();

		return objectValue;
	}

}