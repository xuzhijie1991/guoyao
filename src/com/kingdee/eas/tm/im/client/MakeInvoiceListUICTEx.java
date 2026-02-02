package com.kingdee.eas.tm.im.client;

import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

import javax.servlet.http.HttpSession;
import javax.swing.JLabel;

import mondrian.rolap.BitKey.Big;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.methods.GetMethod;
import org.apache.commons.httpclient.methods.PostMethod;
import org.apache.log4j.Logger;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.google.gson.JsonObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.ctrl.common.util.DBUtil;
import com.kingdee.bos.ctrl.kdf.table.util.KDTableUtil;
import com.kingdee.bos.ctrl.swing.KDWorkButton;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.ObjectNotFoundException;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.dao.query.ISQLExecutor;
import com.kingdee.bos.dao.query.SQLExecutorFactory;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.sql.KSqlUtil;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.eas.base.permission.IPermission;
import com.kingdee.eas.base.permission.client.longtime.ILongTimeTask;
import com.kingdee.eas.base.permission.client.longtime.LongTimeDialog;
import com.kingdee.eas.basedata.master.cssp.PayInvoiceTypeEnum;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.CusParamCollection;
import com.kingdee.eas.custom.CusParamFactory;
import com.kingdee.eas.custom.bills.PreVerifyEntryCollection;
import com.kingdee.eas.custom.bills.PreVerifyFactory;
import com.kingdee.eas.custom.bills.PreVerifyInfo;
import com.kingdee.eas.custom.bizinterface.BizInterfaceConfigFactory;
import com.kingdee.eas.custom.bizinterface.BizInterfaceConfigInfo;
import com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingInfo;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingMoreInvoiceEntryFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingMoreInvoiceEntryInfo;
import com.kingdee.eas.custom.businessbills.InvoiceTypeEnum;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillCollection;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillFactory;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillInfo;
import com.kingdee.eas.custom.businessbills.SalesInvoiceBillEntryCollection;
import com.kingdee.eas.custom.businessbills.SalesInvoiceBillEntryFactory;
import com.kingdee.eas.custom.businessbills.SalesInvoiceBillFactory;
import com.kingdee.eas.custom.businessbills.SalesInvoiceBillInfo;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.gl.bizupdate.bills.BizInteractLogHelperFacadeFactory;
import com.kingdee.eas.custom.gl.bizupdate.bills.IBizInteractLogHelperFacade;
import com.kingdee.eas.custom.gl.bizupdate.bills.utils.BizInterfaceLogUtils;
import com.kingdee.eas.custom.gl.bizupdate.utils.BizUpdateUtils;
import com.kingdee.eas.custom.gl.dei.tool.DegitalElecInvoiceFacadeFactory;
import com.kingdee.eas.custom.gl.dei.util.DeiUtil;
import com.kingdee.eas.custom.util.GenerateVoucherTempUtil;
import com.kingdee.eas.fm.common.FMIsqlFacadeFactory;
import com.kingdee.eas.tm.im.MakeInvoiceCollection;
import com.kingdee.eas.tm.im.MakeInvoiceEntryCollection;
import com.kingdee.eas.tm.im.MakeInvoiceEntryFactory;
import com.kingdee.eas.tm.im.MakeInvoiceEntryInfo;
import com.kingdee.eas.tm.im.MakeInvoiceFactory;
import com.kingdee.eas.tm.im.MakeInvoiceInfo;
import com.kingdee.eas.tm.im.util.GenerateInvoiceMiddleBillUtil;
import com.kingdee.eas.tm.im.util.ResInvoice4EleasingInterfaceUtil;
import com.kingdee.eas.tm.im.util.moreThread.ITask;
import com.kingdee.eas.tm.im.util.moreThread.MultiThreadUtils;
import com.kingdee.eas.tm.im.util.moreThread.ResultBean;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.jdbc.rowset.IRowSet;


/**
 * 开票单ListUI扩展
 * @author weishengli
 * @date 2019.09.10
 * @description 标准产品·税务管理·开票单ListUI扩展
 */
public class MakeInvoiceListUICTEx extends MakeInvoiceListUI {

	/**
	 * 序列化串行标记
	 */
	private static final long serialVersionUID = -8594198186933138617L;
	//日志对象
	private static final Logger logger = CoreUIObject.getLogger(MakeInvoiceListUICTEx.class);
	//Eleasing接口重新回调*（2020.04.16）
	KDWorkButton btnRePostEleasing = new KDWorkButton();
	KDWorkButton btnRePostEleasing4CancelSuccess = new KDWorkButton();
	
	KDWorkButton btnPushXH = new KDWorkButton();
	
	KDWorkButton btnRepairAndPost = new KDWorkButton();
	KDWorkButton btnRepairOnly = new KDWorkButton();
	
	private void repairInvoice(ArrayList<?> selectedIdValues) throws Exception {
		repairInvoiceEntry(selectedIdValues);
		repairInvoiceHead(selectedIdValues);
	}
	
	private void repairInvoiceHead(ArrayList<?> selectedIdValues) throws Exception {
		List<String> paramList = new ArrayList<String>();
		StringBuilder sql = new StringBuilder();
    	sql.append(" /*dialect*/ ");
    	sql.append(" update i ");
    	sql.append(" set i.CFOldEleasingInvoiceId = r.CFOldEleasingInvoiceId ");
    	sql.append(" 		,i.CFOldEleasingInvoiceType = r.CFOldEleasingInvoiceType ");
    	sql.append(" 		,i.CFInvoiceTypeExt = r.CFInvoiceTypeExt ");
    	sql.append(" from T_IM_MakeInvoice i ");
    	sql.append(" inner join T_IM_MakeInvoiceReq r on r.FINVOICENO = i.FINVOICENO ");
    	sql.append(" where i.fid in ( ");
    	for(int k = 0; k < selectedIdValues.size(); k ++) {
    		String fid = (String)selectedIdValues.get(k);
    		paramList.add(fid);
    		if(k == 0) {
    			sql.append("?");
    		} else {
    			sql.append(",?");
    		}
    	}
    	sql.append(") ");
    	FMIsqlFacadeFactory.getRemoteInstance().executeSql(sql.toString(), paramList.toArray());
	}
	
	private void repairInvoiceEntry(ArrayList<?> selectedIdValues) throws Exception {
		List<String> paramList = new ArrayList<String>();
		StringBuilder sql = new StringBuilder();
    	sql.append(" /*dialect*/ ");
    	sql.append(" update ie ");
    	sql.append(" set ie.cfperiodnumber = re.cfperiodnumber ");
    	sql.append(" 		,ie.cfcosttype = re.cfcosttype  ");
    	sql.append(" 		,ie.cfbiztype = re.cfbiztype  ");
    	sql.append(" 		,ie.cfcontractnumber = re.cfcontractnumber  ");
    	sql.append(" 		,ie.cfprincipal = re.cfprincipal  ");
    	sql.append(" 		,ie.cfinterest = re.cfinterest ");
    	sql.append(" 		,ie.CFISOUTTABLE = re.CFISOUTTABLE ");
    	sql.append(" 		,ie.CFISPACKAGE = re.CFISPACKAGE ");
    	sql.append(" 		,ie.CFPROJECTNAMEID = T.FID  ");
    	sql.append(" from T_IM_MakeInvoiceentry ie ");
    	sql.append(" inner join T_IM_MakeInvoice i on ie.fmakeinvoiceid=i.fid ");
    	sql.append(" inner join T_IM_MakeInvoiceReq r on r.FINVOICENO = i.FINVOICENO ");
    	sql.append(" inner join T_IM_MakeInvoiceReqentry re on re.fparentid = r.fid ");
    	sql.append(" inner join T_BD_GeneralAsstActType T on re.CFCONTRACTNUMBER =T.fnumber ");
    	sql.append(" where i.fid in ( ");
    	for(int k = 0; k < selectedIdValues.size(); k ++) {
    		String fid = (String)selectedIdValues.get(k);
    		paramList.add(fid);
    		if(k == 0) {
    			sql.append("?");
    		} else {
    			sql.append(",?");
    		}
    	}
    	sql.append(") ");
    	FMIsqlFacadeFactory.getRemoteInstance().executeSql(sql.toString(), paramList.toArray());
	}
	/**
	 * UI构造
	 * @throws Exception
	 */
	public MakeInvoiceListUICTEx() throws Exception {
		super();
		//基础属性设置-添加权限控制-2020.04.17
		btnRePostEleasing.setVisible(true);
		btnRePostEleasing.setEnabled(true);
		//tblMain.getColumn("principal").getStyleAttributes().setNumberFormat("###,##0.00");
		//tblMain.getColumn("interest").getStyleAttributes().setNumberFormat("###,##0.00");
		/*if(SysContext.getSysContext().getCurrentStorageUnit() != null){
		    IPermission iPermission = com.kingdee.eas.base.permission.PermissionFactory.getRemoteInstance();			
		    IObjectPK userPk = new ObjectUuidPK(SysContext.getSysContext().getCurrentUserInfo().getId());
		    IObjectPK orgPk = new ObjectUuidPK(SysContext.getSysContext().getCurrentStorageUnit().getId());			
		    boolean isHavePermiss = iPermission.hasFunctionPermission(userPk, orgPk, "backToEeleasing");//第三个参数为权限项编码
		    if(isHavePermiss == true){
		    	btnRePostEleasing.setVisible(true);
				btnRePostEleasing.setEnabled(true);
		    }
		}	*/
		btnRePostEleasing.setName("btnRePostEleasing");
		btnRePostEleasing.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
		btnRePostEleasing.setText("开票回传");
		//按钮监听
		btnRePostEleasing.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				//选择的单据元素
				checkSelected();
				LongTimeDialog  dialog = new LongTimeDialog(new Frame());
				dialog.setTitle("开票信息回传");
				((JLabel)dialog.getContentPane().getComponent(1)).setText("正在回传相应开票信息......");
				dialog.setLongTimeTask(new ILongTimeTask() {
					public Object exec() throws Exception {
						ArrayList<?> selectedIdValues = getSelectedIdValues();
						StringBuffer errorMsg = new StringBuffer();
//						try {
//							//封装回传数据
//							JSONObject resData = packageResponseData(selectedIdValues);
//							JSONArray array = resData.getJSONArray("data");
//							if(array != null && array.size() > 0){
//								new BizInterfaceLogUtils().interfaceEntrance(null, bizSysNo, bizMethodNo, transNo, resData.toJSONString(), 5);
////								InvoiceIntefaceLogFactory.getRemoteInstance().callEleasingInterfaceRes(resData.toJSONString());
//							}else{
//								errorMsg.append("部分开票单不属于Eleasing接口流程单据，不可用于回传，请检查。");
//							}
//							/*
//							 * 线路三：映射开票结果到中间数据表
//							 * @author&date weishengli&2019-11-15
//							 */
//							//id_hasPDF
//							//kevin xu 2022-07-10 below 
//							ArrayList<String> aclIds_hasPDF=new ArrayList<String>();
//							for (Object awjo:array)
//								if (awjo instanceof JSONObject)
//									if (((JSONObject)awjo).containsKey("id_hasPDF"))
//										aclIds_hasPDF.add(((JSONObject)awjo).getString("id_hasPDF"));
//							updateInvoiceMapping(aclIds_hasPDF);
//						} catch (Exception e) {
//							//捕获异常信息
//							errorMsg.append(e.getMessage());
//						}
						kpCallBack(selectedIdValues);
						return errorMsg;
					}
					public void afterExec(Object obj) throws Exception {
						//反馈信息
						StringBuffer isSuccess = (StringBuffer) obj;
						if (isSuccess.length() > 0) {
							MsgBox.showDetailAndOK(null, "部分开票信息回传失败，请查看详细信息！", isSuccess.toString(), 1);
						}else{
							MsgBox.showInfo("开票信息回传成功！");
						}
					}
				});
				dialog.show();
			}
		});
	
		// 作废成功
		btnRePostEleasing4CancelSuccess.setVisible(true);
		btnRePostEleasing4CancelSuccess.setEnabled(true);
		btnRePostEleasing4CancelSuccess.setName("btnRePostEleasing4CancelSuccess");
		btnRePostEleasing4CancelSuccess.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
		btnRePostEleasing4CancelSuccess.setText("作废成功回传");
		
		btnRePostEleasing4CancelSuccess.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				//选择的单据元素
				checkSelected();
				int result = MsgBox.showConfirm2("请确认所勾选的发票都已作废？");
				if (result != 0) {
					return;
				}
				LongTimeDialog  dialog = new LongTimeDialog(new Frame());
				dialog.setTitle("作废成功回传Eleasing系统");
				((JLabel)dialog.getContentPane().getComponent(1)).setText("正在回传作废成功信息......");
				dialog.setLongTimeTask(new ILongTimeTask() {
					public Object exec() throws Exception {
						ArrayList<?> selectedIdValues = getSelectedIdValues();
						StringBuffer errorMsg = new StringBuffer();
//						for(int i=0;i<selectedIdValues.size();i++){
//				    		try {
//								MakeInvoiceCollection rc = MakeInvoiceFactory.getRemoteInstance().getMakeInvoiceCollection("select *,entries.* where id='"+selectedIdValues.get(i).toString()+"'");
//								if(rc.size()>0){
//									String fid = rc.get(0).getId().toString();
//									String invoiceNumber = rc.get(0).getInvoiceNo();
//									String contractNumber = rc.get(0).getEntries().get(0).getString("contractNumber");
//									InvoiceMappingMoreInvoiceEntryInfo imi = InvoiceMappingMoreInvoiceEntryFactory.getRemoteInstance().getInvoiceMappingMoreInvoiceEntryInfo("select *,parent.* where InvoiceID = '"+fid+"'");
//									InvoiceMappingInfo invoiceMappingInfo =imi.getParent() ;
//								    rc.get(0).setBoolean("isCancelSuccess", true);
//								    JSONObject data = new JSONObject();
//							    	JSONArray dataArray = new JSONArray();
//							    	JSONObject dataJson = new JSONObject();
//							    	dataJson.put("invoiceId", invoiceMappingInfo.getInvoiceTaskId());//开票任务ID
//							    	dataJson.put("contractNumber",contractNumber );//合同号
//							    	dataJson.put("taskType","TOVOID");//开票种类·收据 固定值TOVOID
//							    	dataJson.put("taskStatus", "success");//状态
//							    	dataJson.put("invoiceNumber",invoiceNumber);
//							    	dataJson.put("amount", "");//含税总金额
//							    	dataJson.put("principal", "");//含税本金，收据不拆本息
//							    	dataJson.put("interest", "");//含税利息，收据不拆本息
//							    	dataJson.put("downloadUrl","");//发票预览地址
//							    	dataJson.put("remark", "");
//							    	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//							    	//回传时间2020-07-01
//							    	dataJson.put("invoiceTime", sdf.format(new Date()));
//							    	//数组赋值
//							    	dataArray.add(dataJson);
//							    	//数据
//							    	data.put("isCancelSuccess", true);
//							    	data.put("data", dataArray);
//									 InvoiceIntefaceLogFactory.getRemoteInstance().callEleasingInterfaceRes(JSON.toJSONString(data));
//								}
//							} catch (Exception e) {
//								errorMsg.append(e.getMessage());
//							} 
//				    	}
						zfCallBack(selectedIdValues);
						return errorMsg;
					}
					public void afterExec(Object obj) throws Exception {
						//反馈信息
						StringBuffer isSuccess = (StringBuffer) obj;
						if (isSuccess.length() > 0) {
							MsgBox.showDetailAndOK(null, "部分开票信息回传失败，请查看详细信息！", isSuccess.toString(), 1);
						}else{
							MsgBox.showInfo("作废成功回传Eleasing成功！");
						}
					}
				});
				dialog.show();
			}
		});
		btnPushXH.setVisible(true);
		btnPushXH.setEnabled(true);
		btnPushXH.setName("btnPushXH");
		btnPushXH.setText("推送红字确认单(数电)");
		btnPushXH.setIcon(EASResource.getIcon("imgTbtn_addmapping"));
		btnPushXH.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				pushXHFun();
			}
		});
		
		// 修复及回传
		btnRepairAndPost.setVisible(true);
		btnRepairAndPost.setEnabled(true);
		btnRepairAndPost.setName("btnRepairAndPost");
		btnRepairAndPost.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
		btnRepairAndPost.setText("修复及回传");
		//按钮监听
		btnRepairAndPost.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				//选择的单据元素
				checkSelected();
				LongTimeDialog  dialog = new LongTimeDialog(new Frame());
				dialog.setTitle("开票信息修复及回传Eleasing系统");
				((JLabel)dialog.getContentPane().getComponent(1)).setText("正在处理相应开票信息......");
				dialog.setLongTimeTask(new ILongTimeTask() {
					public Object exec() throws Exception {
						ArrayList<?> selectedIdValues = getSelectedIdValues();
						StringBuffer errorMsg = new StringBuffer();
						try {
							//修复开票数据
							repairInvoice(selectedIdValues);
							//封装回传数据
//							JSONObject resData = packageResponseData(selectedIdValues);
//							JSONArray array = resData.getJSONArray("data");
//							if(array != null && array.size() > 0){
//								InvoiceIntefaceLogFactory.getRemoteInstance().callEleasingInterfaceRes(resData.toJSONString());
//							}else{
//								errorMsg.append("部分开票单不属于Eleasing接口流程单据，不可用于回传，请检查。");
//							}
//							/*
//							 * 线路三：映射开票结果到中间数据表
//							 * @author&date weishengli&2019-11-15
//							 */
//							//id_hasPDF
//							//kevin xu 2022-07-10 below 
//							ArrayList<String> aclIds_hasPDF=new ArrayList<String>();
//							for (Object awjo:array)
//								if (awjo instanceof JSONObject)
//									if (((JSONObject)awjo).containsKey("id_hasPDF"))
//										aclIds_hasPDF.add(((JSONObject)awjo).getString("id_hasPDF"));
//							updateInvoiceMapping(aclIds_hasPDF);
							kpCallBack(selectedIdValues);
						} catch (Exception e) {
							//捕获异常信息
							errorMsg.append(e.getMessage());
						}
						return errorMsg;
					}
					public void afterExec(Object obj) throws Exception {
						//反馈信息
						StringBuffer isSuccess = (StringBuffer) obj;
						if (isSuccess.length() > 0) {
							MsgBox.showDetailAndOK(null, "部分开票信息回传失败，请查看详细信息！", isSuccess.toString(), 1);
						}else{
							MsgBox.showInfo("开票信息回传Eleasing成功！");
						}
						tblMain.refresh();
					}
				});
				dialog.show();
			}
		});
		
		// 仅修复
		btnRepairOnly.setVisible(true);
		btnRepairOnly.setEnabled(true);
		btnRepairOnly.setName("btnRepairOnly");
		btnRepairOnly.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
		btnRepairOnly.setText("仅修复");
		//按钮监听
		btnRepairOnly.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				//选择的单据元素
				checkSelected();
				LongTimeDialog  dialog = new LongTimeDialog(new Frame());
				dialog.setTitle("开票信息修复");
				((JLabel)dialog.getContentPane().getComponent(1)).setText("正在处理相应开票信息......");
				dialog.setLongTimeTask(new ILongTimeTask() {
					public Object exec() throws Exception {
						ArrayList<?> selectedIdValues = getSelectedIdValues();
						StringBuffer errorMsg = new StringBuffer();
						try {
							//修复开票数据
							repairInvoice(selectedIdValues);
						} catch (Exception e) {
							//捕获异常信息
							errorMsg.append(e.getMessage());
						}
						return errorMsg;
					}
					public void afterExec(Object obj) throws Exception {
						//反馈信息
						StringBuffer isSuccess = (StringBuffer) obj;
						if (isSuccess.length() > 0) {
							MsgBox.showDetailAndOK(null, "部分开票信息修复失败，请查看详细信息！", isSuccess.toString(), 1);
						}else{
							MsgBox.showInfo("开票信息修复成功！");
						}
						tblMain.refresh();
					}
				});
				dialog.show();
			}
		});
	}
		private void pushXHFun() {
			// TODO Auto-generated method stub
			final int[] selectedRows = KDTableUtil.getSelectedRows(this.tblMain);
			if (selectedRows.length == 0) {
				MsgBox.showInfo("请选择记录行");
				abort();
			}

			// 选择的单据元素
			LongTimeDialog dialog = new LongTimeDialog(new Frame());
			dialog.setTitle("推送红字确认单");
			((JLabel) dialog.getContentPane().getComponent(1))
					.setText("正在推送红字确认单......");
			dialog.setLongTimeTask(new ILongTimeTask() {
				public Object exec() throws Exception {
					JSONObject resultMsg = null;
					int totalCount = selectedRows.length;
					Set<String> billSet = new HashSet<String>();
					for (int i = 0; i < totalCount; i++) {
						int selerow = selectedRows[i];
						Object idObj = tblMain.getRow(selerow).getCell("id")
								.getValue();
						String billId = idObj.toString();
						billSet.add(billId);
					}
					resultMsg = DegitalElecInvoiceFacadeFactory.getRemoteInstance().redConfirm2XHFront(billSet);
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
	  /**
     * 初始化工具菜单栏（添加重新触发动作按钮）
     */
    @Override
	public void initUIToolBarLayout() {
		super.initUIToolBarLayout();
		this.toolBar.add(btnRePostEleasing);
		this.toolBar.add(btnRePostEleasing4CancelSuccess);
		this.toolBar.add(btnPushXH);
		this.toolBar.add(btnRepairAndPost);
		this.toolBar.add(btnRepairOnly);
	}
	
    @Override
    public void actionRedInvoice_actionPerformed(ActionEvent e)
    		throws Exception {
    	try {
			DeiUtil.isDei(getSelectedIdValues());
		} catch (Exception e4) {
			MsgBox.showInfo(e4.getMessage());
			SysUtil.abort();
		}
    	// TODO Auto-generated method stub
    	super.actionRedInvoice_actionPerformed(e);
    }
    
	/**
	 * 开票操作按钮Action
	 */
	@Override
	public void actionMakeInvoice_actionPerformed(ActionEvent e) throws Exception {
		try {
			DeiUtil.isDei(getSelectedIdValues());
		} catch (Exception e4) {
			MsgBox.showInfo(e4.getMessage());
			SysUtil.abort();
		}
		//System.out.println("密码解密："+KSqlUtil.decodePassword("ksqle:XSqvKYq5MI3/+uZh/qFI6iMtlxCXcoNZ"));
		super.actionMakeInvoice_actionPerformed(e);
		/*
		 * 开票操作完成之后（兼容多选操作）：
		 * 		线路一：生成销项开票单（预制证后续操作）
		 * 				1、获取当前开票单相关信息；
		 * 				2、使用开票单中有关于中间单据的信息；
		 * 				3、生成中间单据销项开票单；
		 * 		线路二：根据返回的信息回传业务系统
		 * 				1、调用业务系统接口；
		 * 				2、返回开票的相关信息；（发票号码，发票代码）
		 * 		线路三：映射到中间数据表中
		 * 				1、将开票结果以及对应的信息映射值中间记录
		 */
		//检查选择的单据元素
		checkSelected();
		//已选则的单据ID集合
		ArrayList<?> selectedIdValues = getSelectedIdValues();
		/*
		 * 异常信息分开捕获，相互流程之间不收影响
		 * @优化 2020.04.17
		 */
		try {
			/*
			 * 线路一：生成销项开票单（预制证）-暂时不启用，通过标准生成凭证动作
			 * @author&date weishengli&2019-10-24
			*/ 
			//creatSalseInvoide(selectedIdValues);
		} catch (Exception e1) {
			logger.info("生成销项开票单失败，请查看具体原因："+e1.getMessage());
		}
		try {
			/*
			 * 线路二：回传业务系统-开票结果
			 * @author&date weishengli&2019-11-15
			 */
			//封装回传数据
//			JSONObject resData = packageResponseData(selectedIdValues);
			
//			JSONArray array = resData.getJSONArray("data");
//			if(array != null && array.size() > 0){
////				InvoiceIntefaceLogFactory.getRemoteInstance().callEleasingInterfaceRes(resData.toJSONString());
//			}
			Map<String, JSONArray> map = BizUpdateUtils.newPackBill2024(null, selectedIdValues, "invoice");
			for (Entry<String, JSONArray> entry : map.entrySet()) {
	            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
	            String bizSysNo = entry.getKey();
	            logger.info("开票回传" + bizSysNo + "系统");
	            String data = entry.getValue().toJSONString();
//	            new BizInterfaceLogUtils().interfaceEntrance(null, bizSysNo, null, null, data, 6);
	            BizInteractLogHelperFacadeFactory.getRemoteInstance().deal(bizSysNo, null, null, data, 6);
			}
		} catch (Exception e2) {
			logger.info("回传业务系统失败，请查看具体原因："+e2.getMessage());
		}
		try {
			/*
			 * 线路三：映射开票结果到中间数据表
			 * @author&date weishengli&2019-11-15
			 */
			updateInvoiceMapping(selectedIdValues);
		} catch (Exception e3) {
			logger.info("映射开票结果失败，请查看具体原因："+e3.getMessage());
		}
	}
	
	/**
	 * 更新到中间映射数据
	 * @throws BOSException
	 * @throws EASBizException
	 * @author weishengli
	 * @param selectedIdValues 所选元素ID
	 * @throws BOSException 
	 * @throws EASBizException 
	 * @date 20191215
	 */
	private void updateInvoiceMapping(ArrayList<?> selectedIdValues) throws EASBizException, BOSException {
		//遍历List集合，进行后续操作
		for (int i = 0; i < selectedIdValues.size(); i++) {
			//检查标记
			boolean isCheck = true;
			try {
				InvoiceMappingMoreInvoiceEntryFactory.getRemoteInstance().getInvoiceMappingMoreInvoiceEntryInfo("where InvoiceID = '"+selectedIdValues.get(i)+"'");
			} catch (ObjectNotFoundException e) {
				isCheck = false;
			}
			//区分手工流程与接口流程
			if(isCheck){
				InvoiceMappingMoreInvoiceEntryInfo invoiceMappingInfo = InvoiceMappingMoreInvoiceEntryFactory.getRemoteInstance().getInvoiceMappingMoreInvoiceEntryInfo("where InvoiceID = '"+selectedIdValues.get(i)+"'");
				//中间映射数据表头
				InvoiceMappingInfo invoiceMappingParent = invoiceMappingInfo.getParent();
				//开票单信息
				MakeInvoiceInfo makeInvoiceInfo = MakeInvoiceFactory.getRemoteInstance().getMakeInvoiceInfo("select *,company.*,entries.* where id = '"+selectedIdValues.get(i)+"'");
				//非空且发票号不为空的时候
				if(makeInvoiceInfo!= null && makeInvoiceInfo.getInvoiceNo() != null && !"".equals(makeInvoiceInfo.getInvoiceNo())){
					//存在中间数据映射-接口传递
					if(invoiceMappingInfo != null){
						//更新状态·表头
						invoiceMappingParent.setCurrentStatus(InvoiceTypeEnum.INVOICED);//状态为已返回
						//更新字段
						SelectorItemCollection sc = new SelectorItemCollection();
						sc.add(new SelectorItemInfo("currentStatus"));
						//数据库更新
						InvoiceMappingFactory.getRemoteInstance().updatePartial(invoiceMappingParent, sc);
						//更新发票代码、发票号码、发票下载地址、开票完成时间
						invoiceMappingInfo.setInvoiceDone_Code(makeInvoiceInfo.getInvoiceNumber());
						invoiceMappingInfo.setInvoiceDone_Number(makeInvoiceInfo.getInvoiceNo());
						invoiceMappingInfo.setInvoiceDownloadURL(makeInvoiceInfo.getInvoiceUrl());
						invoiceMappingInfo.setInvoiceDoneCreatTime(new Date());
						//更新字段·分录
						SelectorItemCollection sc2 = new SelectorItemCollection();
						sc2.add(new SelectorItemInfo("InvoiceDone_Code"));
						sc2.add(new SelectorItemInfo("InvoiceDone_Number"));
						sc2.add(new SelectorItemInfo("InvoiceDownloadURL"));
						sc2.add(new SelectorItemInfo("InvoiceDoneCreatTime"));
						//数据库更新
						InvoiceMappingMoreInvoiceEntryFactory.getRemoteInstance().updatePartial(invoiceMappingInfo, sc2);
					}
				}
			}
		}
	}

	/**
	 * 封装回传业务系统的JSON数据
	 * @return 回传的数据
	 * @throws BOSException
	 * @throws EASBizException
	 * @author weishengli
	 * @param selectedIdValues 所选元素ID
	 * @throws BOSException 
	 * @throws EASBizException 
	 * @throws SQLException 
	 * @date 20191215
	 */
	private JSONObject packageResponseData(ArrayList<?> selectedIdValues) throws BOSException, EASBizException, SQLException {
		//加载接口配置信息（编码唯一）
		BizInterfaceConfigInfo bizInterfaceConfigInfo = BizInterfaceConfigFactory.getRemoteInstance().getBizInterfaceConfigInfo("where interfaceNumber = 'BIZ_INTER_KP'");
		//判断EAS系统中接口是否已做配置-区分新旧版本开票接口
		if (bizInterfaceConfigInfo != null) {
			if(bizInterfaceConfigInfo.isIsNewInvoice()){
				return newPackageResponseData(selectedIdValues);
			}else{
				return oldPackageResponseData(selectedIdValues);
			}
		}else{
			return null;
		}
	}

	/**
	 * 新版本回传
	 * @param selectedIdValues
	 * @return
	 * @throws BOSException 
	 * @throws BOSException
	 * @throws EASBizException 
	 * @throws EASBizException
	 * @throws SQLException 
	 * @throws SQLException
	 */
	private JSONObject newPackageResponseData(ArrayList<?> selectedIdValues) throws BOSException, EASBizException, SQLException {
		//请求数据
        JSONObject data = new JSONObject();
        //数组
		JSONArray dataArray = new JSONArray();
		//遍历List集合，进行后续操作
		for (int i = 0; i < selectedIdValues.size(); i++) {
			//开票单信息
			MakeInvoiceInfo makeInvoiceInfo = MakeInvoiceFactory.getRemoteInstance().getMakeInvoiceInfo("select *,company.*,entries.* where id = '"+selectedIdValues.get(i)+"'");
			//区分正常流程与接口流程
			boolean wbIsNotElecInvoice=PayInvoiceTypeEnum.ELECTRONICINVOICE!=makeInvoiceInfo.getInvoiceType();
			if(makeInvoiceInfo.getString("oldEleasingInvoiceId") != null && !"".equals(makeInvoiceInfo.getString("oldEleasingInvoiceId"))){
				//请求数据
				JSONObject dataJson = new JSONObject();
				//非空且发票号不为空的时候
				if(makeInvoiceInfo!= null 
						&& makeInvoiceInfo.getInvoiceNo() != null 
						&& !"".equals(makeInvoiceInfo.getInvoiceNo())						
						//2022-11-20 Kevin Xu 只对电子发票，排除专票和普票
						&& (wbIsNotElecInvoice
						//2022-07-08 luyl 增加方法判断发票url中，是否已经生成发票文件
						|| isGeneratePdf(makeInvoiceInfo.getInvoiceUrl())
						)
					){
					
						//开票单分录信息
						MakeInvoiceEntryInfo makeInvoiceEntryInfo = makeInvoiceInfo.getEntries().get(0);
						//查询分录数据
						String sql = "SELECT CFContractNumber FROM T_IM_MakeInvoiceEntry WHERE FID = '"+makeInvoiceEntryInfo.getId().toString()+"'";
						IRowSet rs = SQLExecutorFactory.getRemoteInstance(sql).executeSQL();
						while (rs.next()) {
							dataJson.put("contractNumber", rs.getString("CFContractNumber"));//合同号
						}
						dataJson.put("id_hasPDF", selectedIdValues.get(i));
						dataJson.put("invoiceId", makeInvoiceInfo.getString("oldEleasingInvoiceId") );//开票任务ID
						dataJson.put("taskType",makeInvoiceInfo.getString("oldEleasingInvoiceType"));//开票种类
						dataJson.put("taskStatus", "success");//开票状态
						//开票时间
						SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
						Date invoiceDate = makeInvoiceInfo.getInvoiceDate();
						if(invoiceDate != null){
							dataJson.put("invoiceTime", sdf.format(invoiceDate));//开票任务ID
						}
						//如果是红冲发票，则回传蓝字发票信息，否则，是正常的发票信息2020-02-20
						if(makeInvoiceInfo.getBlueVoiceNum() != null){
							dataJson.put("invoiceNumber",makeInvoiceInfo.getBlueVoiceNum());
						}else{
							dataJson.put("invoiceNumber",makeInvoiceInfo.getInvoiceNo());
						}
						dataJson.put("amount",makeInvoiceInfo.getPriceTaxTotal().abs());//含税总金额
						dataJson.put("interest",(makeInvoiceEntryInfo.get("interest")==null?BigDecimal.ZERO:(BigDecimal)makeInvoiceEntryInfo.get("interest")).abs());
						dataJson.put("principal",(makeInvoiceEntryInfo.get("principal")==null?BigDecimal.ZERO:(BigDecimal)makeInvoiceEntryInfo.get("principal")).abs() );
						dataJson.put("downloadUrl",makeInvoiceInfo.getInvoiceUrl());//发票预览地址
//						dataJson.put("downloadUrl_odf",makeInvoiceInfo.getSnapShotUrl());//发票预览地址
						dataJson.put("remark", "");
					}
				//数组赋值
				dataArray.add(dataJson);
			}
		}
		 //数据
        data.put("data", dataArray);
        //返回
		return data;
	}
	private void vStep(String psStep)
	{
		rms_errorAt_downloadPDF=psStep;
	}
	
	private boolean downloadFromUrl_returnsTrue(String psURL,String psLocalFilePath)
	{
	//called by isGeneratePdf  kevin xu 2022-11-22
			//孟东的客户端用这个总是失败，所以给他换个特供版
			//参考com.kingdee.eas.tm.im.util doGet
		
			return true;
	}
	public static boolean downloadFromUrl_InOneStep(String psUrl,String psLocalFilePath) 
	{  
		//called by isGeneratePdf  kevin xu 2022-07-09 below 
		//https://blog.csdn.net/u013727805/article/details/119487707
		long rlFileSize=0;
		File file=null;
		boolean rbFileGenerated=false;
        try {
        	file=new File(psLocalFilePath);
        	URL url=new URL(psUrl);
        	org.apache.commons.io.FileUtils.copyURLToFile(url, file);
        	rlFileSize=file.length();
        //	long ln=org.apache.commons.io.FileUtils.sizeOfDirectory(file);
        	if (rlFileSize>10240)
        		rbFileGenerated= true;
        } catch (Exception e) {  
            return false;
        } finally
        {
        	file.delete();
        }
        return rbFileGenerated;  
    }
	private String rms_errorAt_downloadPDF="";
	private boolean downloadFromUrl_stepped(String psURL,String psLocalFilePath)
	{
		long rlFileSize=0;
		File file=null;
		boolean rbFileGenerated=false;
		File storeFile = null;
		FileOutputStream output=null;
		rms_errorAt_downloadPDF="";
        try {
			storeFile = new File(psLocalFilePath);
        	vStep("new http and method");
            HttpClient httpClient = new HttpClient();
        	GetMethod get = new GetMethod(psURL);
        	vStep("execute method");
            int i = httpClient.executeMethod(get);
            vStep("try 200");
            
            if (200 == i)
            {
            	vStep("new file");
            	storeFile = new File(psLocalFilePath);
            	vStep("output file "+psLocalFilePath);
            	output = new FileOutputStream(storeFile);
                vStep("write response body");
                  // 得到网络资源的字节数组,并写入文件                          
                  output.write(get.getResponseBody());
                  vStep("measure length");
              	rlFileSize=storeFile.length();
                //	long ln=org.apache.commons.io.FileUtils.sizeOfDirectory(file);
	        	if (rlFileSize>10240)
	        		rbFileGenerated= true;                                      
            }
            else
            	System.out.println("error at download PDF of MakeInvoiceList, result code is not 200 insteadof "+i);
        } catch (Exception e) {
        	System.out.println("error at download PDF of MakeInvoiceList "+rms_errorAt_downloadPDF);
            return false;
        } finally
        {
    		try{
    			if (storeFile!=null)
    				storeFile.delete();	
    			if (output!=null)
    				output.close(); 	        			
    		}catch (Exception e)
    		{
    			
    		}	
        }
        return rbFileGenerated;  
	}
	

	private boolean isGeneratePdf(String invoiceUrl) {
		// TODO Auto-generated method stub
		// 2022-07-08 luyl
		// 根据传入url，下载pdf并判断，如果文件小于10k，则表示发票文件未生成
		// 测试链接如下:
		// https://api.piaozone.com/m5/download/img/pdffile?fileSno=3234420220517164304
		//kevin xu 2022-07-09 below
		if(invoiceUrl == null) return false;
		if (bSkipInvoicePDFSizeCheck())
			return true;
		int vnLastSignIndex=invoiceUrl.indexOf("=");
		String vsDisk="d:\\";//孟东的C盘不能写入，而我开发机没D盘
		if ("172_17_0_4".equalsIgnoreCase(System.getenv().get("COMPUTERNAME").toString()))
			vsDisk="c:\\";
		String vsFilePath=vsDisk+invoiceUrl.substring(vnLastSignIndex+1)+".pdf";
		//孟东的电脑C盘写还要额外权限
		boolean rb=downloadFromUrl_stepped(invoiceUrl,vsFilePath);
		return rb;
	}

	/**
	 * 旧版本回传
	 * @param selectedIdValues
	 * @return
	 * @throws BOSException
	 * @throws EASBizException
	 * @throws SQLException
	 */
	private JSONObject oldPackageResponseData(ArrayList<?> selectedIdValues)throws BOSException, EASBizException, SQLException {
		//请求数据
        JSONObject data = new JSONObject();
        //数组
		JSONArray dataArray = new JSONArray();
		//遍历List集合，进行后续操作
		for (int i = 0; i < selectedIdValues.size(); i++) {
			//检查标记
			boolean isCheck = true;
			try {
				InvoiceMappingMoreInvoiceEntryFactory.getRemoteInstance().getInvoiceMappingMoreInvoiceEntryInfo("where InvoiceID = '"+selectedIdValues.get(i)+"'");
			} catch (ObjectNotFoundException e) {
				isCheck = false;
			}
			//区分正常流程与接口流程
			if(isCheck){
				//中间映射数据（分录）
				InvoiceMappingMoreInvoiceEntryInfo invoiceMappingInfo = InvoiceMappingMoreInvoiceEntryFactory.getRemoteInstance().getInvoiceMappingMoreInvoiceEntryInfo("select *,parent.* where InvoiceID = '"+selectedIdValues.get(i)+"'");
				//开票单信息
				MakeInvoiceInfo makeInvoiceInfo = MakeInvoiceFactory.getRemoteInstance().getMakeInvoiceInfo("select *,company.*,entries.* where id = '"+selectedIdValues.get(i)+"'");
				//请求数据
				JSONObject dataJson = new JSONObject();
				//非空且发票号不为空的时候
				if(makeInvoiceInfo!= null && makeInvoiceInfo.getInvoiceNo() != null && !"".equals(makeInvoiceInfo.getInvoiceNo())){
					//存在中间数据映射-接口传递
					if(invoiceMappingInfo != null){
						//开票单分录信息（只有一条分录？）
						MakeInvoiceEntryInfo makeInvoiceEntryInfo = makeInvoiceInfo.getEntries().get(0);
						//查询分录数据
						String sql = "SELECT CFContractNumber FROM T_IM_MakeInvoiceEntry WHERE FID = '"+makeInvoiceEntryInfo.getId().toString()+"'";
						IRowSet rs = SQLExecutorFactory.getRemoteInstance(sql).executeSQL();
						while (rs.next()) {
							dataJson.put("contractNumber", rs.getString("CFContractNumber"));//合同号
						}
						//映射数据父对象
						InvoiceMappingInfo invoiceMappingParent = invoiceMappingInfo.getParent();
						dataJson.put("invoiceId", invoiceMappingParent.getInvoiceTaskId());//开票任务ID
						dataJson.put("taskType",getInvoiceBizType(invoiceMappingParent.getInvoiceType()));//开票种类
						dataJson.put("taskStatus", "success");//开票状态
						//开票时间
						SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
						Date invoiceDate = makeInvoiceInfo.getInvoiceDate();
						if(invoiceDate != null){
							dataJson.put("invoiceTime", sdf.format(invoiceDate));//开票任务ID
						}
						//dataJson.put("invoiceNumber",makeInvoiceInfo.getInvoiceNo());//如果是红冲发票，则回传蓝字发票信息，否则，是正常的发票信息2020-02-20
						if(makeInvoiceInfo.getBlueVoiceNum() != null){
							dataJson.put("invoiceNumber",makeInvoiceInfo.getBlueVoiceNum());
						}else{
							dataJson.put("invoiceNumber",makeInvoiceInfo.getInvoiceNo());
						}
						dataJson.put("amount",makeInvoiceInfo.getPriceTaxTotal().abs());//含税总金额
						dataJson.put("interest",(makeInvoiceEntryInfo.get("interest")==null?BigDecimal.ZERO:(BigDecimal)makeInvoiceEntryInfo.get("interest")).abs());
						dataJson.put("principal",(makeInvoiceEntryInfo.get("principal")==null?BigDecimal.ZERO:(BigDecimal)makeInvoiceEntryInfo.get("principal")).abs() );
						dataJson.put("downloadUrl",makeInvoiceInfo.getInvoiceUrl());//发票预览地址
						dataJson.put("remark", "");
					}
				}
				//数组赋值
				dataArray.add(dataJson);
			}
		}
		 //数据
        data.put("data", dataArray);
        //返回
		return data;
	}

	/**
	 * 生成销项开票单操作
	 * @param selectedIdValues	所选元素ID
	 * @throws BOSException
	 * @throws EASBizException
	 * @author weishengli
	 * @date 20191024
	 */
	private void creatSalseInvoide(ArrayList<?> selectedIdValues) throws BOSException, EASBizException {
		//遍历List集合，进行后续操作
		for (int i = 0; i < selectedIdValues.size(); i++) {
			//查询条件
			EntityViewInfo evi  = new EntityViewInfo();
			//过滤器
			FilterInfo  filter = new FilterInfo();
			filter.getFilterItems().add(new FilterItemInfo("id",selectedIdValues.get(i),CompareType.EQUALS));//ID过滤
			evi.setFilter(filter);
			//查询器
			evi.getSelector().add(new SelectorItemInfo("*"));
			evi.getSelector().add(new SelectorItemInfo("company.*"));
			evi.getSelector().add(new SelectorItemInfo("entries.*"));
			MakeInvoiceCollection makeInvoiceCollection = MakeInvoiceFactory.getRemoteInstance().getMakeInvoiceCollection(evi);//TODO 判断空值
			//发票类型（收据+发票）
			String invoiceTypeName = makeInvoiceCollection.get(0).getInvoiceType().getAlias();
			if (invoiceTypeName != null && !"".equals(invoiceTypeName) && invoiceTypeName.contains("发票")) {//发票内容
				logger.info(">>> 生成销项开票单--START <<<");
				//获取需要生成的销项开票单对象·内存中
				SalesInvoiceBillInfo generateInvoiceMiddleBill = new GenerateInvoiceMiddleBillUtil().generateInvoiceMiddleBill(SalesInvoiceBillInfo.class,makeInvoiceCollection.get(0) , null);
				//判断是否已生成销项开票单（分录摘要信息）
				MakeInvoiceEntryCollection entries = makeInvoiceCollection.get(0).getEntries();
				boolean isNeedCreatSalseInvoice = true;
				for (int j = 0; j < entries.size(); j++) {
					MakeInvoiceEntryInfo entryInfo = entries.get(j);
					//摘要信息不同，则需要生成
					if (entryInfo.getProduceName()  != null && !"".equals(entryInfo.getProduceName()) && generateInvoiceMiddleBill != null ) {
						SalesInvoiceBillEntryCollection entryCollection = SalesInvoiceBillEntryFactory.getRemoteInstance().getSalesInvoiceBillEntryCollection("where descripiton = '"+entryInfo.getProduceName()+"'");
						if (entryCollection.size() > 0) {
							isNeedCreatSalseInvoice = false;
						}else{
							isNeedCreatSalseInvoice = true;
						}
					}else{
						isNeedCreatSalseInvoice = false;
					}
				}
				//销项开票单
				if (generateInvoiceMiddleBill != null && isNeedCreatSalseInvoice) {
					//销项开票单保存
					SalesInvoiceBillFactory.getRemoteInstance().save(generateInvoiceMiddleBill);
				}else{
					logger.info("是否需要生成销项开票单："+isNeedCreatSalseInvoice);
				}
				logger.info(">>> 生成销项开票单--END <<<");
			}else if(invoiceTypeName != null && !"".equals(invoiceTypeName) && invoiceTypeName.contains("收据")){//收据内容
				logger.info(">>> 生成收据打印单--START <<<");
				//获取需要生成的销项开票单对象·内存中
				ReceiptPrintingBillInfo receiptPrintingBill = new GenerateInvoiceMiddleBillUtil().generateInvoiceMiddleBill(ReceiptPrintingBillInfo.class,makeInvoiceCollection.get(0) , null);
				//判断是否已生成销项开票单（分录摘要信息）
				MakeInvoiceEntryCollection entries = makeInvoiceCollection.get(0).getEntries();
				boolean isNeedCreatReceiptPrint= true;
				for (int j = 0; j < entries.size(); j++) {
					MakeInvoiceEntryInfo entryInfo = entries.get(j);
					//摘要信息不同，则需要生成
					if (entryInfo.getProduceName()  != null && !"".equals(entryInfo.getProduceName()) && receiptPrintingBill != null ) {
						ReceiptPrintingBillCollection receiptPrintingBillCollection = ReceiptPrintingBillFactory.getRemoteInstance().getReceiptPrintingBillCollection("where descripiton = '"+entryInfo.getProduceName()+"'");
						if (receiptPrintingBillCollection.size() > 0) {
							isNeedCreatReceiptPrint = false;
						}else{
							isNeedCreatReceiptPrint = true;
						}
					}else{
						isNeedCreatReceiptPrint = false;
					}
				}
				//收据打印单
				if (receiptPrintingBill != null && isNeedCreatReceiptPrint) {
					//销项开票单保存
					ReceiptPrintingBillFactory.getRemoteInstance().save(receiptPrintingBill);
				}else{
					logger.info("是否需要生成收据打印单："+isNeedCreatReceiptPrint);
				}
				logger.info(">>> 生成收据打印单--END <<<");
			}
		}
	}
	
	/**
	 * 界面重载
	 */
	@Override
	public void onLoad() throws Exception {
		super.onLoad();
		//initUpdateMakeInvoice();
		vCreateAisinoFolder();
		
	}
	


	@Override
	protected void refresh(ActionEvent e) throws Exception {
		//initUpdateMakeInvoice();
		super.refresh(e);
		
	}
	
	/**
	 * @throws BOSException
	 */
	@SuppressWarnings("all")
	private void initUpdateMakeInvoice() throws BOSException {		
		MakeInvoiceCollection makeInvoiceCollection = MakeInvoiceFactory.getRemoteInstance().getMakeInvoiceCollection();
		List<MakeInvoiceInfo> dateList = new ArrayList<MakeInvoiceInfo>();
		//将结果集转换为List
		for (int i = 0; i < makeInvoiceCollection.size(); i++) {
			dateList.add(makeInvoiceCollection.get(i));
		}
		//多任务处理
		if (dateList.size() > 0) {
			//创建多线程处理任务
			MultiThreadUtils<MakeInvoiceInfo> threadUtils = MultiThreadUtils.newInstance(20);
			ITask<ResultBean<String>, MakeInvoiceInfo> task = new UpdateMakeInvoiceTask();
			// 执行多线程处理，并返回处理结果
			ResultBean<List<ResultBean<String>>> resultBean = threadUtils.execute(dateList, null, task);
		}
	}
	
	/**
	 * 开票类型映射
	 * @param invoiceBizTypeStr
	 * @return
	 */
	private String getInvoiceBizType(String invoiceBizTypeStr) {
		//默认为开发票
		String invoiceBizTypeName = "INV";
		if ("开发票".equals(invoiceBizTypeStr)) {
			invoiceBizTypeName = "INV";
		}else if ("开收据".equals(invoiceBizTypeStr)) {
			invoiceBizTypeName = "REC";
		}else if ("撤销".equals(invoiceBizTypeStr)) {
			invoiceBizTypeName = "REVO";
		}else if ("红冲".equals(invoiceBizTypeStr)) {
			invoiceBizTypeName = "REDRU";
		}else if ("作废".equals(invoiceBizTypeStr)) {
			invoiceBizTypeName = "TOVOID";
		}
		return invoiceBizTypeName;
	}

	private void vCreateAisinoFolder()
	{
		
		//Object voUser = SysContext.getSysContext().getCurrentUserInfo();
		CompanyOrgUnitInfo vCurrentFIUnit = SysContext.getSysContext().getCurrentFIUnit();//陆：取当前财务组织
		String vsTaxCode=vCurrentFIUnit.getTaxNumber();
		if (vsTaxCode==null||"".equals(vsTaxCode))
			return;

		String vsPath="C:\\Program Files (x86)\\Aisino\\开票软件\\Bin\\"+vsTaxCode+".0";
		try{
            File file = new File(vsPath);
            file.mkdirs();
    		//https://www.tutorialspoint.com/create-directories-recursively-in-java
            vsPath+="\\CHYY.txt";
            file=new File(vsPath);
            file.createNewFile();
            //https://stacktips.com/tutorials/java/how-to-create-a-text-file-in-java
            PrintWriter writer = new PrintWriter(vsPath, "UTF-8");
			writer.print("2");
			writer.close();					
        }
        catch(IOException ioe) {
        	String re=ioe.getMessage();
        	System.out.println("error at creating file for taxcode of Aisino "+re);            
        }
		//+".0"
	}
	//below two functions written by Kevin xu 2022-11-25
	private boolean bSkipInvoicePDFSizeCheck()
	{
		try {
			String vs=getParamValueByKey(null,"bSkipCheckInvoiceSize");
			if ("true".equalsIgnoreCase(vs))
				return true;
		} catch (Exception e) {
			
		}
		return false;
	}
	private String getParamValueByKey(Context ctx, String key) throws BOSException, EASBizException 
	{
		//copied from com.kingdee.eas.custom.app.DisCheckFacadeControllerBean
		//only called by bSkipInvoicePDFSizeCheck by isGeneratePdf by newPackageResponseData 
		EntityViewInfo viewInfo = new EntityViewInfo();  
		viewInfo.setFilter(new FilterInfo());
        viewInfo.getFilter().getFilterItems().add(
        		new FilterItemInfo("number", key, CompareType.EQUALS));
        viewInfo.getSelector().add(new SelectorItemInfo("id"));
        viewInfo.getSelector().add(new SelectorItemInfo("simpleName"));
        CusParamCollection coll;
        if(ctx != null) {
        	coll = CusParamFactory.getLocalInstance(ctx).getCusParamCollection(viewInfo);
		} else {
			coll = CusParamFactory.getRemoteInstance().getCusParamCollection(viewInfo);
		}
        if(coll.size() == 0) return null;
        return coll.get(0).getSimpleName();
	}
	
	private void kpCallBack(ArrayList<?> selectedIdValues) throws BOSException, EASBizException, SQLException {
		Map<String, JSONArray> map = BizUpdateUtils.newPackBill2024(null, selectedIdValues, "invoice");
		for (Entry<String, JSONArray> entry : map.entrySet()) {
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
            String bizSysNo = entry.getKey();
            logger.info("开票回传" + bizSysNo + "系统");
            String data = entry.getValue().toJSONString();
//            new BizInterfaceLogUtils().interfaceEntrance(null, bizSysNo, null, null, data, 6);
            BizInteractLogHelperFacadeFactory.getRemoteInstance().deal(bizSysNo, null, null, data, 6);
		}
		/*
		 * step3：更新税务数据映射
		 * @author&date weishengli&2019-11-15
		 */
		BizUpdateUtils.updateInvoiceMapping(null, selectedIdValues);
	}
	
	/**
	 * 作废
	 * @param selectedIdValues
	 * @throws BOSException
	 * @throws SQLException
	 * @throws EASBizException 
	 */
	private void zfCallBack(ArrayList<?> selectedIdValues) throws BOSException, SQLException, EASBizException {
		// TODO Auto-generated method stub
		Map<String, JSONArray> map = BizUpdateUtils.newPackBill2024(null, selectedIdValues, "invoice");
		for (Entry<String, JSONArray> entry : map.entrySet()) {
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
            String bizSysNo = entry.getKey();
            logger.info("作废回传" + bizSysNo + "系统");
            String data = JSONArray.toJSONString(entry.getValue());
            BizInteractLogHelperFacadeFactory.getRemoteInstance().deal(bizSysNo, null, null, data, 6);
		}
	}
	public String getInCond(ArrayList<?> idList) {
  		StringBuffer sb = new StringBuffer();
  		for(int i = 0;i < idList.size(); i++){
  	  		if (i == idList.size() - 1) {
  	  			sb.append("'" + idList.get(i) + "'");
  	  		}else{
  	  			sb.append("'" + idList.get(i) + "',");
  	  		}
  	  	}
  	  	return sb.toString();
  	}
}
