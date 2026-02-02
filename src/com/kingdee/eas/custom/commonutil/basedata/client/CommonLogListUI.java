/**
 * output package name
 */
package com.kingdee.eas.custom.commonutil.basedata.client;

import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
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
import com.kingdee.bos.ctrl.kdf.table.ICell;
import com.kingdee.bos.ctrl.kdf.table.KDTSelectBlock;
import com.kingdee.bos.ctrl.kdf.table.util.KDTableUtil;
import com.kingdee.bos.ctrl.swing.KDDialog;
import com.kingdee.bos.ctrl.swing.KDWorkButton;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.dao.query.IQueryExecutor;
import com.kingdee.bos.metadata.IMetaDataPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ui.face.IUIWindow;
import com.kingdee.bos.ui.face.ItemAction;
import com.kingdee.bos.ui.face.UIException;
import com.kingdee.bos.ui.face.UIFactory;
import com.kingdee.bos.util.backport.Arrays;
import com.kingdee.eas.base.param.ParamControlFactory;
import com.kingdee.eas.base.param.ParamInfo;
import com.kingdee.eas.base.permission.UserInfo;
import com.kingdee.eas.base.permission.client.longtime.ILongTimeTask;
import com.kingdee.eas.base.permission.client.longtime.LongTimeDialog;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.OprtState;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.common.client.UIFactoryName;
import com.kingdee.eas.custom.ExcelUtil;
import com.kingdee.eas.custom.basedata.Invoice4EleasingFacadeFactory;
import com.kingdee.eas.custom.bizinterface.IInvoiceMapping;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingCollection;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingInfo;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingMoreInvoiceEntryCollection;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingMoreInvoiceEntryInfo;
import com.kingdee.eas.custom.businessbills.ActProVoucherCollection;
import com.kingdee.eas.custom.businessbills.ActProVoucherFactory;
import com.kingdee.eas.custom.businessbills.IActProVoucher;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillCollection;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillFactory;
import com.kingdee.eas.custom.commonutil.basedata.CommonLogFactory;
import com.kingdee.eas.custom.commonutil.facade.CommonUtilFacadeFactory;
import com.kingdee.eas.custom.commonutil.facade.DBUtilsFacadeFactory;
import com.kingdee.eas.custom.commonutil.utils.ClientUtils;
import com.kingdee.eas.custom.gl.cf.ArcVoucherCFFacadeFactory;
import com.kingdee.eas.custom.gl.cf.CapitalBizPostFacadeFactory;
import com.kingdee.eas.custom.gl.cf.ICapitalBizPostFacade;
import com.kingdee.eas.custom.gl.cf.basedata.EleasingCodeBizPksCollection;
import com.kingdee.eas.custom.gl.cf.basedata.EleasingCodeBizPksFactory;
import com.kingdee.eas.custom.gl.cf.basedata.EleasingCodeBizPksInfo;
import com.kingdee.eas.custom.gl.cf.utils.GenerateVoucherTempUtil;
import com.kingdee.eas.util.ExceptionUtil;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.StringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

/**
 * output class name
 */
public class CommonLogListUI extends AbstractCommonLogListUI {
	private static final Logger logger = CoreUIObject
			.getLogger(CommonLogListUI.class);
	private KDWorkButton btnCallBack = new KDWorkButton();
	private KDWorkButton btnViewBill = new KDWorkButton();

	private KDWorkButton btnCallBackPrintBill = new KDWorkButton();
	//资财用户
	private String[] fundUsers = new String[]{"FUNDUSER"};

	/**
	 * output class constructor
	 */
	public CommonLogListUI() throws Exception {
		super();
	}

	@Override
	public void onLoad() throws Exception {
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
				} else if (e.isShiftDown() && e.isControlDown()
						&& e.isAltDown() && code == 86) {
					// CTRL+SHIFT+ALT+V 查看业务单据
					try {
						viewBiz();
					} catch (BOSException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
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

		btnViewBill.setVisible(true);
		btnViewBill.setEnabled(true);
		btnViewBill.setName("btnViewBill");
		btnViewBill.setText("查看业务单据");
		btnViewBill.setIcon(EASResource.getIcon("imgTbtn_view"));
		btnViewBill.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				try {
					viewBiz();
				} catch (BOSException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			}

		});
		btnCallBackPrintBill.setVisible(true);
		btnCallBackPrintBill.setEnabled(true);
		btnCallBackPrintBill.setName("btnCallBackPrintBill");
		btnCallBackPrintBill.setText("批量回传收据");
		btnCallBackPrintBill.setIcon(EASResource.getIcon("imgTbtn_view"));
		btnCallBackPrintBill.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				try {
					mulCallBackPrintBill();
				} catch (Exception e1) {
					e1.printStackTrace();
				}
			}

		});
		
	}
	private void mulCallBackPrintBill() throws Exception {
		// TODO Auto-generated method stub
		String filePath = ExcelUtil.SelectFile();
		Workbook workbook = ExcelUtil.readExcelFile(filePath);
		Sheet sheet = workbook.getSheetAt(0);
		String sheetName = sheet.getSheetName();
		if (!"发票号清单".equals(sheetName)) {
			MsgBox.showInfo("保证Excel的sheet名称不一致");
			return;
		}
		IInvoiceMapping remoteInstance = InvoiceMappingFactory.getRemoteInstance();
		InvoiceMappingCollection collection = null;
		InvoiceMappingMoreInvoiceEntryCollection entryCol = null;
		ReceiptPrintingBillCollection rc = null;
		StringBuffer sb = new StringBuffer();
		for(int k = 1; k <= sheet.getLastRowNum(); k ++) {
			Row row = sheet.getRow(k);
			if(row == null) continue;
			Cell cell = row.getCell(0);
			String cellValue = cell.getStringCellValue();
			if (StringUtils.isEmpty(cellValue)) {
				continue;
			}
			collection = remoteInstance.getInvoiceMappingCollection("where InvoiceTaskId = '" + cellValue + "' and InvoiceType = '开收据'");
			if (collection == null || collection.size() == 0) {
				sb.append(cellValue).append("未找到映射关系;");
				System.out.println(cellValue + "未找到映射关系");
				continue;
			}
			if (collection.size() > 1) {
				sb.append(cellValue).append("找到对应的映射关系数量").append(collection.size()).append(";");
				System.out.println(cellValue + "找到对应的映射关系数量");
				continue;
			}
			entryCol = collection.get(0).getMoreInvoiceEntry();
			if (entryCol == null || entryCol.size() == 0) {
				sb.append(cellValue).append("映射关系不存在明细;");
				System.out.println(cellValue + "映射关系不存在明细");
				continue;
			}
			if (entryCol.size() > 1) {
				sb.append(cellValue).append("找到对应的映射关系明细数量").append(entryCol.size()).append(";");
				System.out.println(cellValue + "找到对应的映射关系明细数量");
				continue;
			}
			try {
				rc = ReceiptPrintingBillFactory.getRemoteInstance().getReceiptPrintingBillCollection("where id='"+ entryCol.get(0).getReceiptPrintBillID() + "'");
				if(rc != null && rc.size()>0){
						ReceiptPrintingBillFactory.getRemoteInstance().afterPrint(rc.get(0));
//					sb.append("正在回传").append(rc.get(0).getNumber()).append(";");
					System.out.println("正在回传" + rc.get(0).getNumber());
				}
			} catch (Exception e) {
				sb.append(e.getMessage()).append(";");
			} 
		}
		MsgBox.showDetailAndOK(null, "回传结束", sb.toString(), 1);
	}
	private void viewBiz() throws BOSException {
		int[] selectedRows = KDTableUtil.getSelectedRows(this.tblMain);
		if (selectedRows.length != 1) {
			MsgBox.showInfo("请选择某条具体的记录行");
			abort();
		}
		int selerow = selectedRows[0];
		String eleasingCode = this.tblMain.getRow(selerow).getCell(
				"eleasingCode").getValue().toString();
		String oql = "where eleasingCode = '" + eleasingCode + "'";
		EleasingCodeBizPksCollection col = EleasingCodeBizPksFactory
				.getRemoteInstance().getEleasingCodeBizPksCollection(oql);
		if (col == null || col.size() == 0) {
			MsgBox.showInfo("对应的交易码" + eleasingCode + "未查询到业务单据，如有需要请联系管理员");
			abort();
		}
		EleasingCodeBizPksInfo info = col.get(0);
		Map uiContext = new HashMap();
		uiContext.put("ID", info.getId());
		uiContext.put("Owner", this);
		IUIWindow window = null;
		try {
			window = UIFactory
					.createUIFactory(UIFactoryName.MODEL)
					.create(
							"com.kingdee.eas.custom.gl.cf.basedata.client.EleasingCodeBizPksEditUI",
							uiContext, null, OprtState.VIEW);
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
		int[] selectedRows = KDTableUtil.getSelectedRows(this.tblMain);
//		if (selectedRows.length != 1) {
//			MsgBox.showInfo("请选择某条具体的记录行");
//			abort();
//		}
//		int selerow = selectedRows[0];
//		String status = this.tblMain.getRow(selerow).getCell("status")
//				.getValue().toString();
//		if ("成功".equals(status)) {
//			MsgBox.showInfo("成功数据不支持回调");
//			abort();
//		}
//		String requestMsg = this.tblMain.getRow(selerow).getCell("requestMsg")
//				.getValue().toString();
//		if (StringUtils.isEmpty(requestMsg)) {
//			MsgBox.showInfo("请求报文数据为空，回调失败");
//			abort();
//		}
//		String[] requestMsgArr = requestMsg.split("__");
//		if (requestMsgArr.length == 2) {
//			// 文件存储的requestMsg
//			String filePath = requestMsgArr[1];
//			requestMsg = CommonUtilFacadeFactory.getRemoteInstance()
//					.getTxtContents(filePath);
//			if (requestMsg == null) {
//				MsgBox.showInfo("报文文件解析失败，目录：" + filePath + "，回调失败");
//				abort();
//			}
//		}
//		String methodName = this.tblMain.getRow(selerow).getCell("description")
//				.getValue().toString();
//		if (StringUtils.isEmpty(methodName)) {
//			MsgBox.showInfo("描述中的方法不存在，回调失败");
//			abort();
//		}
//		String eleasingCode = this.tblMain.getRow(selerow).getCell(
//				"eleasingCode").getValue().toString();
//		String origCode = eleasingCode.split("复")[0];
//		int total = 1;
//		try {
//			String sql = "/*dialect*/select count(1) as totalcount from T_BAS_CommonLog where FEleasingCode like '" + origCode + "%'";
//			IRowSet query = DBUtilsFacadeFactory.getRemoteInstance().executeQuery(sql);
//			if (query.next()) {
//				total = query.getInt("totalcount");
//			}
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		
//		final ICapitalBizPostFacade remoteInstance = CapitalBizPostFacadeFactory
//				.getRemoteInstance();
//		Class class1 = remoteInstance.getClass();
//		class1.getMethods();
//		Method method2 = class1.getMethod(methodName, String.class,
//				String.class);
//		method2.invoke(remoteInstance, eleasingCode, requestMsg);
		final ArrayList<?> selectedIdValues = getSelectedIdValues();
		LongTimeDialog dialog = new LongTimeDialog(new Frame());
		dialog.setTitle("执行日志");
		((JLabel) dialog.getContentPane().getComponent(1))
				.setText("正在重新调用日志.....");
		dialog.setLongTimeTask(new ILongTimeTask() {
			public Object exec() {
				JSONObject json = new JSONObject();
				try {
					json = CommonUtilFacadeFactory.getRemoteInstance().batchCall("com.kingdee.eas.custom.gl.cf.CapitalBizPostFacade", selectedIdValues);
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
		ParamInfo paramInfo = null;
		try {
			paramInfo = ParamControlFactory.getRemoteInstance().getParamByNumber("FUND_USERS");
			if (paramInfo != null) {
				fundUsers = paramInfo.getDefaultValue().toUpperCase().split(",");
			}
		} catch (EASBizException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if (userInfo != null && Arrays.asList(fundUsers).contains(userInfo.getName().toUpperCase())
				&& logType.contains("资财一体化接口")) {
			this.toolBar.add(this.btnCallBack);
//			this.toolBar.add(this.btnViewBill);
		}
		this.toolBar.add(btnCallBackPrintBill);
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
					.createUIFactory(UIFactoryName.NEWTAB)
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
	@Override
	public void actionPrintPreview_actionPerformed(ActionEvent e)
			throws Exception {
		String data = "[{'measureUnit':'期','amountPrincipal':'7084','customer':'彭泽县优铠口腔门诊部','currency':'RMB','amount':'7084','amountInterest':'0','costType':'RE','quantity':'1','contractNumber':'XWL2023017963-01','taxNumber':'91360430MAD4R18725','InvoiceDescripiton':'','invoiceType':'DINVOCE','period':'14','bankNumber':'/','produceName':'XWL2023017963-01第14期租金','planid':'8ab3818b8c8c4c56018ca579a8e62170','bizID':'FP00985533','price':'7084','bankAmount':'/','address':'江西省九江市彭泽县海正金都1栋1单元128A号商铺','company':'国药控股华北（天津）融资租赁有限公司','bizTypeNumber':'INV','specification':'','bizType':'DR','payType':'电汇','recOrgName':'彭泽县优铠口腔门诊部','rowNum':'1','telNumber':'/'},{'measureUnit':'期','amountPrincipal':'10145.31','customer':'大连优维义齿有限公司','currency':'RMB','amount':'10560','amountInterest':'414.69','costType':'RE','quantity':'1','contractNumber':'XWL2024020710-01','taxNumber':'91210211MA10B2JW73','InvoiceDescripiton':'','invoiceType':'DINVOCE','period':'9','bankNumber':'/','produceName':'XWL2024020710-01第9期租金','planid':'8ab3818b8fc9708e018fcdc61cfd0d20','bizID':'FP009860802334','price':'10560','bankAmount':'/','address':'辽宁省大连市甘井子区辛萍街97号','company':'国药控股华北（天津）融资租赁有限公司','bizTypeNumber':'INV','specification':'','bizType':'DR','payType':'电汇','recOrgName':'大连优维义齿有限公司','rowNum':'100','telNumber':'/'}]";
		String timeStamp = "2025-02-24 17:55:00";
		String eleasingCode = "DEV20250224004";
		String bizSysNo = "eleasing";
		// TODO Auto-generated method stub
		Invoice4EleasingFacadeFactory.getRemoteInstance().creatMakeInvoiceReq(data, timeStamp, false, eleasingCode, bizSysNo);
	}
	@Override
	protected IQueryExecutor getQueryExecutor(IMetaDataPK queryPK,
			EntityViewInfo viewInfo) {
		// TODO Auto-generated method stub
		return super.getQueryExecutor(queryPK, viewInfo);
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