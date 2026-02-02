/**
 * output package name
 */
package com.kingdee.eas.custom.gl.cf.client;

import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import javax.swing.JLabel;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.log4j.Logger;

import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.ctrl.kdf.table.IColumn;
import com.kingdee.bos.ctrl.kdf.table.IRow;
import com.kingdee.bos.ctrl.kdf.table.KDTDefaultCellEditor;
import com.kingdee.bos.ctrl.kdf.table.KDTable;
import com.kingdee.bos.ctrl.kdf.table.event.KDTMouseEvent;
import com.kingdee.bos.ctrl.kdf.table.event.KDTMouseListener;
import com.kingdee.bos.ctrl.kdf.table.util.KDTableUtil;
import com.kingdee.bos.ctrl.swing.KDCheckBox;
import com.kingdee.bos.ctrl.swing.KDDialog;
import com.kingdee.bos.ctrl.swing.KDWorkButton;
import com.kingdee.bos.dao.query.SQLExecutorFactory;
import com.kingdee.bos.metadata.bot.BOTRelationFactory;
import com.kingdee.bos.metadata.bot.BOTRelationInfo;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ui.face.IUIFactory;
import com.kingdee.bos.ui.face.IUIWindow;
import com.kingdee.bos.ui.face.UIException;
import com.kingdee.bos.ui.face.UIFactory;
import com.kingdee.eas.base.permission.client.longtime.ILongTimeTask;
import com.kingdee.eas.base.permission.client.longtime.LongTimeDialog;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.OprtState;
import com.kingdee.eas.common.client.UIFactoryName;
import com.kingdee.eas.custom.businessbills.ActProVoucherFactory;
import com.kingdee.eas.custom.businessbills.ActProVoucherInfo;
import com.kingdee.eas.custom.commonutil.facade.CommonUtilFacadeFactory;
import com.kingdee.eas.custom.gl.cf.ArcVoucherCFFacadeFactory;
import com.kingdee.eas.custom.gl.cf.BillTypeEnum;
import com.kingdee.eas.custom.gl.cf.CFModuleFacadeFactory;
import com.kingdee.eas.custom.gl.cf.CapitalBizPostFacadeFactory;
import com.kingdee.eas.custom.gl.cf.DataSouceEnum;
import com.kingdee.eas.custom.gl.cf.LoanTypeEnum;
import com.kingdee.eas.custom.gl.cf.YesOrNoEnum;
import com.kingdee.eas.custom.gl.cf.utils.CFBillCommonUtil;
import com.kingdee.eas.custom.gl.cf.utils.GenerateVoucherTempUtil;
import com.kingdee.eas.framework.report.ICommRptBase;
import com.kingdee.eas.framework.report.client.CommRptBaseConditionUI;
import com.kingdee.eas.framework.report.util.RptParams;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.StringUtils;
import com.kingdee.util.enums.EnumUtils;

/**
 * output class name
 */
public class ArcVoucherMgPlatformListUI extends
		AbstractArcVoucherMgPlatformListUI {
	private static final Logger logger = CoreUIObject
			.getLogger(ArcVoucherMgPlatformListUI.class);
	private KDWorkButton btnGenerateProVoucher = new KDWorkButton();
	private KDWorkButton btnTraceDown = new KDWorkButton();
	private KDWorkButton btnViewBill = new KDWorkButton();
	private KDWorkButton btnRemoveProVoucher = new KDWorkButton();
	private KDWorkButton btnGenerateProVoucherPack = new KDWorkButton();
	private KDWorkButton btnRemoveProVoucherPack = new KDWorkButton();
	private KDWorkButton btnRemoveTest = new KDWorkButton();
	private KDCheckBox checkIsTab = new KDCheckBox();
	private String winOpenType = UIFactoryName.MODEL;
	private int numIsNullCount = 0;
	private int successCount = 0;
	private int errorCount = 0;
	private int totalCount = 0;
	private final String EVENT_TYPE = "资财一体化手动操作";
	private final String EVENT_NAME_GEN_VOUCHER = "生成预制证";
	private final String EVENT_NAME_DEL_VOUCHER = "删除预制证";
	private int oldPageNum = 0;
	private int defaultPageNum = 20;
	private int currentPageNum = 1;
	private int totalPageNum = 1;
	
	
	
	private Map<String, Integer> rowIndexAndBillIdMap = new HashMap<String, Integer>();

	/**
	 * output class constructor
	 */
	public ArcVoucherMgPlatformListUI() throws Exception {
		super();
		initPageParams();
		checkIsTab.setVisible(true);
		checkIsTab.setEnabled(true);
		checkIsTab.setText("新页签打开窗口");
		checkIsTab.addChangeListener(new ChangeListener() {

			@Override
			public void stateChanged(ChangeEvent e) {
				// TODO Auto-generated method stub
				int selected = checkIsTab.getSelected();
				if (selected == 32) {
					winOpenType = UIFactoryName.NEWTAB;
				} else {
					winOpenType = UIFactoryName.MODEL;
				}
			}

		});

		btnGenerateProVoucher.setVisible(true);
		btnGenerateProVoucher.setEnabled(true);
		btnGenerateProVoucher.setName("btnGenerateProVoucher");
		btnGenerateProVoucher.setText(EVENT_NAME_GEN_VOUCHER);
		btnGenerateProVoucher.setIcon(EASResource
				.getIcon("imgTbtn_assistantgeneralledger"));
		btnGenerateProVoucher.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CFBillCommonUtil.checkPerimission();
				numIsNullCount = 0;
				final int[] selectedRows = KDTableUtil
						.getSelectedRows(kDTable1);
				if (selectedRows.length == 0) {
					MsgBox.showInfo("请选择记录行");
					abort();
				}
				// 选择的单据元素
				LongTimeDialog dialog = new LongTimeDialog(new Frame());
				dialog.setTitle(EVENT_NAME_GEN_VOUCHER);
				((JLabel) dialog.getContentPane().getComponent(1))
						.setText("正在生成预制证......");
				dialog.setLongTimeTask(new ILongTimeTask() {
					public Object exec() {
						StringBuffer resultMsg = new StringBuffer();
						successCount = 0;
						errorCount = 0;
						totalCount = selectedRows.length;
						for (int i = 0; i < totalCount; i++) {
							int selerow = selectedRows[i];
							Object numObj = kDTable1.getRow(selerow).getCell(
									"number").getValue();
							if (numObj == null) {
								errorCount++;
								if (numIsNullCount == 0) {
									numIsNullCount++;
									resultMsg.append(
											"存在单据编号为空的数据，请先手动补全编号再操作该条数据！")
											.append("\n");
									;
									continue;
								} else {
									continue;
								}

							}
							String billNum = numObj.toString();

							resultMsg.append("单据编号：").append(billNum).append(
									" ");

							Object idObj = kDTable1.getRow(selerow).getCell(
									"id").getValue();
							if (idObj == null) {
								errorCount++;
								resultMsg.append("当前单据ID为空，无法处理，请联系管理员查明原因！")
										.append("\n");
								continue;
							}
							String billId = idObj.toString();

							String tempTypeStr = null;
							try {
								tempTypeStr = ArcVoucherCFFacadeFactory
										.getRemoteInstance()
										.getDefaultTemplateNum(billId);
							} catch (EASBizException e) {
								// TODO Auto-generated catch block
								e.printStackTrace();
								resultMsg.append("获取预制证模板编码异常：").append(
										e.getMessage()).append("\n");
							} catch (BOSException e) {
								// TODO Auto-generated catch block
								e.printStackTrace();
								resultMsg.append("获取预制证模板编码异常：").append(
										e.getMessage()).append("\n");
							}
							if (tempTypeStr == null) {
								errorCount++;
								continue;
							}
							String generateVoucherTemp = new GenerateVoucherTempUtil()
									.generateVoucherTemp(billId, billNum,
											tempTypeStr, null);
							if (generateVoucherTemp.length() > 0) {
								errorCount++;
								resultMsg.append(generateVoucherTemp).append(
										"\n");
							} else {
								successCount++;
								resultMsg.append("成功！").append("\n");

								staticRefreshTable(selerow, true);
							}

						}
						return resultMsg;
					}

					public void afterExec(Object obj) throws Exception {
						// 反馈信息
						StringBuffer resultMsg = (StringBuffer) obj;
						StringBuffer countSB = new StringBuffer();
						countSB.append("单据生成预制证结束，总数").append(totalCount)
								.append("条，成功").append(successCount).append(
										"条，失败").append(errorCount).append(
										"条，结果请查看详细信息！\n");
						MsgBox.showDetailAndOK(null, countSB.toString(),
								resultMsg.toString(), 1);
//						addData(false);
						
						CommonUtilFacadeFactory.getRemoteInstance().addLog(
								EVENT_TYPE, null, countSB.toString(),
								resultMsg.toString(), true,
								EVENT_NAME_GEN_VOUCHER);
					}
				});
				dialog.show();
			}

		});

		btnTraceDown.setVisible(true);
		btnTraceDown.setEnabled(true);
		btnTraceDown.setName("btnTraceDown");
		btnTraceDown.setText("查看预制证");
		btnTraceDown.setIcon(EASResource.getIcon("imgTbtn_downview"));
		btnTraceDown.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				viewVoucherDetails();
			}

		});

		btnViewBill.setVisible(true);
		btnViewBill.setEnabled(true);
		btnViewBill.setName("btnViewBill");
		btnViewBill.setText("查看单据详情");
		btnViewBill.setIcon(EASResource.getIcon("imgTbtn_view"));
		btnViewBill.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				viewBill();
			}

		});
		btnRemoveTest.setVisible(true);
		btnRemoveTest.setEnabled(true);
		btnRemoveTest.setName("btnRemoveTest");
		btnRemoveTest.setText("测试按钮");
		btnRemoveTest.setIcon(EASResource.getIcon("imgTbtn_view"));
		btnRemoveTest.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					test();
				} catch (BOSException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			}

		});
		
		btnRemoveProVoucher.setVisible(true);
		btnRemoveProVoucher.setEnabled(true);
		btnRemoveProVoucher.setName("btnRemoveProVoucher");
		btnRemoveProVoucher.setText(EVENT_NAME_DEL_VOUCHER);
		btnRemoveProVoucher.setIcon(EASResource.getIcon("imgTbtn_delete"));
		btnRemoveProVoucher.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CFBillCommonUtil.checkPerimission();
				final int[] selectedRows = KDTableUtil
						.getSelectedRows(kDTable1);
				if (selectedRows.length == 0) {
					MsgBox.showInfo("请选择记录行");
					abort();
				}
				int confirm2 = MsgBox.showConfirm2("请确认是否要删除对应的预制证？");
				if (confirm2 == 2) {
					return;
				}
				// 选择的单据元素
				LongTimeDialog dialog = new LongTimeDialog(new Frame());
				dialog.setTitle(EVENT_NAME_DEL_VOUCHER);
				((JLabel) dialog.getContentPane().getComponent(1))
						.setText("正在删除预制证......");
				dialog.setLongTimeTask(new ILongTimeTask() {
					public Object exec() throws Exception {
						successCount = 0;
						errorCount = 0;
						totalCount = selectedRows.length;
						StringBuffer resultMsg = new StringBuffer();
						for (int i = 0; i < totalCount; i++) {
							int selerow = selectedRows[i];
							Object numObj = kDTable1.getRow(selerow).getCell(
									"number").getValue();
							if (numObj == null) {
								errorCount++;
								if (numIsNullCount == 0) {
									numIsNullCount++;
									resultMsg.append(
											"存在单据编号为空的数据，请先手动补全编号再操作该条数据！")
											.append("\n");
									;
									continue;
								} else {
									continue;
								}

							}
							String billNum = numObj.toString();

							resultMsg.append("单据编号：").append(billNum).append(
									" ");

							Object idObj = kDTable1.getRow(selerow).getCell(
									"id").getValue();
							if (idObj == null) {
								errorCount++;
								resultMsg.append("当前单据ID为空，无法处理，请联系管理员查明原因！")
										.append("\n");
								continue;
							}
							String billID = idObj.toString();
							String removeProResult = CFModuleFacadeFactory
									.getRemoteInstance().removeProVoucher(
											billID, billNum);
							if (!StringUtils.isEmpty(removeProResult)) {
								errorCount++;
								resultMsg.append(removeProResult).append("\n");
							} else {
								resultMsg.append("成功！").append("\n");
								successCount++;
								staticRefreshTable(selerow, false);
							}

						}

						return resultMsg;
					}

					public void afterExec(Object obj) throws Exception {
						// 反馈信息
						StringBuffer resultMsg = (StringBuffer) obj;
						StringBuffer countSB = new StringBuffer();
						countSB.append("单据删除预制证结束，总数").append(totalCount)
								.append("条，成功").append(successCount).append(
										"条，失败").append(errorCount).append(
										"条，结果请查看详细信息！\n");
						MsgBox.showDetailAndOK(null, countSB.toString(),
								resultMsg.toString(), 1);
//						addData(false);
						
						CommonUtilFacadeFactory.getRemoteInstance().addLog(
								EVENT_TYPE, null, countSB.toString(),
								resultMsg.toString(), true,
								EVENT_NAME_DEL_VOUCHER);
					}
				});
				dialog.show();
			}

		});

		btnGenerateProVoucherPack.setVisible(true);
		btnGenerateProVoucherPack.setEnabled(true);
		btnGenerateProVoucherPack.setName("btnGenerateProVoucherPack");
		btnGenerateProVoucherPack.setText(this.EVENT_NAME_GEN_VOUCHER);
		btnGenerateProVoucherPack.setIcon(EASResource
				.getIcon("imgTbtn_assistantgeneralledger"));
		btnGenerateProVoucherPack.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CFBillCommonUtil.checkPerimission();
				numIsNullCount = 0;
				successCount = 0;
				errorCount = 0;
				final int[] selectedRows = KDTableUtil
						.getSelectedRows(kDTable1);
				if (selectedRows.length == 0) {
					MsgBox.showInfo("请选择记录行");
					abort();
				}
				// 选择的单据元素
				LongTimeDialog dialog = new LongTimeDialog(new Frame());
				dialog.setTitle(EVENT_NAME_GEN_VOUCHER);
				((JLabel) dialog.getContentPane().getComponent(1))
						.setText("正在生成预制证......");
				dialog.setLongTimeTask(new ILongTimeTask() {
					public Object exec() {
						String resultMsg = null;
						totalCount = selectedRows.length;
						Set<String> billSet = new HashSet<String>();
						for (int i = 0; i < totalCount; i++) {
							int selerow = selectedRows[i];
							Object idObj = kDTable1.getRow(selerow).getCell(
									"id").getValue();
							String billId = idObj.toString();
							rowIndexAndBillIdMap.put(billId, selerow);
							billSet.add(billId);
						}
						try {
							resultMsg = CFModuleFacadeFactory.getRemoteInstance().genProVoucherPackage(billSet);
						} catch (EASBizException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						} catch (BOSException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
						return resultMsg;
					}

					public void afterExec(Object obj) throws Exception {
						// 反馈信息
						String resultMsg = (String) obj;
						Map<String, Map<String, String>> rsMap = (Map<String, Map<String, String>>)JSONObject.parse(resultMsg);
						Map<String, String> map = null;
						StringBuffer detailsSB = new StringBuffer();
						for (String key : rsMap.keySet()) {
							map = rsMap.get(key);
							if (map != null) {
								IRow row = kDTable1.getRow(rowIndexAndBillIdMap.get(key));
								String billNum = row.getCell("number").getValue().toString();
								detailsSB.append(billNum).append("操作结果：");
								if (Boolean.valueOf(map.get("result").toString())) {
//									staticRefreshTable(rowIndexAndBillIdMap.get(key), true);
									row.getCell("isGenVoucher").setValue(true);
									String voucherID = null;
									EntityViewInfo evi = new EntityViewInfo();
								   	 //设置过滤
										FilterInfo filter = new FilterInfo();
										filter.getFilterItems().add(new FilterItemInfo("srcObjectID", key, CompareType.EQUALS));
										evi.setFilter(filter);
										BOTRelationInfo relationInfo = BOTRelationFactory.getRemoteInstance().getCollection(evi ).get(0);
									if (relationInfo != null) {
										voucherID = relationInfo.getDestObjectID();
									}
									row.getCell("voucherID").setValue(voucherID);
									detailsSB.append("成功！\n");
									successCount++;
								} else {
									detailsSB.append("失败！").append(map.get("msg")).append("\n");
									errorCount++;
								}
							}
						}
						StringBuffer countSB = new StringBuffer();
						countSB.append("单据生成预制证结束，总数").append(totalCount)
								.append("条，成功").append(successCount).append(
										"条，失败").append(errorCount).append(
										"条，结果请查看详细信息！\n");
						MsgBox.showDetailAndOK(null, countSB.toString(),
								detailsSB.toString(), 1);
//						addData(false);
						
						CommonUtilFacadeFactory.getRemoteInstance().addLog(
								EVENT_TYPE, null, countSB.toString(),
								detailsSB.toString(), true,
								EVENT_NAME_GEN_VOUCHER);
					}
				});
				dialog.show();
			}

		});
		btnRemoveProVoucherPack.setVisible(true);
		btnRemoveProVoucherPack.setEnabled(true);
		btnRemoveProVoucherPack.setName("btnRemoveProVoucherPack");
		btnRemoveProVoucherPack.setText(this.EVENT_NAME_DEL_VOUCHER);
		btnRemoveProVoucherPack.setIcon(EASResource.getIcon("imgTbtn_delete"));
		btnRemoveProVoucherPack.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CFBillCommonUtil.checkPerimission();
				final int[] selectedRows = KDTableUtil
						.getSelectedRows(kDTable1);
				if (selectedRows.length == 0) {
					MsgBox.showInfo("请选择记录行");
					abort();
				}
				int confirm2 = MsgBox.showConfirm2("请确认是否要删除对应的预制证？");
				if (confirm2 == 2) {
					return;
				}
				// 选择的单据元素
				LongTimeDialog dialog = new LongTimeDialog(new Frame());
				dialog.setTitle(EVENT_NAME_DEL_VOUCHER);
				((JLabel) dialog.getContentPane().getComponent(1))
						.setText("正在删除预制证......");
				dialog.setLongTimeTask(new ILongTimeTask() {
					public Object exec() throws Exception {
						String resultMsg = null;
						successCount = 0;
						errorCount = 0;
						totalCount = selectedRows.length;
						Set<String> billSet = new HashSet<String>();
						for (int i = 0; i < totalCount; i++) {
							int selerow = selectedRows[i];
							Object idObj = kDTable1.getRow(selerow).getCell(
									"id").getValue();
							String billId = idObj.toString();
							rowIndexAndBillIdMap.put(billId, selerow);
							billSet.add(billId);
						}
						resultMsg = CFModuleFacadeFactory.getRemoteInstance().removeProVoucherPackage(billSet);
						return resultMsg;
					}

					public void afterExec(Object obj) throws Exception {
						// 反馈信息
						String resultMsg = (String) obj;
						Map<String, Map<String, String>> rsMap = (Map<String, Map<String, String>>)JSONObject.parse(resultMsg);
						Map<String, String> map = null;
						StringBuffer detailsSB = new StringBuffer();
						for (String key : rsMap.keySet()) {
							map = rsMap.get(key);
							if (map != null) {
								IRow row = kDTable1.getRow(rowIndexAndBillIdMap.get(key));
								String billNum = row.getCell("number").getValue().toString();
								detailsSB.append(billNum).append("操作结果：");
								if (Boolean.valueOf(map.get("result").toString())) {
//									staticRefreshTable(rowIndexAndBillIdMap.get(key), true);
									row.getCell("isGenVoucher").setValue(false);
									row.getCell("voucherID").setValue(null);
									detailsSB.append("成功！\n");
									successCount++;
								} else {
									detailsSB.append("失败！").append(map.get("msg")).append("\n");
									errorCount++;
								}
							}
						}
						StringBuffer countSB = new StringBuffer();
						countSB.append("单据删除预制证结束，总数").append(totalCount)
								.append("条，成功").append(successCount).append(
										"条，失败").append(errorCount).append(
										"条，结果请查看详细信息！\n");
						MsgBox.showDetailAndOK(null, countSB.toString(),
								detailsSB.toString(), 1);
//						addData(false);
						
						CommonUtilFacadeFactory.getRemoteInstance().addLog(
								EVENT_TYPE, null, countSB.toString(),
								resultMsg.toString(), true,
								EVENT_NAME_DEL_VOUCHER);
					}
				});
				dialog.show();
			}

		});
		
		kDTable1.addKDTMouseListener(new KDTMouseListener() {
			public void tableClicked(KDTMouseEvent e) {
				// 单击
				if (e.getClickCount() == 1) {
					oneClick();
				}
				// 双击
				else if (e.getClickCount() == 2) {
					// ...do something
					viewBill();
				}
			}
		});

		initPageCompent();

	}
	
	
	private void oneClick(){
//		try {
//			CapitalBizPostFacadeFactory.getRemoteInstance().test("");
//		} catch (BOSException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
	}
	
	private void test() throws BOSException {
		// TODO Auto-generated method stub
		String rs = CapitalBizPostFacadeFactory.getRemoteInstance().test("2023-07-01");
		MsgBox.showInfo(rs);
		
	}
	private void initPageCompent() {
		kdtPageNum.setText(String.valueOf(defaultPageNum));

		btnPre.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (currentPageNum == 1) {
					MsgBox.showWarning("已经是第一页了");
					abort();
				}
				currentPageNum--;
				try {
					addData(true);
				} catch (BOSException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			}

		});
		btnNext.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (currentPageNum == totalPageNum) {
					MsgBox.showWarning("已经是最后一页了");
					abort();
				}
				currentPageNum++;
				try {
					addData(true);
				} catch (BOSException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			}

		});
		btnGo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String inputVal = textPage.getText();
				if (StringUtils.isEmpty(inputVal)) {
					MsgBox.showWarning("请输入要跳转的页数");
					textPage.grabFocus();
					abort();
				}
				int tempNum = 1;
				try {
					tempNum = Integer.valueOf(inputVal);
					if (tempNum <= 0) {
						MsgBox.showWarning("输入的页数不合法，跳转的页数处请输入大于1的整数");
						textPage.setText("");
						abort();
					}
					if (totalPageNum < tempNum) {
						MsgBox.showWarning("输入页数不能超过总页数");
						textPage.setText(String.valueOf(totalPageNum));
						abort();
					} else if (currentPageNum != tempNum) {
						currentPageNum = tempNum;
						addData(true);
					}

				} catch (NumberFormatException e1) {
					MsgBox.showWarning("输入的页数不合法，跳转的页数处请输入大于1的整数");
					textPage.setText("");
				} catch (BOSException e2) {
					// TODO Auto-generated catch block
					e2.printStackTrace();
				} catch (SQLException e3) {
					// TODO Auto-generated catch block
					e3.printStackTrace();
				}
			}

		});
		
		kdtPageNum.addFocusListener(new FocusListener() {

			@Override
			public void focusGained(FocusEvent e) {
				// TODO Auto-generated method stub
//				TRAVERSAL_FORWARD
//				ACTIVATION
//				String eventText = e.toString();
//				boolean auto = eventText.contains("TRAVERSAL_FORWARD");
//				
//				kdtPageNum.setFocusable(!auto);
			}

			@Override
			public void focusLost(FocusEvent e) {
				String inputVal = kdtPageNum.getText();
				if (oldPageNum == Integer.valueOf(inputVal)) {
					return;
				}
				int tempNum = 20;
				try {
					tempNum = Integer.valueOf(inputVal);
					if (tempNum < 20) {
						MsgBox.showWarning("每页显示数量至少20");
						kdtPageNum.setText(String.valueOf(defaultPageNum));
					} else {
						defaultPageNum = tempNum;
						currentPageNum = 1;
						addData(false);
						oldPageNum = tempNum;
					}

				} catch (NumberFormatException e1) {
					kdtPageNum.setText(String.valueOf(defaultPageNum));
				} catch (BOSException e2) {
					// TODO Auto-generated catch block
					e2.printStackTrace();
				} catch (SQLException e3) {
					// TODO Auto-generated catch block
					e3.printStackTrace();
				}
			}

		});
		
	}

	private void viewBill() {
		final int[] selectedRows = KDTableUtil.getSelectedRows(kDTable1);
		if (selectedRows.length != 1) {
			MsgBox.showInfo("请选择某条具体的记录行");
			abort();
		}
		int selerow = selectedRows[0];
		String billId = kDTable1.getRow(selerow).getCell("id").getValue()
				.toString();
		String billType = kDTable1.getRow(selerow).getCell("billTypeValue")
				.getValue().toString();
		Map uiContext = new HashMap();
		uiContext.put("ID", billId);
		uiContext.put("Owner", this);
		IUIWindow window = null;
		try {
			window = UIFactory.createUIFactory(this.winOpenType).create(
					"com.kingdee.eas.custom.gl.cf.client." + billType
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

	private void viewVoucherDetails() {
		final int[] selectedRows = KDTableUtil.getSelectedRows(kDTable1);
		if (selectedRows.length != 1) {
			MsgBox.showInfo("请选择某条具体的记录行！");
			abort();
		}
		int selerow = selectedRows[0];
		String id = kDTable1.getRow(selerow).getCell("id").getValue()
				.toString();
		EntityViewInfo evi = new EntityViewInfo();
		// 设置过滤
		FilterInfo filter = new FilterInfo();
		filter.getFilterItems().add(
				new FilterItemInfo("srcObjectID", id,
						CompareType.EQUALS));
		evi.setFilter(filter);
		BOTRelationInfo relationInfo = null;
		try {
			relationInfo = BOTRelationFactory.getRemoteInstance().getCollection(evi).get(0);
		} catch (BOSException e2) {
			// TODO Auto-generated catch block
			e2.printStackTrace();
		}
		if (relationInfo == null) {
			MsgBox.showError("查看失败，未查询到对应的BOTP关系");
			abort();
		}

		String voucherID = relationInfo.getDestObjectID();
		ActProVoucherInfo voucherInfo = null;
		try {
			voucherInfo = ActProVoucherFactory.getRemoteInstance()
					.getActProVoucherCollection(
							"where id = '" + voucherID + "'").get(
							0);
		} catch (BOSException e) {
			MsgBox.showError("查看失败，报错原因：" + e.getMessage());
			abort();
		}
		if (voucherInfo == null) {
			MsgBox.showInfo("查看失败，根据BOTP关系的目标单据未找到对应的预制证，请确认预制证是否被删除");
			abort();
		}
		Map uiContext = new HashMap();
		uiContext.put("ID", voucherID);
		uiContext.put("Owner", this);
		IUIWindow window = null;
		try {
			window = UIFactory
					.createUIFactory(this.winOpenType)
					.create(
							"com.kingdee.eas.custom.businessbills.client.ActProVoucherEditUI",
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

	private void traceDown() {
		final int[] selectedRows = KDTableUtil.getSelectedRows(kDTable1);
		if (selectedRows.length != 1) {
			MsgBox.showInfo("请选择某条具体的记录行");
			abort();
		}
		int selerow = selectedRows[0];
		String billId = kDTable1.getRow(selerow).getCell("id").getValue()
				.toString();
		String billType = kDTable1.getRow(selerow).getCell("billType")
				.getValue().toString();

		Map uiContext = new HashMap();
		uiContext.put("billInfoID", billId);
		uiContext.put("findType", new Integer(1));
		uiContext.put("selectedEntries", new ArrayList());
		uiContext.put("findBillType", "down");
		try {
			IUIFactory uiFactory = UIFactory
					.createUIFactory("com.kingdee.eas.base.uiframe.client.UINewFrameFactory");
			IUIWindow window = uiFactory.create(
					"com.kingdee.eas.base.btp.client.BTPRelationNavUI",
					uiContext, null);
			window.show();
		} catch (UIException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
			MsgBox.showInfo(e1.getMessage());
		}
	}

	@Override
	public void initUIToolBarLayout() {
		// TODO Auto-generated method stub
		super.initUIToolBarLayout();
		this.toolBar.add(checkIsTab);
		this.toolBar.add(btnViewBill);
		this.toolBar.add(btnGenerateProVoucherPack);
		this.toolBar.add(btnRemoveProVoucherPack);
//		this.toolBar.add(btnGenerateProVoucher);
//		this.toolBar.add(btnRemoveTest);
		this.toolBar.add(btnTraceDown);
	}

	/**
	 * output storeFields method
	 */
	public void storeFields() {
		super.storeFields();
	}

	@Override
	protected RptParams getParamsForInit() {
		// TODO Auto-generated method stub
		return this.params;
	}

	@Override
	protected CommRptBaseConditionUI getQueryDialogUserPanel() throws Exception {
		// TODO Auto-generated method stub
		return new ArcVoucherMgPlatformFilterUI();
	}

	@Override
	protected ICommRptBase getRemoteInstance() throws BOSException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected KDTable getTableForPrintSetting() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected void query() {
		initPageParams();
		try {
			addData(false);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			MsgBox.showError("查询出错，请联系系统管理员！", ExceptionUtils.getMessage(e));
		}

	}

	private void initPageParams() {
		// TODO Auto-generated method stub
		this.currentPageNum = 1;
		this.defaultPageNum = 20;
		this.totalPageNum = 1;
		kdtPageNum.setText("20");
		textPage.setText("");
	}

	@Override
	public void onLoad() throws Exception {
		// TODO Auto-generated method stub
		addColumns();

		super.onLoad();
	}
	
	private void staticRefreshTable(int selerow, boolean checked){
//		final int[] selectedRows = KDTableUtil.getSelectedRows(kDTable1);
//		if (selectedRows.length != 1) {
//			return;
//		}
//		int selerow = selectedRows[0];
		IRow row = kDTable1.getRow(selerow);
		String id = row.getCell("id").getValue()
				.toString();
		if (StringUtils.isEmpty(id)) {
			return;
		}
		row.getCell("isGenVoucher").setValue(checked);
		String voucherID = null;
		if (checked) {
			ActProVoucherInfo voucherInfo = null;
			try {
				voucherInfo = ActProVoucherFactory.getRemoteInstance()
						.getActProVoucherCollection(
								"select id where sourceBillId = '" + id + "'").get(
								0);
			} catch (BOSException e) {
				
			}
			if (voucherInfo != null) {
				voucherID = voucherInfo.getId().toString();
			}
		}
		row.getCell("voucherID").setValue(voucherID);
	}

	private void addData(boolean isPage) throws BOSException, SQLException {
		this.kDTable1.removeRows();

		// TODO Auto-generated method stub
		String sql = "/*dialect*/select * from cv_zc_acrVoucher where 1 = 1";
//		String sql = "/*dialect*/select * from (select row_number() over (order by seq asc, number desc) as rownum, * from cv_zc_acrVoucher where 1 = 1";

		BillTypeEnum billType = (BillTypeEnum) this.params
				.getObject("billType");
		if (billType != null && !billType.equals(BillTypeEnum.NULL)) {
			sql = sql + " and billType = '" + billType.getAlias() + "'";
		}

		String number = this.params.getString("number");
		if (!StringUtils.isEmpty(number)) {
			sql = sql + " and number like '%" + number.trim() + "%'";
		}
		String contractNum = this.params.getString("contractNum");
		if (!StringUtils.isEmpty(contractNum)) {
			sql = sql + " and contractNum like '%" + contractNum.trim() + "%'";
		}
		YesOrNoEnum isSameIndustry = (YesOrNoEnum) this.params
				.getObject("isSameIndustry");
		if (isSameIndustry != null && !isSameIndustry.equals(YesOrNoEnum.NULL)) {
			sql = sql + " and isSameIndustry = '" + isSameIndustry.getValue()
					+ "'";
		}
		YesOrNoEnum isPledge = (YesOrNoEnum) this.params.getObject("isPledge");
		if (isPledge != null && !isPledge.equals(YesOrNoEnum.NULL)) {
			sql = sql + " and isPledge = '" + isPledge.getValue() + "'";
		}
		YesOrNoEnum isBail = (YesOrNoEnum) this.params.getObject("isBail");
		if (isBail != null && !isBail.equals(YesOrNoEnum.NULL)) {
			sql = sql + " and isBail = '" + isBail.getValue() + "'";
		}

		
		DataSouceEnum dataSource = (DataSouceEnum)this.params.getObject("dataSource");
		if (dataSource != null && !dataSource.equals(DataSouceEnum.NULL)) {
			sql = sql + " and dataSource = '" + dataSource.getValue() + "'";
		}
		
		LoanTypeEnum loanType = (LoanTypeEnum) this.params
				.getObject("loanType");
		if (loanType != null && !loanType.equals(LoanTypeEnum.NULL)) {
			sql = sql + " and loanType = '" + loanType.getValue() + "'";
		}
		int isGenVoucher = this.params.getInt("isGenVoucher");
		// 如果勾选了剔除已生成凭证的选项
		if (isGenVoucher == 32) {
			sql = sql + " and voucherID is null ";
		}
		
		int isGD = this.params.getInt("isGD");
		// 如果显示股东借款
		if (isGD == 32) {
			sql = sql + " and isGD = 1 ";
		}
		
		sql = sql + " order by seq asc, number desc";
		
		
		int preNum = (this.currentPageNum - 1) * this.defaultPageNum;
		int nextNum = this.currentPageNum * this.defaultPageNum;
		
//		sql = sql + " ) tempTable "; 
		IRowSet rs = null;
		if (!isPage) {
			rs = SQLExecutorFactory.getRemoteInstance(sql).executeSQL();
			this.totalPageNum = rs.size() % this.defaultPageNum == 0 ? rs.size()
					/ this.defaultPageNum : rs.size() / this.defaultPageNum + 1;
		}
		/**
		 * select * from cv_zc_acrVoucher where 1 = 1 order by number desc
		 * offset ((2 - 1)*100) rows fetch next 100 rows only
		 */
		
		
//		sql = sql + " where rownum > " + preNum + " and rownum <= " + nextNum + "";
		sql = sql + " offset " + preNum + " rows fetch next " + this.defaultPageNum + " rows only "; 
		rs = SQLExecutorFactory.getRemoteInstance(sql).executeSQL();
		while (rs.next()) {
//			currentRow++;
//
//			if (currentRow <= preNum || currentRow > nextNum) {
//				continue;
//			}
			IRow row = this.kDTable1.addRow();
			row.getCell("id").setValue(rs.getString("fid"));
			row.getCell("billType").setValue(rs.getString("BILLTYPE"));
			row.getCell("number").setValue(rs.getString("number"));
			row.getCell("contractNum").setValue(rs.getString("contractNum"));
			row.getCell("billTypeValue")
					.setValue(rs.getString("billTypeValue"));
//			row.getCell("isSameIndustry").setValue(
//					YesOrNoEnum.getEnum(rs.getString("isSameIndustry"))
//							.getAlias());
			row.getCell("isAccrue").setValue(EnumUtils.getEnumByValue(YesOrNoEnum.class, rs.getString("isAccrue")));
			row.getCell("isSameIndustry").setValue(EnumUtils.getEnumByValue(YesOrNoEnum.class, rs.getString("isSameIndustry")));
//			row.getCell("isPledge").setValue(
//					YesOrNoEnum.getEnum(rs.getString("isPledge")).getAlias());
			row.getCell("isPledge").setValue(EnumUtils.getEnumByValue(YesOrNoEnum.class, rs.getString("isPledge")));
//			row.getCell("isBail").setValue(
//					YesOrNoEnum.getEnum(rs.getString("isBail")).getAlias());
			row.getCell("isBail").setValue(EnumUtils.getEnumByValue(YesOrNoEnum.class, rs.getString("isBail")));
			row.getCell("isGD").setValue(EnumUtils.getEnumByValue(YesOrNoEnum.class, rs.getString("isGD")));
//			row.getCell("loanType").setValue(
//					LoanTypeEnum.getEnum(rs.getString("loanType")).getAlias());
			row.getCell("loanType").setValue(EnumUtils.getEnumByValue(LoanTypeEnum.class, rs.getString("loanType")));
//			row.getCell("dataSource").setValue(
//					DataSouceEnum.getEnum(rs.getString("dataSource")) == null ? "" : DataSouceEnum.getEnum(rs.getString("dataSource")).getAlias());
			row.getCell("dataSource").setValue(EnumUtils.getEnumByValue(DataSouceEnum.class, rs.getString("dataSource")));
			row.getCell("isGenVoucher").setValue(
					!StringUtils.isEmpty(rs.getString("voucherID")));
			row.getCell("voucherID").setValue(rs.getString("voucherID"));
		}
		labelNowPageTip.setText("Page " + this.currentPageNum + " of "
				+ this.totalPageNum);
//		btnPre.setEnabled(this.currentPageNum != 1);
//		btnNext.setEnabled(this.currentPageNum != this.totalPageNum);
	}

	private void addColumns() {
		this.kDTable1.removeRows();
		this.kDTable1.removeHeadRows();
		this.kDTable1.removeColumns();
		this.kDTable1.getStyleAttributes().setLocked(true);
		IColumn column = null;
		column = this.kDTable1.addColumn();
		column.setKey("id");
		column.setWidth(200);
		column.getStyleAttributes().setHided(true);
		column = this.kDTable1.addColumn();
		column.setKey("billType");
		column.setWidth(200);
		column = this.kDTable1.addColumn();
		column.setKey("number");
		column.setWidth(200);
		column = this.kDTable1.addColumn();
		column.setKey("contractNum");
		column.setWidth(250);
		column = this.kDTable1.addColumn();
		column.setKey("isAccrue");
		column.setWidth(100);
		column = this.kDTable1.addColumn();
		column.setKey("isSameIndustry");
		column.setWidth(100);
		column = this.kDTable1.addColumn();
		column.setKey("isPledge");
		column.setWidth(100);
		column = this.kDTable1.addColumn();
		column.setKey("isBail");
		column.setWidth(100);
		

		column = this.kDTable1.addColumn();
		column.setKey("isGD");
		column.setWidth(100);
		
		column = this.kDTable1.addColumn();
		column.setKey("loanType");
		column.setWidth(100);
		
		
		column = this.kDTable1.addColumn();
		column.setKey("dataSource");
		column.setWidth(150);
		
		column = this.kDTable1.addColumn();
		column.setKey("isGenVoucher");
		column.setWidth(150);

		column = this.kDTable1.addColumn();
		column.setKey("billTypeValue");
		column.getStyleAttributes().setHided(true);
		column = this.kDTable1.addColumn();
		column.setKey("voucherID");
		column.setWidth(150);
		column.getStyleAttributes().setHided(true);

		this.kDTable1.addHeadRow();
		IRow headRow1 = this.kDTable1.getHeadRow(0);
		headRow1.getCell("id").setValue("ID");
		headRow1.getCell("billType").setValue("单据类型");
		headRow1.getCell("number").setValue("单据编号");
		headRow1.getCell("contractNum").setValue("业务合同编号");
		headRow1.getCell("isAccrue").setValue("是否计提");
		headRow1.getCell("isSameIndustry").setValue("是否同业");
		headRow1.getCell("isPledge").setValue("是否质押");
		headRow1.getCell("isBail").setValue("是否担保");
		headRow1.getCell("isGD").setValue("股东借款");
		headRow1.getCell("loanType").setValue("借款类型");
		
		headRow1.getCell("dataSource").setValue("数据来源");
		
		headRow1.getCell("isGenVoucher").setValue("是否已生成预制证");
		headRow1.getCell("billTypeValue").setValue("单据类型");
		headRow1.getCell("voucherID").setValue("预制证ID");

		final KDCheckBox fidCheck = new KDCheckBox();
		KDTDefaultCellEditor fidEditor = new KDTDefaultCellEditor(fidCheck);

		headRow1.getCell("isGenVoucher").setEditor(fidEditor);
	}

}