package com.kingdee.eas.tm.im.client;

import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import javax.swing.JLabel;

import org.apache.log4j.Logger;

import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.ctrl.kdf.table.util.KDTableUtil;
import com.kingdee.bos.ctrl.swing.KDMenuItem;
import com.kingdee.bos.ctrl.swing.KDWorkButton;
import com.kingdee.bos.dao.ormapping.ObjectStringPK;
import com.kingdee.bos.metadata.bot.BOTRelationCollection;
import com.kingdee.bos.metadata.bot.BOTRelationFactory;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.eas.base.permission.client.longtime.ILongTimeTask;
import com.kingdee.eas.base.permission.client.longtime.LongTimeDialog;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeCollection;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeFactory;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.bills.IncomeConfirmCacheTaskFacadeFactory;
import com.kingdee.eas.custom.bizinterface.BizInterfaceConfigFactory;
import com.kingdee.eas.custom.bizinterface.BizInterfaceConfigInfo;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingInfo;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingMoreInvoiceEntryCollection;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingMoreInvoiceEntryFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingMoreInvoiceEntryInfo;
import com.kingdee.eas.custom.businessbills.InvoiceTypeEnum;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.gl.dei.tool.DegitalElecInvoiceFacadeFactory;
import com.kingdee.eas.custom.gl.dei.util.DeiUtil;
import com.kingdee.eas.tm.im.MakeInvoiceEntryFactory;
import com.kingdee.eas.tm.im.MakeInvoiceEntryInfo;
import com.kingdee.eas.tm.im.MakeInvoiceFactory;
import com.kingdee.eas.tm.im.MakeInvoiceInfo;
import com.kingdee.eas.tm.im.MakeInvoiceReqCollection;
import com.kingdee.eas.tm.im.MakeInvoiceReqFactory;
import com.kingdee.eas.tm.im.TaxSeparationCollection;
import com.kingdee.eas.tm.im.TaxSeparationFactory;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;

/**
 * 开票申请单ListUI扩展
 * 
 * @author weishengli
 * @date 2019.010.10
 * @description 标准产品·税务管理·开票申请单ListUI扩展
 */
public class MakeInvoiceReqListUICTEx extends MakeInvoiceReqListUI {
	/**
	 * 序列化串行标记
	 */
	private static final long serialVersionUID = 608110523026356486L;
	// 日志对象
	private static final Logger logger = CoreUIObject
			.getLogger(MakeInvoiceReqListUICTEx.class);
	private KDWorkButton btnPushXH = new KDWorkButton();

	private KDWorkButton btnWithDrawXH = new KDWorkButton();
	private KDWorkButton btnTemp = new KDWorkButton();
	/**
	 * 数电票专用发票
	 */
	private KDMenuItem zyDei = new KDMenuItem();
	
	/**
	 * 数电票普通发票
	 */
	private KDMenuItem ptDei = new KDMenuItem();
	private int successCount = 0;
	private int errorCount = 0;
	private int totalCount = 0;

	/**
	 * UI构造
	 * 
	 * @throws Exception
	 */
	public MakeInvoiceReqListUICTEx() throws Exception {
		super();
	}

	@Override
	public void onLoad() throws Exception {
		super.onLoad();
		tblMain.getColumn("principal").getStyleAttributes().setNumberFormat(
				"###,##0.00");
		tblMain.getColumn("interest").getStyleAttributes().setNumberFormat(
				"###,##0.00");
		initCompent();
	}

	private void initCompent() {
		// TODO Auto-generated method stub
		btnPushXH.setVisible(true);
		btnPushXH.setEnabled(true);
		btnPushXH.setName("btnPushXH");
		btnPushXH.setText("推送星瀚开票(数电)");
		btnPushXH.setIcon(EASResource.getIcon("imgTbtn_checkprofit"));
		btnPushXH.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				pushXHFun(e);
			}
		});
//		ptDei.setVisible(true);
//		ptDei.setEnabled(true);
//		ptDei.setName("ptDei");
//		ptDei.setText("专用发票");
//		ptDei.setIcon(EASResource.getIcon("imgTbtn_checkprofit"));
//		ptDei.addActionListener(new ActionListener() {
//			public void actionPerformed(ActionEvent e) {
//				try {
////					uatToInvoice(e);
//				} catch (Exception e1) {
//					// TODO Auto-generated catch block
//					e1.printStackTrace();
//				}
//			}
//		});
//		zyDei.setVisible(true);
//		zyDei.setEnabled(true);
//		zyDei.setName("zyDei");
//		zyDei.setText("测试发票");
//		zyDei.setIcon(EASResource.getIcon("imgTbtn_checkprofit"));
//		zyDei.addActionListener(new ActionListener() {
//			public void actionPerformed(ActionEvent e) {
//				try {
//					uatToInvoice(e);
//				} catch (Exception e1) {
//					// TODO Auto-generated catch block
//					e1.printStackTrace();
//				}
//			}
//		});
		btnWithDrawXH.setVisible(true);
		btnWithDrawXH.setEnabled(true);
		btnWithDrawXH.setName("btnWithDrawXH");
		btnWithDrawXH.setText("撤销开票(数电)");
		btnWithDrawXH.setIcon(EASResource.getIcon("imgTbtn_addmapping"));
		btnWithDrawXH.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				withDrawXHFun();
			}
		});
		
		
		btnTemp.setVisible(true);
		btnTemp.setEnabled(true);
		btnTemp.setName("btnTemp");
		btnTemp.setText("刷新合同数据");
		btnTemp.setIcon(EASResource.getIcon("imgTbtn_addmapping"));
		btnTemp.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					refreshCT();
				} catch (EASBizException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				} catch (BOSException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			}
		});
		
	}
	
	private void refreshCT() throws EASBizException, BOSException{
		// 检查选择的单据元素
		checkSelected();
		// 已选则的单据ID集合
		final ArrayList<?> selectedIdValues = getSelectedIdValues();
		// 更新本利信息至开票单
		updateMakeInvoiePincipalAndInterest(selectedIdValues);
		// 下推开票申请单之后更新税务映射数据
		updateMakeInvoieInMapping(selectedIdValues);
	}
//	private void ptDei(ActionEvent e) throws Exception {
//		// TODO Auto-generated method stub
//		super.actionInvoiceGen_actionPerformed(e);
//		//推送星瀚
//		pushXHFun();
//	}
//	private void zyDei(ActionEvent e) throws Exception {
//		// TODO Auto-generated method stub
//		super.actionInvoiceVat_actionPerformed(e);
//		//推送星瀚
//		pushXHFun();
//	}
	private void withDrawXHFun() {
		// TODO Auto-generated method stub
		final int[] selectedRows = KDTableUtil.getSelectedRows(this.tblMain);
		if (selectedRows.length == 0) {
			MsgBox.showInfo("请选择记录行");
			abort();
		}

		// 选择的单据元素
		LongTimeDialog dialog = new LongTimeDialog(new Frame());
		dialog.setTitle("撤销开票");
		((JLabel) dialog.getContentPane().getComponent(1))
				.setText("正在撤销开票......");
		dialog.setLongTimeTask(new ILongTimeTask() {
			public Object exec() throws Exception {
				JSONObject resultMsg = null;
				successCount = 0;
				errorCount = 0;
				totalCount = selectedRows.length;
				Set<String> billSet = new HashSet<String>();
				for (int i = 0; i < totalCount; i++) {
					int selerow = selectedRows[i];
					Object idObj = tblMain.getRow(selerow).getCell("id")
							.getValue();
					String billId = idObj.toString();
					billSet.add(billId);
				}
				resultMsg = DegitalElecInvoiceFacadeFactory.getRemoteInstance().invoiceApply2XHWithDrawFront(billSet);
				return resultMsg;
			}

			public void afterExec(Object obj) throws Exception {
				// 反馈信息
				JSONObject resultMsg = (JSONObject) obj;
				MsgBox.showDetailAndOK(null, resultMsg.getString("title"), resultMsg
						.getString("detail"), 1);
				// addData(false);
			}
		});
		dialog.show();
	}

	private void pushXHFun(ActionEvent e) {
//		try {
//			super.actionInvoiceElectric_actionPerformed(e);
//		} catch (Exception e2) {
//			MsgBox.showInfo(e2.getMessage());
//			SysUtil.abort();
//		}
		// TODO Auto-generated method stub
		// 检查选择的单据元素
		checkSelected();
		// 已选则的单据ID集合
		final ArrayList<?> selectedIdValues = getSelectedIdValues();
		// 2020-04-12线程休眠10s，用于开票申请单生成开票单-限额拆分
//		try {
//			if (selectedIdValues.size() <= 50) {
//				Thread.sleep(30000);
//			} else if (selectedIdValues.size() > 50
//					&& selectedIdValues.size() <= 100) {
//				Thread.sleep(60000);
//			} else if (selectedIdValues.size() > 100
//					&& selectedIdValues.size() <= 200) {
//				Thread.sleep(100000);
//			} else if (selectedIdValues.size() > 200) {
//				Thread.sleep(150000);
//			}
//		} catch (InterruptedException eT) {
//			logger.error("线程休眠失败：原因-" + eT.getMessage());
//		}
		LongTimeDialog dialog = new LongTimeDialog(new Frame());
		dialog.setTitle("推送星瀚开票");
		((JLabel) dialog.getContentPane().getComponent(1))
				.setText("正在推送星瀚开票......");
		dialog.setLongTimeTask(new ILongTimeTask() {
			public Object exec() throws Exception {
//				try {
//					// 更新本利信息至开票单
//					updateMakeInvoiePincipalAndInterest(selectedIdValues);
//					// 下推开票申请单之后更新税务映射数据
//					updateMakeInvoieInMapping(selectedIdValues);
//				} catch (Exception e1) {
//					logger.error("开票后续操作出错，原因：" + e1.getMessage());
//					e1.printStackTrace();
//					return e1.getMessage();
//				}
				
				JSONObject resultMsg = null;
				successCount = 0;
				errorCount = 0;
				totalCount = selectedIdValues.size();
				Set<String> billSet = new HashSet<String>();
				for (int i = 0; i < totalCount; i++) {
					String billId = selectedIdValues.get(i).toString();
					billSet.add(billId);
				}
				resultMsg = DegitalElecInvoiceFacadeFactory.getRemoteInstance().invoiceApply2XHFront(billSet);
				return resultMsg;
				
			}

			public void afterExec(Object obj) throws Exception {
				// 反馈信息
				JSONObject resultMsg = (JSONObject) obj;
				MsgBox.showDetailAndOK(null, resultMsg.getString("title"), resultMsg.getString("detail"), 1);
			}
		});
		dialog.show();
		
//		final int[] selectedRows = KDTableUtil.getSelectedRows(this.tblMain);
//		if (selectedRows.length == 0) {
//			MsgBox.showInfo("请选择记录行");
//			abort();
//		}
//
//		// 选择的单据元素
//		LongTimeDialog dialog = new LongTimeDialog(new Frame());
//		dialog.setTitle("推送星瀚开票");
//		((JLabel) dialog.getContentPane().getComponent(1))
//				.setText("正在推送星瀚开票......");
//		dialog.setLongTimeTask(new ILongTimeTask() {
//			public Object exec() throws Exception {
//				Map resultMsg = null;
//				totalCount = selectedRows.length;
//				Set<String> billSet = new HashSet<String>();
//				for (int i = 0; i < totalCount; i++) {
//					int selerow = selectedRows[i];
//					Object idObj = tblMain.getRow(selerow).getCell("id")
//							.getValue();
//					String billId = idObj.toString();
//					billSet.add(billId);
//				}
//				resultMsg = DegitalElecInvoiceFacadeFactory.getRemoteInstance().invoiceApply2XHFront(billSet);
//				return resultMsg;
//			}
//
//			public void afterExec(Object obj) throws Exception {
//				// 反馈信息
//				Map<String, String> resultMsg = (Map) obj;
//				MsgBox.showDetailAndOK(null, resultMsg.get("msg"), resultMsg
//						.get("detailMsg"), 1);
//				// addData(false);
//			}
//		});
//		dialog.show();
	}

	@Override
	public void initUIToolBarLayout() {
		// TODO Auto-generated method stub
		super.initUIToolBarLayout();
		this.toolBar.add(btnPushXH);
		this.toolBar.add(btnWithDrawXH);
//		this.toolBar.add(btnTemp);
	}

	/**
	 * 开专票-一键开票
	 */
	@Override
	public void actionInvoiceVat_actionPerformed(ActionEvent e)
			throws Exception {
		try {
			DeiUtil.isDei(getSelectedIdValues());
		} catch (Exception e4) {
			MsgBox.showInfo(e4.getMessage());
			SysUtil.abort();
		}
		super.actionInvoiceVat_actionPerformed(e);
		// 检查选择的单据元素
		checkSelected();
		// 已选则的单据ID集合
		final ArrayList<?> selectedIdValues = getSelectedIdValues();
		// 2020-04-12线程休眠10s，用于开票申请单生成开票单-限额拆分
		try {
			if (selectedIdValues.size() <= 50) {
				Thread.sleep(30000);
			} else if (selectedIdValues.size() > 50
					&& selectedIdValues.size() <= 100) {
				Thread.sleep(60000);
			} else if (selectedIdValues.size() > 100
					&& selectedIdValues.size() <= 200) {
				Thread.sleep(100000);
			} else if (selectedIdValues.size() > 200) {
				Thread.sleep(150000);
			}
		} catch (InterruptedException eT) {
			logger.error("线程休眠失败：原因-" + eT.getMessage());
		}
		LongTimeDialog dialog = new LongTimeDialog(new Frame());
		dialog.setTitle("更新开票单");
		((JLabel) dialog.getContentPane().getComponent(1))
				.setText("正在更新开票单......");
		dialog.setLongTimeTask(new ILongTimeTask() {
			public Object exec() throws Exception {
				try {
					// 更新本利信息至开票单
					updateMakeInvoiePincipalAndInterest(selectedIdValues);
					// 下推开票申请单之后更新税务映射数据
					updateMakeInvoieInMapping(selectedIdValues);
					return "";
				} catch (Exception e1) {
					logger.error("开票后续操作出错，原因：" + e1.getMessage());
					e1.printStackTrace();
					return e1.getMessage();
				}
			}

			public void afterExec(Object obj) throws Exception {
				// 反馈信息
				String isSuccess = (String) obj;
				if (isSuccess.length() > 0) {
					MsgBox.showDetailAndOK(null, "更新开票单失败，请查看详细信息！", isSuccess
							.toString(), 5);
				} else {
					MsgBox.showInfo("更新开票单成功！");
				}
			}
		});
		dialog.show();
	}

	/**
	 * 开普票-一键开票
	 */
	@Override
	public void actionInvoiceGen_actionPerformed(ActionEvent e)
			throws Exception {
		try {
			DeiUtil.isDei(getSelectedIdValues());
		} catch (Exception e4) {
			MsgBox.showInfo(e4.getMessage());
			SysUtil.abort();
		}
		super.actionInvoiceGen_actionPerformed(e);
		// 检查选择的单据元素
		checkSelected();
		// 已选则的单据ID集合
		final ArrayList<?> selectedIdValues = getSelectedIdValues();
		// 2020-04-12线程休眠10s，用于开票申请单生成开票单-限额拆分
		try {
			if (selectedIdValues.size() <= 50) {
				Thread.sleep(30000);
			} else if (selectedIdValues.size() > 50
					&& selectedIdValues.size() <= 100) {
				Thread.sleep(60000);
			} else if (selectedIdValues.size() > 100
					&& selectedIdValues.size() <= 200) {
				Thread.sleep(100000);
			} else if (selectedIdValues.size() > 200) {
				Thread.sleep(150000);
			}
		} catch (InterruptedException eT) {
			logger.error("线程休眠失败：原因-" + eT.getMessage());
		}
		LongTimeDialog dialog = new LongTimeDialog(new Frame());
		dialog.setTitle("更新开票单");
		((JLabel) dialog.getContentPane().getComponent(1))
				.setText("正在更新开票单......");
		dialog.setLongTimeTask(new ILongTimeTask() {
			public Object exec() throws Exception {
				try {
					// 更新本利信息至开票单
					updateMakeInvoiePincipalAndInterest(selectedIdValues);
					// 下推开票申请单之后更新税务映射数据
					updateMakeInvoieInMapping(selectedIdValues);
					return "";
				} catch (Exception e1) {
					logger.error("开票后续操作出错，原因：" + e1.getMessage());
					e1.printStackTrace();
					return e1.getMessage();
				}
			}

			public void afterExec(Object obj) throws Exception {
				// 反馈信息
				String isSuccess = (String) obj;
				if (isSuccess.length() > 0) {
					MsgBox.showDetailAndOK(null, "更新开票单失败，请查看详细信息！", isSuccess
							.toString(), 5);
				} else {
					MsgBox.showInfo("更新开票单成功！");
				}
			}
		});
		dialog.show();
	}

	/**
	 * 开电票-一键开票
	 */
	@Override
	public void actionInvoiceElectric_actionPerformed(ActionEvent e)
			throws Exception {
		try {
			DeiUtil.isDei(getSelectedIdValues());
		} catch (Exception e4) {
			MsgBox.showInfo(e4.getMessage());
			SysUtil.abort();
		}
		super.actionInvoiceElectric_actionPerformed(e);
		// 检查选择的单据元素
		checkSelected();
		// 已选则的单据ID集合
		final ArrayList<?> selectedIdValues = getSelectedIdValues();
		// 2020-04-12线程休眠10s，用于开票申请单生成开票单-限额拆分
		try {
			if (selectedIdValues.size() <= 50) {
				Thread.sleep(30000);
			} else if (selectedIdValues.size() > 50
					&& selectedIdValues.size() <= 100) {
				Thread.sleep(60000);
			} else if (selectedIdValues.size() > 100
					&& selectedIdValues.size() <= 200) {
				Thread.sleep(100000);
			} else if (selectedIdValues.size() > 200) {
				Thread.sleep(150000);
			}
		} catch (InterruptedException eT) {
			logger.error("线程休眠失败：原因-" + eT.getMessage());
		}
		LongTimeDialog dialog = new LongTimeDialog(new Frame());
		dialog.setTitle("更新开票单");
		((JLabel) dialog.getContentPane().getComponent(1))
				.setText("正在更新开票单......");
		dialog.setLongTimeTask(new ILongTimeTask() {
			public Object exec() throws Exception {
				try {
					// 更新本利信息至开票单
					updateMakeInvoiePincipalAndInterest(selectedIdValues);
					// 下推开票申请单之后更新税务映射数据
					updateMakeInvoieInMapping(selectedIdValues);
					return "";
				} catch (Exception e1) {
					logger.error("开票后续操作出错，原因：" + e1.getMessage());
					e1.printStackTrace();
					return e1.getMessage();
				}
			}

			public void afterExec(Object obj) throws Exception {
				// 反馈信息
				String isSuccess = (String) obj;
				if (isSuccess.length() > 0) {
					MsgBox.showDetailAndOK(null, "更新开票单失败，请查看详细信息！", isSuccess
							.toString(), 5);
				} else {
					MsgBox.showInfo("更新开票单成功！");
				}
			}
		});
		dialog.show();
	}

	/**
	 * 开专票-开票申请
	 */
	@Override
	public void actionReqVat_actionPerformed(ActionEvent e) throws Exception {
		try {
			DeiUtil.isDei(getSelectedIdValues());
		} catch (Exception e4) {
			MsgBox.showInfo(e4.getMessage());
			SysUtil.abort();
		}
		super.actionReqVat_actionPerformed(e);
		// 检查选择的单据元素
		checkSelected();
		// 已选则的单据ID集合
		final ArrayList<?> selectedIdValues = getSelectedIdValues();
		// 2020-04-12线程休眠10s，用于开票申请单生成开票单-限额拆分
		try {
			if (selectedIdValues.size() <= 50) {
				Thread.sleep(30000);
			} else if (selectedIdValues.size() > 50
					&& selectedIdValues.size() <= 100) {
				Thread.sleep(60000);
			} else if (selectedIdValues.size() > 100
					&& selectedIdValues.size() <= 200) {
				Thread.sleep(100000);
			} else if (selectedIdValues.size() > 200) {
				Thread.sleep(150000);
			}
		} catch (InterruptedException eT) {
			logger.error("线程休眠失败：原因-" + eT.getMessage());
		}
		LongTimeDialog dialog = new LongTimeDialog(new Frame());
		dialog.setTitle("更新开票单");
		((JLabel) dialog.getContentPane().getComponent(1))
				.setText("正在更新开票单......");
		dialog.setLongTimeTask(new ILongTimeTask() {
			public Object exec() throws Exception {
				try {
					// 更新本利信息至开票单
					updateMakeInvoiePincipalAndInterest(selectedIdValues);
					// 下推开票申请单之后更新税务映射数据
					updateMakeInvoieInMapping(selectedIdValues);
					return "";
				} catch (Exception e1) {
					logger.error("开票后续操作出错，原因：" + e1.getMessage());
					e1.printStackTrace();
					return e1.getMessage();
				}
			}

			public void afterExec(Object obj) throws Exception {
				// 反馈信息
				String isSuccess = (String) obj;
				if (isSuccess.length() > 0) {
					MsgBox.showDetailAndOK(null, "更新开票单失败，请查看详细信息！", isSuccess
							.toString(), 5);
				} else {
					MsgBox.showInfo("更新开票单成功！");
				}
			}
		});
		dialog.show();
	}

	/**
	 * 开普票-开票申请
	 */
	@Override
	public void actionReqGen_actionPerformed(ActionEvent e) throws Exception {
		try {
			DeiUtil.isDei(getSelectedIdValues());
		} catch (Exception e4) {
			MsgBox.showInfo(e4.getMessage());
			SysUtil.abort();
		}
		super.actionReqGen_actionPerformed(e);
		// 检查选择的单据元素
		checkSelected();
		// 已选则的单据ID集合
		final ArrayList<?> selectedIdValues = getSelectedIdValues();
		// 2020-04-12线程休眠10s，用于开票申请单生成开票单-限额拆分
		try {
			if (selectedIdValues.size() <= 50) {
				Thread.sleep(30000);
			} else if (selectedIdValues.size() > 50
					&& selectedIdValues.size() <= 100) {
				Thread.sleep(60000);
			} else if (selectedIdValues.size() > 100
					&& selectedIdValues.size() <= 200) {
				Thread.sleep(100000);
			} else if (selectedIdValues.size() > 200) {
				Thread.sleep(150000);
			}
		} catch (InterruptedException eT) {
			logger.error("线程休眠失败：原因-" + eT.getMessage());
		}
		LongTimeDialog dialog = new LongTimeDialog(new Frame());
		dialog.setTitle("更新开票单");
		((JLabel) dialog.getContentPane().getComponent(1))
				.setText("正在更新开票单......");
		dialog.setLongTimeTask(new ILongTimeTask() {
			public Object exec() throws Exception {
				try {
					// 更新本利信息至开票单
					updateMakeInvoiePincipalAndInterest(selectedIdValues);
					// 下推开票申请单之后更新税务映射数据
					updateMakeInvoieInMapping(selectedIdValues);
					return "";
				} catch (Exception e1) {
					logger.error("开票后续操作出错，原因：" + e1.getMessage());
					e1.printStackTrace();
					return e1.getMessage();
				}
			}

			public void afterExec(Object obj) throws Exception {
				// 反馈信息
				String isSuccess = (String) obj;
				if (isSuccess.length() > 0) {
					MsgBox.showDetailAndOK(null, "更新开票单失败，请查看详细信息！", isSuccess
							.toString(), 5);
				} else {
					MsgBox.showInfo("更新开票单成功！");
				}
			}
		});
		dialog.show();
	}

	/**
	 * 开电票-开票申请
	 */
	@Override
	public void actionReqElectric_actionPerformed(ActionEvent e)
			throws Exception {
		try {
			DeiUtil.isDei(getSelectedIdValues());
		} catch (Exception e4) {
			MsgBox.showInfo(e4.getMessage());
			SysUtil.abort();
		}
		super.actionReqElectric_actionPerformed(e); //检查选择的单据元素
		
		  checkSelected();
		    final ArrayList<?> selectedIdValues = getSelectedIdValues();
		    try {
		      if (selectedIdValues.size() <= 50) {
		        Thread.sleep(30000L);
		      } else if (selectedIdValues.size() > 50 && selectedIdValues.size() <= 100) {
		        Thread.sleep(60000L);
		      } else if (selectedIdValues.size() > 100 && selectedIdValues.size() <= 200) {
		        Thread.sleep(100000L);
		      } else if (selectedIdValues.size() > 200) {
		        Thread.sleep(150000L);
		      } 
		    } catch (InterruptedException eT) {
		      logger.error("线程休眠失败：原因-"+eT.getMessage());
		    } 
		    LongTimeDialog dialog = new LongTimeDialog(new Frame());
		    dialog.setTitle("更新开票单");
		    ((JLabel)dialog.getContentPane().getComponent(1)).setText("正在更新开票单......");
		    dialog.setLongTimeTask(new ILongTimeTask() {
		          public Object exec() throws Exception {
		            try {
		              MakeInvoiceReqListUICTEx.this.updateMakeInvoiePincipalAndInterest(selectedIdValues);
		              MakeInvoiceReqListUICTEx.this.updateMakeInvoieInMapping(selectedIdValues);
		              return "";
		            } catch (Exception e1) {
		              MakeInvoiceReqListUICTEx.logger.error("开票后续操作出错，原因："+e1.getMessage());
		              e1.printStackTrace();
		              return e1.getMessage();
		            } 
		          }
		          
		          public void afterExec(Object obj) throws Exception {
		            String isSuccess = (String)obj;
		            if (isSuccess.length() > 0) {
		              MsgBox.showDetailAndOK(null, "更新开票单失败，请查看详细信息！", isSuccess.toString(), 5);
		            } else {
		              MsgBox.showInfo("更新开票单成功！");
		            } 
		          }
		        });
		    dialog.show();
		/**
		 * 历史本利信息更新
		 * 
		 * @author weishengli
		 * @date 2021-03-10
		
		ArrayList<String> selectedIdValues = new ArrayList<String>();
		// 查询本利信息为空的开票申请单信息
		StringBuffer sql = new StringBuffer(
				"SELECT FID FROM T_IM_MakeInvoiceReq WHERE FID IN ( ")
				.append(
						" SELECT FSrcObjectID FROM T_BOT_RELATION WHERE FDestObjectID IN (")
				.append("		SELECT ").append("			FMakeInvoiceID  ").append(
						"		FROM ").append("			T_IM_MakeInvoiceEntry  ").append(
						"	    WHERE").append("			CFInterest = 0  ")
				// .append("			AND CFPrincipal =0 ")
				.append("      )").append(");");
		IRowSet rowSet = SQLExecutorFactory.getRemoteInstance(sql.toString())
				.executeSQL();
		while (rowSet.next()) {
			selectedIdValues.add(rowSet.getString("FID"));
		}
		// 更新本利信息至开票单
		updateMakeInvoiePincipalAndInterest(selectedIdValues);
		*/
	}

	/**
	 * 更新税务数据映射（增加开票信息）
	 * 
	 * @param selectedIdValues
	 * @throws BOSException
	 * @throws EASBizException
	 */
	private void updateMakeInvoieInMapping(ArrayList<?> selectedIdValues)
			throws BOSException, EASBizException {
		for (int i = 0; i < selectedIdValues.size(); i++) {
			// 中间映射数据（分录）
			InvoiceMappingMoreInvoiceEntryCollection invoiceMappingCollection = InvoiceMappingMoreInvoiceEntryFactory
					.getRemoteInstance()
					.getInvoiceMappingMoreInvoiceEntryCollection(
							"select *,parent.* where InvoiceReqID = '"
									+ selectedIdValues.get(i) + "'");
			// 过滤条件
			EntityViewInfo entityViewInfo = new EntityViewInfo();
			// 过滤器
			FilterInfo filterInfo = new FilterInfo();
			// 源对象ID
			FilterItemInfo srcObjId = new FilterItemInfo("srcObjectID",
					selectedIdValues.get(i));
			// 对象添加
			filterInfo.getFilterItems().add(srcObjId);
			entityViewInfo.setFilter(filterInfo);
			// 查询到的上下有关系集合
			BOTRelationCollection botpCollection = BOTRelationFactory
					.getRemoteInstance().getCollection(entityViewInfo);
			if (botpCollection.size() > 0
					&& invoiceMappingCollection.size() > 0) {
				// 属性对照：基本映射&父对象
				InvoiceMappingMoreInvoiceEntryInfo tempInfo = invoiceMappingCollection
						.get(0);
				InvoiceMappingInfo parent = tempInfo.getParent();
				// 清空分录
				InvoiceMappingMoreInvoiceEntryCollection immiec = new InvoiceMappingMoreInvoiceEntryCollection();
				// 创建分录
				for (int j = 0; j < botpCollection.size(); j++) {
					InvoiceMappingMoreInvoiceEntryInfo tempEntryInfo = new InvoiceMappingMoreInvoiceEntryInfo();
					// 开票申请单ID
					tempEntryInfo.setInvoiceReqID(tempInfo.getInvoiceReqID());
					// 开票申请单创建时间
					tempEntryInfo.setInvoiceReqCreatTime(tempInfo
							.getInvoiceReqCreatTime());
					// 开票单ID
					tempEntryInfo.setInvoiceID(botpCollection.get(j)
							.getDestObjectID());
					// 开票单创建时间
					tempEntryInfo.setInvoiceCreatTime(new Date());
					// 添加到分录
					immiec.add(tempEntryInfo);
				}
				parent.getMoreInvoiceEntry().addCollection(immiec);
				// 设置当前状态
				parent.setCurrentStatus(InvoiceTypeEnum.CREAT_INVOICE);// 当前状态·
																		// 已生成开票单
				InvoiceMappingFactory.getRemoteInstance().update(
						new ObjectStringPK(parent.getId().toString()), parent);
			}
		}
	}

	/**
	 * 更新开票单中的本利信息-添加合同信息（2020-05-29）
	 * 
	 * @param selectedIdValues
	 *            所选ID
	 * @throws BOSException
	 * @throws EASBizException
	 */
	private void updateMakeInvoiePincipalAndInterest(
			ArrayList<?> selectedIdValues) throws EASBizException, BOSException {
		// 加载接口配置信息（编码唯一）
		BizInterfaceConfigInfo bizInterfaceConfigInfo = BizInterfaceConfigFactory
				.getRemoteInstance().getBizInterfaceConfigInfo(
						"where interfaceNumber = 'BIZ_INTER_KP'");
		// 判断EAS系统中接口是否已做配置-区分新旧版本开票接口
		if (bizInterfaceConfigInfo != null) {
			if (bizInterfaceConfigInfo.isIsNewInvoice()) {
				newUpdateMakeInvoice(selectedIdValues);
			} else {
				oldUpdateMakeInvoice(selectedIdValues);
			}
		}
	}

	/**
	 * 新版本更新开票单相关信息
	 * 
	 * @param selectedIdValues
	 * @throws BOSException
	 * @throws BOSException
	 * @throws EASBizException
	 * @throws EASBizException
	 */
	private void newUpdateMakeInvoice(ArrayList<?> selectedIdValues)
			throws BOSException, EASBizException {
		for (int i = 0; i < selectedIdValues.size(); i++) {
			System.out.println("第" + i + "条开始更新......");
			try {
				/*
				 * 查询开票申请单对应的所有开票单
				 */
				// 过滤条件
				EntityViewInfo entityViewInfo = new EntityViewInfo();
				// 过滤器
				FilterInfo filterInfo = new FilterInfo();
				// 源对象ID
				FilterItemInfo srcObjId = new FilterItemInfo("srcObjectID",
						selectedIdValues.get(i));
				// 对象添加
				filterInfo.getFilterItems().add(srcObjId);
				entityViewInfo.setFilter(filterInfo);
				// 查询到的上下有关系集合
				BOTRelationCollection botpCollection = BOTRelationFactory
						.getRemoteInstance().getCollection(entityViewInfo);
				// 开票申请单信息
				MakeInvoiceReqCollection makeInvoiceReqCollection = MakeInvoiceReqFactory
						.getRemoteInstance().getMakeInvoiceReqCollection(
								"where id = '" + selectedIdValues.get(i) + "'");
				// 合同信息2020-05-29
				String contractNumber = "";
				String bizType = "";
				String costType = "";
				String bizSysNo = "";
				String periodNumber = "";
				// 开票任务ID
				String eleasingInvoiceId = "";
				String eleasingInvoiceType = "";
				String invoiceTypeExt = "";
				// 价税合计金额、本金金额、利息金额、资金计划对应ID
				BigDecimal priceIncludingTax = new BigDecimal("0");
				BigDecimal principal = new BigDecimal("0");
				BigDecimal interest = new BigDecimal("0");
				String planId = "";
				if (makeInvoiceReqCollection.size() > 0) {
					bizSysNo = makeInvoiceReqCollection.get(0).getSourceFunction();
					priceIncludingTax = makeInvoiceReqCollection.get(0)
							.getEntries().get(0).getPriceIncludingTax();
					// 分录中的本金和利息（判空处理，兼容线下）
					principal = makeInvoiceReqCollection.get(0).getEntries()
							.get(0).get("principal") == null ? new BigDecimal(
							"0") : makeInvoiceReqCollection.get(0).getEntries()
							.get(0).getBigDecimal("principal");
					interest = makeInvoiceReqCollection.get(0).getEntries()
							.get(0).get("interest") == null ? new BigDecimal(
							"0") : makeInvoiceReqCollection.get(0).getEntries()
							.get(0).getBigDecimal("interest");
					planId = makeInvoiceReqCollection.get(0).getEntries()
							.get(0).get("planId") == null ? " "
							: makeInvoiceReqCollection.get(0).getEntries().get(
									0).getString("planId");
					// 合同信息2020-05-29（判空处理，兼容线下）
					contractNumber = makeInvoiceReqCollection.get(0)
							.getEntries().get(0).get("contractNumber") == null ? ""
							: makeInvoiceReqCollection.get(0).getEntries().get(
									0).getString("contractNumber");
					bizType = makeInvoiceReqCollection.get(0).getEntries().get(
							0).get("bizType") == null ? ""
							: makeInvoiceReqCollection.get(0).getEntries().get(
									0).getString("bizType");
					costType = makeInvoiceReqCollection.get(0).getEntries()
							.get(0).get("costType") == null ? ""
							: makeInvoiceReqCollection.get(0).getEntries().get(
									0).getString("costType");
					periodNumber = makeInvoiceReqCollection.get(0).getEntries()
							.get(0).get("periodNumber") == null ? ""
							: makeInvoiceReqCollection.get(0).getEntries().get(
									0).getString("periodNumber");
					// 开票任务ID（判空处理，兼容线下）
					eleasingInvoiceId = makeInvoiceReqCollection.get(0).get(
							"oldEleasingInvoiceId") == null ? ""
							: makeInvoiceReqCollection.get(0).getString(
									"oldEleasingInvoiceId");
					eleasingInvoiceType = makeInvoiceReqCollection.get(0).get(
							"oldEleasingInvoiceType") == null ? ""
							: makeInvoiceReqCollection.get(0).getString(
									"oldEleasingInvoiceType");
					invoiceTypeExt = makeInvoiceReqCollection.get(0).get(
							"invoiceTypeExt") == null ? ""
							: makeInvoiceReqCollection.get(0).getString(
									"invoiceTypeExt");
				}
				/*
				 * 遍历开票单信息
				 */
				// 已拆分本利的金额
				BigDecimal alreadPrincipal = new BigDecimal("0");
				BigDecimal alreadInterest = new BigDecimal("0");
				for (int j = 0; j < botpCollection.size(); j++) {
					// 开票单
					MakeInvoiceInfo makeInvoiceInfo = MakeInvoiceFactory
							.getRemoteInstance()
							.getMakeInvoiceInfo(
									"where id = '"
											+ botpCollection.get(j)
													.getDestObjectID()
											+ "' and (isDelete <> 1 or isDelete is null)");
					if (makeInvoiceInfo != null) {
						MakeInvoiceEntryInfo miei = makeInvoiceInfo
								.getEntries().get(0);
						/**
						 * Step 1 ： 更新合同信息
						 */
						// 设置合同新2020-05-29
						miei.setString("planId", planId);
						miei.setString("costType", costType);
						miei.setString("contractNumber", contractNumber);
						// 合同相关的内容：是否出表，是否封包，资产包，项目
						if (contractNumber != null
								&& !"".equals(contractNumber)) {
							/*
							 * 合同
							 */
							TenantContractCollection tcc = TenantContractFactory
									.getRemoteInstance()
									.getTenantContractCollection(
											"where number = '" + contractNumber
													+ "' and islast = 1");
							if (tcc.size() > 0) {
								TenantContractInfo tci = tcc.get(0);
								// 是否封包
								if (tci.getPackageDate() != null) {
									miei.setString("isPackage", "1");
								} else {
									miei.setString("isPackage", "0");
								}
								// 是否出表
								if (tci.getExportDate() != null) {
									if (tci.getImportDate() != null) {
										miei.setString("isOutTable", "0");
									} else {
										miei.setString("isOutTable", "1");
									}
								} else {
									miei.setString("isOutTable", "0");
								}
								// 资产包
								if (tci.getPackageName() != null
										&& !"".equals(tci.getPackageName())) {
									/*
									 * 资产包
									 */
									GeneralAsstActTypeCollection gaatc = GeneralAsstActTypeFactory
											.getRemoteInstance()
											.getGeneralAsstActTypeCollection(
													"where number = '"
															+ tci
																	.getPackageName()
															+ "' and group.id = 'IBUAAAAAE5YF0s0M'");
									if (gaatc.size() > 0) {
										miei.put("packageName", gaatc.get(0));
									}
								}
							} else {
								// 合同未找到，则默认是否出表、是否封包均为“否”
								miei.setString("isPackage", "0");
								miei.setString("isOutTable", "0");
							}
							/*
							 * 项目
							 */
							GeneralAsstActTypeCollection gaatc = GeneralAsstActTypeFactory
									.getRemoteInstance()
									.getGeneralAsstActTypeCollection(
											"where number = '"
													+ contractNumber
													+ "' and group.id = 'IBUAAAAAE5AF0s0M'");
							if (gaatc.size() > 0) {
								miei.put("projectName", gaatc.get(0));
							}
						} else {
							// 无合同号，则默认是否出表、是否封包均为“否”
							miei.setString("isPackage", "0");
							miei.setString("isOutTable", "0");
						}
						miei.setString("periodNumber", periodNumber);
						miei.setString("bizType", bizType);
						// 更新合同新2020-05-29
						SelectorItemCollection scContract = new
						SelectorItemCollection(); scContract.add(new
						 SelectorItemInfo("costType")); scContract.add(new
						 SelectorItemInfo("contractNumber"));
						  scContract.add(new SelectorItemInfo("periodNumber"));
						  scContract.add(new SelectorItemInfo("bizType"));
						  scContract.add(new SelectorItemInfo("isPackage"));
						  scContract.add(new SelectorItemInfo("isOutTable"));
						  scContract.add(new SelectorItemInfo("projectName"));
						  scContract.add(new SelectorItemInfo("packageName"));
						  MakeInvoiceEntryFactory
						 .getRemoteInstance().updatePartial(miei, scContract);
						 
						/**
						 * Step 2 ：更新本利信息
						 */
						// 判断是否为最后一条，用来调整差异
						if (j == botpCollection.size() - 1) {// 最后一条的时候，
																// 本金和利息金额由总本利减去已拆分的金额
							// 计算拆分后的本金和利息（开票单分录）
							miei.setBigDecimal("principal",
									(principal == null ? new BigDecimal("0")
											: principal)
											.subtract(alreadPrincipal));
							miei.setBigDecimal("interest",
									(interest == null ? new BigDecimal("0")
											: interest)
											.subtract(alreadInterest));
							miei.setString("planId", planId);
							// 直接更新分录
							SelectorItemCollection sc = new SelectorItemCollection();
							sc.add(new SelectorItemInfo("principal"));
							sc.add(new SelectorItemInfo("interest"));
							sc.add(new SelectorItemInfo("planId"));
							MakeInvoiceEntryFactory.getRemoteInstance()
									.updatePartial(miei, sc);
						} else {// 不是最后一条，则按照比例进行拆分
							// 价税合计
							BigDecimal priceTaxTotal = makeInvoiceInfo
									.getPriceTaxTotal();
							// 判断价税合计与开票申请单之间的比例（保留两位，四舍五入）
							BigDecimal proportion = new BigDecimal("1");
							if (priceIncludingTax != null) {
								proportion = priceTaxTotal.divide(
										priceIncludingTax, 16,
										RoundingMode.HALF_UP);
							}
							// 计算拆分后的本金和利息（开票单分录）
							miei.setBigDecimal("principal",
									(principal == null ? new BigDecimal("0")
											: principal).multiply(proportion));
							miei.setBigDecimal("interest",
									(interest == null ? new BigDecimal("0")
											: interest).multiply(proportion));
							miei.setString("planId", planId);
							// 设置更新分录
							SelectorItemCollection sc = new SelectorItemCollection();
							sc.add(new SelectorItemInfo("principal"));
							sc.add(new SelectorItemInfo("interest"));
							sc.add(new SelectorItemInfo("planId"));
							MakeInvoiceEntryFactory.getRemoteInstance()
									.updatePartial(miei, sc);
							// 已拆分金额相加
							alreadPrincipal = alreadPrincipal.add(principal
									.multiply(proportion));
							alreadInterest = alreadInterest.add(interest
									.multiply(proportion));
						}
						/**
						 * Step 3 ： 更新开票单表头：开票任务ID，开票种类
						 */
						/*
						 * //设置开票任务***/
						  makeInvoiceInfo.setString("oldEleasingInvoiceId",
						  eleasingInvoiceId);
						  makeInvoiceInfo.setString("oldEleasingInvoiceType",
						  eleasingInvoiceType); SelectorItemCollection scHead =
						  new SelectorItemCollection(); //更新开票任务 
						  scHead.add(new
								  SelectorItemInfo("oldEleasingInvoiceId"));
						  scHead.add(new
										  SelectorItemInfo("sourceFunction"));
						  scHead.add(new
						  SelectorItemInfo("oldEleasingInvoiceType"));
						  scHead.add(new SelectorItemInfo("invoiceTypeExt"));
//						  MakeInvoiceFactory
//						  .getRemoteInstance().updatePartial(makeInvoiceInfo,
//						 scHead);
						 
						//						SelectorItemCollection scHead = new SelectorItemCollection();
						makeInvoiceInfo.setSourceFunction(bizSysNo);
						makeInvoiceInfo.setString("invoiceTypeExt", invoiceTypeExt);
						MakeInvoiceFactory.getRemoteInstance().updatePartial(makeInvoiceInfo, scHead);
						IncomeConfirmCacheTaskFacadeFactory.getRemoteInstance().debitMappingCache(makeInvoiceInfo);
					}
				}
				System.out.println("第" + i + "条成功！");
			} catch (Exception e) {
				System.out.println("第" + i + "条失败，原因："
						+ e.getLocalizedMessage() + "！");
			}
		}
	}

	/**
	 * 旧版本更新开票单相关信息
	 * 
	 * @param selectedIdValues
	 * @throws BOSException
	 * @throws EASBizException
	 */
	private void oldUpdateMakeInvoice(ArrayList<?> selectedIdValues)
			throws BOSException, EASBizException {
		for (int i = 0; i < selectedIdValues.size(); i++) {
			/*
			 * 查询开票申请单对应的所有开票单
			 */
			// 过滤条件
			EntityViewInfo entityViewInfo = new EntityViewInfo();
			// 过滤器
			FilterInfo filterInfo = new FilterInfo();
			// 源对象ID
			FilterItemInfo srcObjId = new FilterItemInfo("srcObjectID",
					selectedIdValues.get(i));
			// 对象添加
			filterInfo.getFilterItems().add(srcObjId);
			entityViewInfo.setFilter(filterInfo);
			// 查询到的上下有关系集合
			BOTRelationCollection botpCollection = BOTRelationFactory
					.getRemoteInstance().getCollection(entityViewInfo);
			// 开票申请单信息
			TaxSeparationCollection taxSeparationCollection = TaxSeparationFactory
					.getRemoteInstance().getTaxSeparationCollection(
							"where id = '" + selectedIdValues.get(i) + "'");
			// 合同信息2020-05-29
			String contractNumber = "";
			String bizType = "";
			String costType = "";
			String periodNumber = "";
			// 价税合计金额、本金金额、利息金额、资金计划对应ID
			BigDecimal priceIncludingTax = new BigDecimal("0");
			BigDecimal principal = new BigDecimal("0");
			BigDecimal interest = new BigDecimal("0");
			String planId = "";
			if (taxSeparationCollection.size() > 0) {
				priceIncludingTax = taxSeparationCollection.get(0).getEntries()
						.get(0).getPriceIncludingTax();
				// 分录中的本金和利息
				principal = taxSeparationCollection.get(0).getEntries().get(0)
						.getBigDecimal("principal");
				interest = taxSeparationCollection.get(0).getEntries().get(0)
						.getBigDecimal("interest");
				planId = taxSeparationCollection.get(0).getEntries().get(0)
						.getString("planId");
				// 合同信息2020-05-29
				contractNumber = taxSeparationCollection.get(0).getEntries()
						.get(0).getString("contractNumber");
				bizType = taxSeparationCollection.get(0).getEntries().get(0)
						.getString("bizType");
				costType = taxSeparationCollection.get(0).getEntries().get(0)
						.getString("costType");
				periodNumber = taxSeparationCollection.get(0).getEntries().get(
						0).getString("periodNumber");
			}
			/*
			 * 遍历开票单信息
			 */
			// 已拆分本利的金额
			BigDecimal alreadPrincipal = new BigDecimal("0");
			BigDecimal alreadInterest = new BigDecimal("0");
			for (int j = 0; j < botpCollection.size(); j++) {
				// 开票单
				MakeInvoiceInfo makeInvoiceInfo = MakeInvoiceFactory
						.getRemoteInstance()
						.getMakeInvoiceInfo(
								"where id = '"
										+ botpCollection.get(j)
												.getDestObjectID()
										+ "' and (isDelete <> 1 or isDelete is null)");
				if (makeInvoiceInfo != null) {
					// 判断是否为最后一条，用来调整差异
					if (j == botpCollection.size() - 1) {// 最后一条的时候，
															// 本金和利息金额由总本利减去已拆分的金额
						// 计算拆分后的本金和利息（开票单分录）
						MakeInvoiceEntryInfo miei = makeInvoiceInfo
								.getEntries().get(0);
						miei.setBigDecimal("principal", principal
								.subtract(alreadPrincipal));
						miei.setBigDecimal("interest", interest
								.subtract(alreadInterest));
						miei.setString("planId", planId);
						// 更新合同新2020-05-29
						miei.setString("costType", costType);
						miei.setString("contractNumber", contractNumber);
						// miei.setString("periodNumber", periodNumber);
						miei.setString("bizType", bizType);
						// 直接更新分录
						SelectorItemCollection sc = new SelectorItemCollection();
						sc.add(new SelectorItemInfo("principal"));
						sc.add(new SelectorItemInfo("interest"));
						sc.add(new SelectorItemInfo("planId"));
						// 更新合同新2020-05-29
						sc.add(new SelectorItemInfo("costType"));
						sc.add(new SelectorItemInfo("contractNumber"));
						sc.add(new SelectorItemInfo("periodNumber"));
						sc.add(new SelectorItemInfo("bizType"));
						MakeInvoiceEntryFactory.getRemoteInstance()
								.updatePartial(miei, sc);
					} else {// 不是最后一条，则按照比例进行拆分
						// 价税合计
						BigDecimal priceTaxTotal = makeInvoiceInfo
								.getPriceTaxTotal();
						// 判断价税合计与开票申请单直接的比例（保留两位，四舍五入）
						BigDecimal proportion = new BigDecimal("1");
						if (priceIncludingTax != null) {
							proportion = priceTaxTotal.divide(
									priceIncludingTax, 2, RoundingMode.HALF_UP);
						}
						// 计算拆分后的本金和利息（开票单分录）
						MakeInvoiceEntryInfo miei = makeInvoiceInfo
								.getEntries().get(0);
						miei.setBigDecimal("principal", principal
								.multiply(proportion));
						miei.setBigDecimal("interest", interest
								.multiply(proportion));
						miei.setString("planId", planId);
						// 更新合同新2020-05-29
						miei.setString("costType", costType);
						miei.setString("contractNumber", contractNumber);
						miei.setString("periodNumber", periodNumber);
						miei.setString("bizType", bizType);
						// 直接更新分录
						SelectorItemCollection sc = new SelectorItemCollection();
						sc.add(new SelectorItemInfo("principal"));
						sc.add(new SelectorItemInfo("interest"));
						sc.add(new SelectorItemInfo("planId"));
						// 更新合同新2020-05-29
						sc.add(new SelectorItemInfo("costType"));
						sc.add(new SelectorItemInfo("contractNumber"));
						sc.add(new SelectorItemInfo("periodNumber"));
						sc.add(new SelectorItemInfo("bizType"));
						MakeInvoiceEntryFactory.getRemoteInstance()
								.updatePartial(miei, sc);
						// 已拆分金额相加
						alreadPrincipal.add(principal.multiply(proportion));
						alreadInterest.add(interest.multiply(proportion));
					}
				}
			}
		}
	}
}
