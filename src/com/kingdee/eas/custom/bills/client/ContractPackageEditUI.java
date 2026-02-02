/**
 * output package name
 */
package com.kingdee.eas.custom.bills.client;

import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import org.apache.log4j.Logger;
import org.apache.poi4cp.hssf.usermodel.HSSFCellStyle;
import org.apache.poi4cp.hssf.usermodel.HSSFFont;
import org.apache.poi4cp.hssf.usermodel.HSSFRow;
import org.apache.poi4cp.hssf.usermodel.HSSFSheet;
import org.apache.poi4cp.hssf.usermodel.HSSFWorkbook;
import org.apache.poi4cp.hssf.util.CellRangeAddress;
import org.apache.poi4cp.hssf.util.HSSFColor;
import org.apache.poi4cp.ss.usermodel.CellStyle;
import org.apache.poi4cp.ss.usermodel.DataFormat;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox;
import com.kingdee.bos.ctrl.kdf.table.IRow;
import com.kingdee.bos.ctrl.kdf.table.KDTable;
import com.kingdee.bos.ctrl.kdf.table.event.KDTEditEvent;
import com.kingdee.bos.ctrl.swing.DateTimeEditor;
import com.kingdee.bos.ctrl.swing.KDTextField;
import com.kingdee.bos.ctrl.swing.KDWorkButton;
import com.kingdee.bos.ctrl.swing.event.DataChangeEvent;
import com.kingdee.bos.ctrl.swing.event.DataChangeListener;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.base.permission.IPermission;
import com.kingdee.eas.base.permission.client.longtime.ILongTimeTask;
import com.kingdee.eas.base.permission.client.longtime.LongTimeDialog;
import com.kingdee.eas.basedata.assistant.ISystemStatusCtrol;
import com.kingdee.eas.basedata.assistant.PeriodFactory;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolFactory;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.bills.ContractPackageEntryInfo;
import com.kingdee.eas.custom.bills.ContractPackageFactory;
import com.kingdee.eas.custom.bills.ContractPackageInfo;
import com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogFactory;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.client.FootSumUtil;
import com.kingdee.eas.custom.util.excelUtil;
import com.kingdee.eas.framework.SystemEnum;
import com.kingdee.eas.scm.im.inv.client.InvClientUtils;
import com.kingdee.eas.tools.datatask.DatataskParameter;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.util.NumericExceptionSubItem;

/**
 * output class name
 */
public class ContractPackageEditUI extends AbstractContractPackageEditUI
{
	private static final Logger logger = CoreUIObject.getLogger(ContractPackageEditUI.class);
	//回表日-日期选择控件焦点事件*（2020.04.17）
	private DataChangeListener backDateChangeListener ;
	//资产回表按钮*（2020.04.17）
	KDWorkButton btnBackPackage = new KDWorkButton();
	//回表日日期控件-隐藏20200428
	KDTextField backDateText = new KDTextField();
	
	/**
	 * output class constructor
	 */
	public ContractPackageEditUI() throws Exception
	{
		super();
		//基础属性设置
		this.countData.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
		this.importExcel.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
		this.export.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
		this.kDRefreshBase.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
		this.refreshVoucher.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
		//添加“回表日"值改变事件-2020.04.17
		btnBackPackage.setVisible(true);
		btnBackPackage.setEnabled(true);
		btnBackPackage.setName("btnBackPackage");
		btnBackPackage.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
		btnBackPackage.setText("资产回表");
		//按钮监听
		btnBackPackage.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				try {
					/*boolean enabled2 = btnSave.isEnabled();
					if(enabled2){
						MsgBox.showInfo("请先保存该资产包内容...");
					}else{*/
						//先判断是否输入了回表日，否则不进行操作
						Date backDate = pkbackDate.getEditor().getValue();
						if(backDate != null ){
							//检查数据
							verifyInput(e);
							//移除其他标记
							final ContractPackageInfo contractPackageInfo = editData;
							if(contractPackageInfo.containsKey("voucherAndBase")){
								contractPackageInfo.remove("voucherAndBase");
							}else if(contractPackageInfo.containsKey("refreshVoucher")){
								contractPackageInfo.remove("refreshVoucher");
							}else if(contractPackageInfo.containsKey("refreshBase")){
								contractPackageInfo.remove("refreshBase");
							}else if(contractPackageInfo.containsKey("backAssets")){
								contractPackageInfo.remove("backAssets");
							}
							//添加回表标记
							contractPackageInfo.put("backAssets",true );
							//选择的单据元素
							checkSelected();
							LongTimeDialog  dialog = new LongTimeDialog(new Frame());
							dialog.setTitle("出表资产回表");
							((JLabel)dialog.getContentPane().getComponent(1)).setText("正在将出表资产进行回表......");
							dialog.setLongTimeTask(new ILongTimeTask() {
								public Object exec() throws Exception {
									/*
									 * 1、刷新关联出表标记；
									 * 2、刷新合同出表状态（出表日，合同封包出表状态判断）；
									 * 3、刷新预制证科目数据；
									 */
									StringBuffer errorMsg = new StringBuffer();
									try {
										ContractPackageFactory.getRemoteInstance().save(contractPackageInfo);
									} catch (Exception e2) {
										final Writer result = new StringWriter();
										final PrintWriter print = new PrintWriter(result);
										e2.printStackTrace(print);
										return errorMsg.append(result.toString());
									}
									return errorMsg;
								}
								public void afterExec(Object obj) throws Exception {
									//反馈信息
									StringBuffer isSuccess = (StringBuffer) obj;
									if (isSuccess.length() > 0) {
										MsgBox.showDetailAndOK(null, "出表资产回表失败，请查看详细信息！", isSuccess.toString(), 5);
									}else{
										MsgBox.showInfo("出表资产回表成功！");
									}
								}
							});
							dialog.show();
						}else{
							MsgBox.showInfo("当前资产包下回表日为空，不能进行回表操作");
						}
					/*}*/
				} catch (Exception e1) {
					e1.printStackTrace();
				}
			}
		});
		//回表日文本控件-2020-04-28
		backDateText.setVisible(false);
	}

	  /**
     * 初始化工具菜单栏（添加重新触发动作按钮）
     */
    @Override
	public void initUIToolBarLayout() {
		super.initUIToolBarLayout();
		this.toolBar.add(btnBackPackage);
	}
	
	/**
	 * 回表资产判断逻辑
	 * @date 2020.04.17
	 * @description 合同封包-回表：
							1.有出表日，没有回表日的，属于出表资产
							2.添加了回表日之后，重新刷新是否出表的标记，之后刷新预制证，还原为正常的状态（由其他应付-转付款），保证金抵扣也需要刷新为正常状态
							3.涉及到的资产包、封包合同、封包租金报表将回表日刷新进去
							4.租金序列报表-对应合同的出表资产为空
							5.不用重算收入分布，由财务老师线下计算导入系统
			@askFrom 国药-杨雯静				
	 */
	 /*
	  * 1.回表信息填写
	  */
	private void addListener4BackDateFocus(){
		/*if(backDateChangeListener == null){*/
			backDateChangeListener = new DataChangeListener(){
				@Override
				public void dataChanged(DataChangeEvent arg0) {
					runBackDateChange(arg0);
				}
	        };
	        this.pkbackDate.addDataChangeListener(backDateChangeListener);
	    /*}*/
	}
	/**
	 * 回表日数据改变值改变监听
	 * @param arg0
	 */
	private void runBackDateChange(DataChangeEvent arg0) {
		Date newDate = (Date)arg0.getNewValue();
		//判断前后数据是否一致
		if(newDate != null ){
			int showConfirm = MsgBox.showConfirm2("是否自动回表，如果是，请回表成功后手动导入相关收入数据！");
			if(showConfirm == 0){
				try {
					//先判断是否输入了回表日，否则不进行操作
					Date backDate = pkbackDate.getEditor().getValue();
					if(backDate != null ){
						//移除其他标记
						final ContractPackageInfo contractPackageInfo = editData;
						if(contractPackageInfo.containsKey("voucherAndBase")){
							contractPackageInfo.remove("voucherAndBase");
						}else if(contractPackageInfo.containsKey("refreshVoucher")){
							contractPackageInfo.remove("refreshVoucher");
						}else if(contractPackageInfo.containsKey("refreshBase")){
							contractPackageInfo.remove("refreshBase");
						}else if(contractPackageInfo.containsKey("backAssets")){
							contractPackageInfo.remove("backAssets");
						}
						//添加回表标记
						contractPackageInfo.put("backAssets",true );
						//选择的单据元素
						checkSelected();
						LongTimeDialog  dialog = new LongTimeDialog(new Frame());
						dialog.setTitle("出表资产回表");
						((JLabel)dialog.getContentPane().getComponent(1)).setText("正在将出表资产进行回表......");
						dialog.setLongTimeTask(new ILongTimeTask() {
							public Object exec() throws Exception {
								/*
								 * 1、刷新关联出表标记；
								 * 2、刷新合同出表状态（出表日，合同封包出表状态判断）；
								 * 3、刷新预制证科目数据；
								 */
								StringBuffer errorMsg = new StringBuffer();
								try {
									ContractPackageFactory.getRemoteInstance().save(contractPackageInfo);
								} catch (Exception e2) {
									final Writer result = new StringWriter();
									final PrintWriter print = new PrintWriter(result);
									e2.printStackTrace(print);
									return errorMsg.append(result.toString());
								}
								return errorMsg;
							}
							public void afterExec(Object obj) throws Exception {
								//反馈信息
								StringBuffer isSuccess = (StringBuffer) obj;
								if (isSuccess.length() > 0) {
									MsgBox.showDetailAndOK(null, "出表资产回表失败，请查看详细信息！", isSuccess.toString(), 5);
								}else{
									MsgBox.showInfo("出表资产回表成功！");
								}
							}
						});
						dialog.show();
					}else{
						MsgBox.showInfo("当前资产包下回表日为空，不能进行回表操作");
					}
				} catch (Exception e1) {
					e1.printStackTrace();
				}
	    	}
		}
	}
	
	/**
	* 移除监听
	*/
	protected void removeListeners() {
	    this.pkbackDate.addDataChangeListener(backDateChangeListener);
	}
	
	@Override
	protected void verifyInput(ActionEvent e) throws Exception {
		storeFields();
		if(editData.getAssetBundleName()==null){
			MsgBox.showError("资产封包名称不能为空");
			this.txtassetBundleName.requestFocusInWindow();
			SysUtil.abort();
		}
		if(editData.getCompany()==null){
			MsgBox.showError("公司简称不能为空");
			this.prmtcompany.requestFocusInWindow();
			SysUtil.abort();
		}
		isExistsName();
		for (Iterator iterator = editData.getEntrys().iterator(); iterator.hasNext();) {
			ContractPackageEntryInfo entry = (ContractPackageEntryInfo) iterator.next();
			if(entry.getContractNo()==null){
				MsgBox.showWarning(this, "业务合同编号不能为空！");
				SysUtil.abort();
			}
			if(entry.getIssue()==null){
				MsgBox.showWarning(this, "期次不能为空！");
				SysUtil.abort();
			}
		}	
		super.verifyInput(e);
	}
	/**
	 * output loadFields method
	 */
	public void loadFields()
	{
		//先清空回表日的焦点事件
		//removeListeners();
		super.loadFields();
		//重新添加焦点事件
		addListener4BackDateFocus();
	}

	//合计
	@Override
	protected void setTableToSumField() {
		super.setTableToSumField();
		FootSumUtil.apendFootRow(kdtEntrys, new String[]{"appRent","appPrincipal"});
		FootSumUtil.apendFootRow(kdtRentCount, new String[]{"pacRentCount","pacPrinCount"});
	}
	
	private void setContractFilter() {
		KDBizPromptBox bizNumberF7 = (KDBizPromptBox)this.kdtEntrys.getColumn("contractNo").getEditor().getComponent();
		EntityViewInfo entity = new EntityViewInfo(); 
		FilterInfo filter = new FilterInfo();
		if(prmtcompany.getValue()!=null){
			bizNumberF7.getEntityViewInfo();
			BOSUuid companyId = null;
			CompanyOrgUnitInfo  company = (CompanyOrgUnitInfo) prmtcompany.getValue();
			companyId =company.getId();
			filter.getFilterItems().add(new FilterItemInfo("status","1",CompareType.EQUALS));
			filter.getFilterItems().add(new FilterItemInfo("status","2",CompareType.EQUALS));
			filter.getFilterItems().add(new FilterItemInfo("status","4",CompareType.EQUALS));
			filter.getFilterItems().add(new FilterItemInfo("status","5",CompareType.EQUALS));
			filter.getFilterItems().add(new FilterItemInfo("isLast",true,CompareType.EQUALS));
			filter.getFilterItems().add(new FilterItemInfo("company.id",companyId,CompareType.EQUALS));
			filter.getFilterItems().add(new FilterItemInfo("packageName",null,CompareType.EQUALS));
			//		filter.setMaskString("(#0 or #1) and #2");
			filter.setMaskString("(#0 or #1 or #2 or #3)  and #4 and #5 and #6");
			entity.setFilter(filter); 
			bizNumberF7.setEntityViewInfo(entity);
		}else{
			filter.getFilterItems().add(new FilterItemInfo("isLast",null,CompareType.EQUALS));
			entity.setFilter(filter); 
			bizNumberF7.setEntityViewInfo(entity);
		}
	}

	@Override
	protected void prmtcompany_dataChanged(DataChangeEvent e) throws Exception {
		setContractFilter();
		int rowindex = kdtEntrys.getRowCount();
		for (int i = 0; i < rowindex; i++) {
			Object contractNo = kdtEntrys.getRow(i).getCell("contractNo").getValue()==null ? "" :kdtEntrys.getRow(i).getCell("contractNo").getValue();
			if(!"".equals(contractNo)){
				TenantContractInfo info = (TenantContractInfo) contractNo;
				BOSUuid id = info.getId();
				TenantContractCollection ti = TenantContractFactory.getRemoteInstance().getTenantContractCollection("select company.*,* where id='"+id+"'");
				CompanyOrgUnitInfo a = ti.get(0).getCompany();
				Object b = prmtcompany.getValue();
				if(!a.equals(b)){
					this.kdtEntrys.removeRows();
					kdtRentCount.removeRows();
					break;
				}

			}

		}
	}

	/**
	 * 名称是否已经存在
	 * 已存在该编码的话，警告并中断程序
	 * @throws Exception
	 */
	private void isExistsName() throws Exception {

		FilterInfo filter = new FilterInfo();
		filter.getFilterItems().add(new FilterItemInfo("assetBundleName", editData.getAssetBundleName()));
		if(editData.getId() != null){
			filter.getFilterItems().add(new FilterItemInfo("id", editData.getId(), CompareType.NOTEQUALS));
		}
		boolean exists = ContractPackageFactory.getRemoteInstance().exists(filter);
		if(exists){
			MsgBox.showWarning(this, "资产包名称不允许重复，请重新录入！");
			SysUtil.abort();
		}

	}

	@Override
	public void onLoad() throws Exception {
		super.onLoad();
		setContractFilter();

		//    	this.menuBar.setVisible(false);
		this.actionAttachment.setVisible(false);
		this.actionAuditResult.setVisible(false);
		this.countData.setEnabled(true);
		this.importExcel.setEnabled(true);
		this.export.setEnabled(true);
		this.refreshBase.setEnabled(true);
		//SLC 2019-09-23
		this.actionAddNew.setVisible(true);
		this.actionSave.setVisible(true);
		this.actionRemove.setVisible(true);
		this.actionEdit.setVisible(true);
		
		//锁定分录字段
		kdtEntrys.getColumn("appDate").getStyleAttributes().setLocked(true);
		kdtEntrys.getColumn("appRent").getStyleAttributes().setLocked(true);
		kdtEntrys.getColumn("appPrincipal").getStyleAttributes().setLocked(true);
		kdtRentCount.getColumn("contractNo").getStyleAttributes().setLocked(true);
		kdtRentCount.getColumn("pacRentCount").getStyleAttributes().setLocked(true);
		kdtRentCount.getColumn("pacPrinCount").getStyleAttributes().setLocked(true);
		//锁定合计分录的按钮
		this.kdtRentCount_detailPanel.getAddNewLineButton().setVisible(false);
		this.kdtRentCount_detailPanel.getInsertLineButton().setVisible(false);
		this.kdtRentCount_detailPanel.getRemoveLinesButton().setVisible(false);
		if(this.pkdepartureDate.getValue()!=null){
			this.refreshVoucher.setEnabled(true);
		}
		//addListener4BackDateFocus();
	}    
	/**
	 * output storeFields method
	 */
	public void storeFields(){
		super.storeFields();
	}

	@Override
	protected void kdtEntrys_editStopped(KDTEditEvent e) throws Exception {
		super.kdtEntrys_editStopped(e);
		TenantContractEntryCollection tenantContractEntryCollection;
		TenantContractInfo contractNo;
		String contractNumber;
		String issue;
		String id ;
		int rowIndex= e.getRowIndex();      
		//选中列 为 issue 期次
		if(e.getColIndex()==kdtEntrys.getColumnIndex("issue")){
			IRow row = kdtEntrys.getRow(rowIndex);
			issue = row.getCell("issue").getValue()==null?"":row.getCell("issue").getValue().toString();
			//获取分录 合同业务编号对象
			contractNo = (TenantContractInfo) row.getCell("contractNo").getValue();
			for (int i = 0; i < kdtEntrys.getRowCount(); i++) {
				if(kdtEntrys.getRow(i).getCell("issue").getValue()!=null&& issue!=null){
					TenantContractInfo biznumber = (TenantContractInfo) kdtEntrys.getRow(i).getCell("contractNo").getValue();
					String number = biznumber==null?"":biznumber.getNumber();
					String tenContract = contractNo==null?"":contractNo.getNumber();
					if(issue.equals(kdtEntrys.getRow(i).getCell("issue").getValue())&&i!=e.getRowIndex()&&number.equals(tenContract)){
						row.getCell("issue").setValue(null);
						MsgBox.showError("合同："+number+",已存在相同期次");
						SysUtil.abort();
					}
				}
			}
			if(contractNo==null){
				MsgBox.showError("请选择业务合同编号");
				row.getCell("issue").setValue(null);
				SysUtil.abort();
			}else{
				issue = row.getCell("issue").getValue()==null? "0":row.getCell("issue").getValue().toString();
				id  =  contractNo.getId().toString();//合同ID
				contractNumber = contractNo.getNumber();//合同编码
				//判断是否存在对应期次
				tenantContractEntryCollection = TenantContractEntryFactory.getRemoteInstance().getTenantContractEntryCollection("where parent ='"+id+"' and issue = '"+issue+"'");
				if(tenantContractEntryCollection.size()>0){
					Date appDate = tenantContractEntryCollection.get(0).getDate("appDate");
					BigDecimal appRent = tenantContractEntryCollection.get(0).getBigDecimal("appRent");
					BigDecimal appPrincipal = tenantContractEntryCollection.get(0).getBigDecimal("appPrincipal");
					row.getCell("appDate").setValue(appDate);
					row.getCell("appRent").setValue(appRent);
					row.getCell("appPrincipal").setValue(appPrincipal);
				}else{
					if(issue.equals("0")){
						row.getCell("issue").setValue(null);
						row.getCell("appDate").setValue(null);
						row.getCell("appRent").setValue(null);
						row.getCell("appPrincipal").setValue(null);
						//    					throw new EASBizException(new NumericExceptionSubItem("","请填写合同业务编号为："+contractNumber+"的合同期次"));
					}else{
						row.getCell("issue").setValue(null);
						row.getCell("appDate").setValue(null);
						row.getCell("appRent").setValue(null);
						row.getCell("appPrincipal").setValue(null);
						throw new EASBizException(new NumericExceptionSubItem("","合同业务编号为："+contractNumber+"的合同，没有对应期次"));
					}
				}
			}
		}else if(e.getColIndex()==kdtEntrys.getColumnIndex("contractNo")){
			if(prmtcompany.getValue()==null){
				MsgBox.showConfirm2("请选择公司");
				SysUtil.abort();
			}
			IRow row = kdtEntrys.getRow(rowIndex);
			//获取分录 合同业务编号对象
			contractNo = (TenantContractInfo) row.getCell("contractNo").getValue();
			if(contractNo==null){
				//    			MsgBox.showError("请选择业务合同编号");
				row.getCell("issue").setValue(null);
				row.getCell("appDate").setValue(null);
				row.getCell("appRent").setValue(null);
				row.getCell("appPrincipal").setValue(null);
				//    			SysUtil.abort();
			}else{
				issue = row.getCell("issue").getValue()==null? "0":row.getCell("issue").getValue().toString();
				id  =  contractNo.getId().toString();//合同ID
				contractNumber = contractNo.getNumber();//合同编码
				//判断是否存在对应期次
				tenantContractEntryCollection = TenantContractEntryFactory.getRemoteInstance().getTenantContractEntryCollection("where parent ='"+id+"' and issue = '"+issue+"'");
				if(tenantContractEntryCollection.size()>0){
					Date appDate = tenantContractEntryCollection.get(0).getDate("appDate");
					BigDecimal appRent = tenantContractEntryCollection.get(0).getBigDecimal("appRent");
					BigDecimal appPrincipal = tenantContractEntryCollection.get(0).getBigDecimal("appPrincipal");
					row.getCell("appDate").setValue(appDate);
					row.getCell("appRent").setValue(appRent);
					row.getCell("appPrincipal").setValue(appPrincipal);
				}else{
					row.getCell("issue").setValue(null);
					row.getCell("appDate").setValue(null);
					row.getCell("appRent").setValue(null);
					row.getCell("appPrincipal").setValue(null);
				}
			}
		}
	}

	@Override
	protected void export_actionPerformed(ActionEvent e) throws Exception {
		try {
			JFileChooser chooser = new JFileChooser();
			chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);//设置只能选择目录
			int returnVal = chooser.showOpenDialog(null);
			//获取用户选择的导出路径
			String url = null ;
			if(returnVal == JFileChooser.APPROVE_OPTION) {
				url =chooser.getSelectedFile().getPath() ;
			}
			if(returnVal == 0){
				File file = new File(url+"\\合同封包模板.xls");
				HSSFWorkbook workBook = new HSSFWorkbook();
				//设置字体样式
				HSSFFont font = workBook.createFont();
				font.setColor(HSSFColor.BLACK.index);                 // 颜色
				font.setFontHeightInPoints((short) 15);             // 字体大小
				font.setFontName("仿宋_GB2312");                     // 字体
				font.setBoldweight(HSSFFont.BOLDWEIGHT_NORMAL);     // 加粗
				//设置单元格样式
				HSSFCellStyle cellStyle = workBook.createCellStyle();
				cellStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN); //下边框
				cellStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);   //左边框
				cellStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);    //上边框
				cellStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);  //右边框

				cellStyle.setAlignment(HSSFCellStyle.ALIGN_JUSTIFY);
				cellStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);   
				//cellStyle.setFillForegroundColor(HSSFColor.RED.index);           //设置前景色 
				cellStyle.setFillBackgroundColor(HSSFColor.LIGHT_YELLOW.index);    //设置背景颜色    
				cellStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER); // 水平居中
				//设置日期格式  其他类型的字段，也在cellStyle下设置
				//cellStyle.setDataFormat(HSSFDataFormat.getBuiltinFormat(“m/d/yy h:mm”));  
				cellStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER); // 上下居中

				//建立新的sheet对象（excel的表单）
				HSSFSheet sheet = workBook.createSheet("合同封包");       //创建工作表（Excel页签）
				sheet.setDefaultRowHeightInPoints(10);                //设置行高
				HSSFRow row = sheet.createRow(0); //创建Excel的第一行
				row.createCell(0).setCellValue("合同封包");        //给第一行的单元格赋值    
				row.getCell(0).setCellStyle(cellStyle);
				row.getCell(0).getCellStyle().setFont(font);         //设置字体格式   (注意：字体样式写在单元格样式后)
				//row1.setRowStyle(cellStyle);                       //将样式应用到行，但有些样式只对单元格起作用
				//合并单元格          构造参数依次为起始行，截至行，起始列， 截至列
				sheet.addMergedRegion(new CellRangeAddress(0,0,0,1));
				HSSFRow row0 = sheet.createRow(1);
				CellStyle style1 = workBook.createCellStyle();
				style1.setAlignment(HSSFCellStyle.ALIGN_CENTER); // 水平居中 
				style1.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER); // 上下居中
				// 设置为文本格式，防止变成科学计数法
				DataFormat format = workBook.createDataFormat();
				style1.setDataFormat(format.getFormat("@"));
				sheet.setDefaultColumnStyle(0, style1);//设置整列单元格数据格式为文本
				sheet.setDefaultColumnStyle(1, style1);//设置整列单元格数据格式为文本
				sheet.setDefaultColumnStyle(2, style1);//设置整列单元格数据格式为文本
				sheet.setColumnWidth(0, 30*256);
				sheet.setColumnWidth(1, 30*256);
				sheet.setColumnWidth(2, 30*256);
				row0.createCell(0).setCellValue("业务合同编号");
				row0.createCell(1).setCellValue("期次");
				//				row0.createCell(2).setCellValue("收入分布");
				row0.getCell(0).setCellStyle(style1);
				row0.getCell(1).setCellStyle(style1);
				//				row0.getCell(2).setCellStyle(style1);
				HSSFRow row1 = sheet.createRow(2);
				CellStyle style2 = workBook.createCellStyle();
				style2.setAlignment(HSSFCellStyle.ALIGN_CENTER); // 水平居中 
				style2.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER); // 上下居中
				row1.createCell(0).setCellValue("bizNumber");
				row1.createCell(1).setCellValue("issue");
				//				row1.createCell(2).setCellValue("distribute");
				row1.getCell(0).setCellStyle(style2);
				row1.getCell(1).setCellStyle(style2);
				if(file.exists()){  //当文件已存在时，
					//处理方式二：
					//将Excel复制到指定地方在创建新的Excel。
					//cutFile(srcFile, decFile);

					//处理方式一：
					//删除原有 。导出时，最好关闭原有的Excel，并且打卡新导出的Excel时，最好刷新下当前文件夹，以为重复操作有时会存在缓存。
					file.delete();
				}
				OutputStream fileOut = new FileOutputStream(file);
				workBook.write(fileOut);
				fileOut.close();
				MsgBox.showConfirm2("合同封包模板导出成功！");
			}
		} catch (Exception e2) {
			// TODO: handle exception
			e2.printStackTrace();
			throw new  EASBizException(new NumericExceptionSubItem("","模板导出失败，失败原因："+e2.getMessage()));
		}
	}

	@Override
	protected void importExcel_actionPerformed(ActionEvent e) throws Exception {
		storeFields();
		if(editData.getAssetBundleName()==null){
			MsgBox.showError("资产封包名称不能为空");
			this.txtassetBundleName.requestFocusInWindow();
			SysUtil.abort();
		}
		if(editData.getCompany()==null){
			MsgBox.showError("公司简称不能为空");
			this.prmtcompany.requestFocusInWindow();
			SysUtil.abort();
		}
		int count  = 0 ;
		try {
			//获取解析excel后得到的数据
			List<Map<String, Object>> list = excelUtil.setExcelImport(3);
			System.out.println(list);
			if(list.size()>0){
				for (int i = 0; i < list.size(); i++) {
					Map<String, Object> map =  list.get(i);
					TenantContractCollection tc  = null;
					TenantContractInfo info = null;
					if(map.get("bizNumber")!=null){
						tc = TenantContractFactory.getRemoteInstance().getTenantContractCollection("where number = '"+map.get("bizNumber")+"' and isLast = 1");
						if(tc.size()>0){
							info  = tc.get(0);
						}else{
							kdtEntrys.removeRows();
							throw new EASBizException(new NumericExceptionSubItem("","导入失败，excel第"+(i+1+3)+"行合同编号不存在或者为空 "));
						}
					}else{
						kdtEntrys.removeRows();
						throw new EASBizException(new NumericExceptionSubItem("","导入失败，第"+(i+1+3)+"行没有找到合同编号为："+map.get("bizNumber")+"的合同"));
					}

					if(map.get("issue")!=null){
						String issue = "";
						String id = info.getId().toString();
						if(isNumeric(map.get("issue").toString())){
							Long number =Math.round((Double) map.get("issue"));
							issue = number.toString();
						}else{
							issue = map.get("issue").toString();
						}
						TenantContractEntryCollection tce = TenantContractEntryFactory.getRemoteInstance().getTenantContractEntryCollection("where issue = '"+issue+"' and parent = '"+id+"'");
						if(tce.size()>0){
							IRow row = kdtEntrys.addRow();
							row.getCell("contractNo").setValue(info);
							row.getCell("issue").setValue(issue);
							Date apd = tce.get(0).getAppDate();
							BigDecimal apr = tce.get(0).getAppRent();
							BigDecimal app = tce.get(0).getAppPrincipal();
							row.getCell("appDate").setValue(apd);
							row.getCell("appRent").setValue(apr);
							row.getCell("appPrincipal").setValue(app);
							//countData_actionPerformed(e);
							count++;
						}else{	
							kdtEntrys.removeRows();
							throw new EASBizException( new NumericExceptionSubItem("","数据导入失败，第"+(i+1+3)+"行没有找到合同编号为："+info.getNumber()+"，期次为：'"+issue+"'的租金序列"));
						}
					}else{
						kdtEntrys.removeRows();
						throw new EASBizException(new NumericExceptionSubItem("","导入失败，excel第"+(i+1+3)+"行期次不存在或者为空 "));
					}
				}
			}else if (list.size()==0){
				MsgBox.showConfirm2("excel中数据为空");
			}
			MsgBox.showConfirm2("本次导入成功数据"+count+"条！");

		} catch (Exception e2) {
			e2.printStackTrace();
			throw new EASBizException(new NumericExceptionSubItem("",e2.getMessage()));
		}
		setTableToSumField() ;

	}

	protected ArrayList getExportParam()
	{
		DatataskParameter param = new DatataskParameter();
		param.solutionName = "eas.cus.contractPackage";
		param.alias = InvClientUtils.getResource("合同封包");
		param.varList = new ArrayList();
		param.datataskMode = 1;
		ArrayList paramList = new ArrayList();
		paramList.add(param);
		return paramList;
	}

	@Override
	protected void countData_actionPerformed(ActionEvent e) throws Exception {
		verifyInput(e);
		//List<TenantContractInfo> list = new ArrayList<TenantContractInfo>();
		//HashSet<TenantContractInfo> hashSet = new HashSet<TenantContractInfo>();
		//2025-01-06 封包分录汇总 优化by方文滔
		kdtEntrys.checkParsed();
		kdtRentCount.checkParsed();		
		//三个map分别记录合同对象，租金合计，本金合计
		HashMap<String,TenantContractInfo> contractMap=new HashMap<String,TenantContractInfo>();
		HashMap<String,BigDecimal> rentMap=new HashMap<String,BigDecimal>();
		HashMap<String,BigDecimal> principalMap=new HashMap<String,BigDecimal>();
		
		//清空汇总分录
		kdtRentCount.removeRows();
		
		for (int i = 0; i < kdtEntrys.getRowCount(); i++) {
			IRow row = kdtEntrys.getRow(i);
			TenantContractInfo oneContract=(TenantContractInfo) row.getCell("contractNo").getValue();
			BigDecimal oneRent=row.getCell("appRent").getValue()==null?BigDecimal.ZERO:((BigDecimal) row.getCell("appRent").getValue());
			BigDecimal onePrincipal=row.getCell("appPrincipal").getValue()==null?BigDecimal.ZERO:((BigDecimal) row.getCell("appPrincipal").getValue());
			if(oneContract!=null){
				String key=oneContract.getId().toString();
			    if(!contractMap.containsKey(key)){
			    	contractMap.put(key, oneContract);
			    }
				if(rentMap.containsKey(key)){
					rentMap.put(key, oneRent.add(rentMap.get(key)));
				}
				else{
					rentMap.put(key, oneRent);
				}
				if(principalMap.containsKey(key)){
					principalMap.put(key, onePrincipal.add(principalMap.get(key)));
				}
				else{
					principalMap.put(key, onePrincipal);
				}		
			}
			//hashSet.add((TenantContractInfo) row.getCell("contractNo").getValue());
		}
		/*for(TenantContractInfo info : hashSet){
			BigDecimal appRent = new BigDecimal(0.00);
			BigDecimal appPrincipal = new BigDecimal(0.00);
			for (int i = 0; i < kdtEntrys.getRowCount(); i++) {
				IRow row = kdtEntrys.getRow(i);
				if(((TenantContractInfo)row.getCell("contractNo").getValue()).equals(info)){
					appRent = ((BigDecimal) row.getCell("appRent").getValue()).add(appRent);
					appPrincipal = ((BigDecimal) row.getCell("appPrincipal").getValue()).add(appPrincipal);
				}
			}*/
		for(String key:contractMap.keySet()){
		    TenantContractInfo info=contractMap.get(key);
			IRow countrow = kdtRentCount.addRow();
			countrow.getCell("contractNo").setValue(info);
			countrow.getCell("pacRentCount").setValue(rentMap.containsKey(key)?rentMap.get(key):BigDecimal.ZERO);
			countrow.getCell("pacPrinCount").setValue(principalMap.containsKey(key)?principalMap.get(key):BigDecimal.ZERO);
		}
		super.countData_actionPerformed(e);
	}

	/**
	 * 合同封包刷新收入分布按钮
	 */
	@Override
	protected void kDRefreshBase_actionPerformed(ActionEvent e)
	throws Exception {
		verifyInput(e);
		final ContractPackageInfo contractPackageInfo = this.editData;
		if(contractPackageInfo.containsKey("voucherAndBase")){
			contractPackageInfo.remove("voucherAndBase");
		}else if(contractPackageInfo.containsKey("refreshVoucher")){
			contractPackageInfo.remove("refreshVoucher");
		}else if(contractPackageInfo.containsKey("refreshBase")){
			contractPackageInfo.remove("refreshBase");
		}
		contractPackageInfo.put("refreshBase",true );
		LongTimeDialog  dialog = new LongTimeDialog(new Frame());
		dialog.setTitle("刷新基础资料");
		((JLabel)dialog.getContentPane().getComponent(1)).setText("正在刷新基础资料......");
		dialog.setLongTimeTask(new ILongTimeTask() {
			public Object exec() throws Exception {
				StringBuffer errorMsg = new StringBuffer();
				try {
					ContractPackageFactory.getRemoteInstance().save(contractPackageInfo);
				} catch (Exception e2) {
					final Writer result = new StringWriter();
					final PrintWriter print = new PrintWriter(result);
					e2.printStackTrace(print);
					return errorMsg.append(result.toString());
				}
				return errorMsg;
			}
			public void afterExec(Object obj) throws Exception {
				//反馈信息
				StringBuffer isSuccess = (StringBuffer) obj;
				if (isSuccess.length() > 0) {
					MsgBox.showDetailAndOK(null, "刷新基础资料失败，请查看详细信息！", isSuccess.toString(), 5);
				}else{
					MsgBox.showInfo("刷新基础资料成功！");
				}
			}
		});
		dialog.show();
		/*try {
			actionSave_actionPerformed(e);
			MsgBox.showConfirm2("合同封包成功");
		} catch (Exception e2) {
			throw new EASBizException(new NumericExceptionSubItem("",e2.getLocalizedMessage()));
		}*/
		
		super.kDRefreshBase_actionPerformed(e);
	}
	
	/**
	 * 判断是否为数字
	 * @param str
	 * @return
	 */
	public boolean isNumeric(String str) {
		Pattern pattern = Pattern.compile("^(\\-|\\+)?\\d+(\\.\\d+)?$");
		Matcher isNum = pattern.matcher(str);
		if (!isNum.matches()) {
			return false;
		}
		Double qty = new Double(str);
		/*if (qty == 0) {
			return false;
		}*/
		return true;
	}

	@Override
	public void actionSave_actionPerformed(ActionEvent e) throws Exception {
		verifyInput(e);
		countData_actionPerformed(e);
		//移除标记
		final ContractPackageInfo contractPackageInfo = editData;
		if(contractPackageInfo.containsKey("voucherAndBase")){
			contractPackageInfo.remove("voucherAndBase");
		}else if(contractPackageInfo.containsKey("refreshVoucher")){
			contractPackageInfo.remove("refreshVoucher");
		}else if(contractPackageInfo.containsKey("refreshBase")){
			contractPackageInfo.remove("refreshBase");
		}else if(contractPackageInfo.containsKey("backAssets")){
			contractPackageInfo.remove("backAssets");
		}
		super.actionSave_actionPerformed(e);
		MsgBox.showInfo("保存成功，若资产出表，请依次点击【刷新基础资料】→【刷新预制证】；若资产回表，请点击【资产回表】，若已点击请忽略！");
		//int showConfirm2 = MsgBox.showConfirm2("已保存，请先点击刷新基础资料按钮，再点击预制证刷新按钮刷新对应数据");
		this.setOprtState("VIEW");
    	/*if(showConfirm2 == 0){
    		final ContractPackageInfo contractPackageInfo = this.editData;
    		if(contractPackageInfo.containsKey("refreshBase")){
    			contractPackageInfo.remove("refreshBase");
    		}else if(contractPackageInfo.containsKey("refreshVoucher")){
    			contractPackageInfo.remove("refreshVoucher");
    		}else if(contractPackageInfo.containsKey("voucherAndBase")){
    			contractPackageInfo.remove("voucherAndBase");
    		}
    		contractPackageInfo.put("voucherAndBase",true );
    		LongTimeDialog  dialog = new LongTimeDialog(new Frame());
    		dialog.setTitle("刷新基础资料及预制证");
    		((JLabel)dialog.getContentPane().getComponent(1)).setText("正在刷新基础资料及预制证......");
    		dialog.setLongTimeTask(new ILongTimeTask() {
    			public Object exec() throws Exception {
    				StringBuffer errorMsg = new StringBuffer();
    				try {
    					ContractPackageFactory.getRemoteInstance().save(contractPackageInfo);
    				} catch (Exception e2) {
    					final Writer result = new StringWriter();
    					final PrintWriter print = new PrintWriter(result);
    					e2.printStackTrace(print);
    					return errorMsg.append(result.toString());
    				}
    				return errorMsg;
    			}
    			public void afterExec(Object obj) throws Exception {
    				//反馈信息
    				StringBuffer isSuccess = (StringBuffer) obj;
    				if (isSuccess.length() > 0) {
    					MsgBox.showDetailAndOK(null, "刷新基础资料及预制证，请查看详细信息！", isSuccess.toString(), 5);
    				}else{
    					MsgBox.showInfo("刷新基础资料及预制证成功！");
    				}
    			}
    		});
    		dialog.show();
    		
    	}else{
    		super.actionSave_actionPerformed(e);
    	}*/
	}



	/**
	 * 获取当前会计期间
	 * @return 
	 * @throws BOSException
	 * @throws EASBizException
	 */
	public static PeriodInfo getPeriod() throws BOSException, EASBizException{
		CompanyOrgUnitInfo companyInfo= SysContext.getSysContext().getCurrentFIUnit();//获取当前公司组织
		//CompanyOrgUnitInfo companyInfo = ContextUtil.getCurrentFIUnit(ctx);
		ISystemStatusCtrol iSSC = SystemStatusCtrolFactory.getRemoteInstance();
		String oql = " where company='"+companyInfo.getId()
		+ "' and systemStatus.name ="+ SystemEnum.GENERALLEDGER_VALUE;
		PeriodInfo currentPeriod = null;
		if (iSSC.exists(oql)) {
			SystemStatusCtrolInfo ssc = iSSC.getSystemStatusCtrolInfo(oql);
			if (ssc != null) {
				currentPeriod = ssc.getCurrentPeriod();
				if (currentPeriod != null) {
					currentPeriod = PeriodFactory.getRemoteInstance().getPeriodInfo(new ObjectUuidPK(currentPeriod.getId()));
					//MsgBox.showConfirm2("当前为：会计期间："+currentPeriod+",组织为："+companyInfo.getName()+"的收入确认");
				}
			}
		}
		return currentPeriod;
	}
	
	/**
	 * 刷新预制证按钮置灰
	 */
	@Override
	protected void pkdepartureDate_dataChanged(DataChangeEvent e)
			throws Exception {
		if(e.getNewValue()!=null){
			this.refreshVoucher.setEnabled(true);
		}else{
			this.refreshVoucher.setEnabled(false);
		}
		super.pkdepartureDate_dataChanged(e);
	}
	
	/**
	 * 刷新预制证按钮逻辑
	 */
	@Override
	protected void refreshVoucher_actionPerformed(ActionEvent e)
			throws Exception {
		final ContractPackageInfo contractPackageInfo = this.editData;
		if(contractPackageInfo.containsKey("refreshBase")){
			contractPackageInfo.remove("refreshBase");
		}else if(contractPackageInfo.containsKey("voucherAndBase")){
			contractPackageInfo.remove("voucherAndBase");
		}else if(contractPackageInfo.containsKey("refreshVoucher")){
			contractPackageInfo.remove("refreshVoucher");
		}
		contractPackageInfo.put("refreshVoucher",true );
		LongTimeDialog  dialog = new LongTimeDialog(new Frame());
		dialog.setTitle("刷新预制证");
		((JLabel)dialog.getContentPane().getComponent(1)).setText("正在刷新预制证......");
		dialog.setLongTimeTask(new ILongTimeTask() {
			public Object exec() throws Exception {
				StringBuffer errorMsg = new StringBuffer();
				try {
					ContractPackageFactory.getRemoteInstance().save(contractPackageInfo);
				} catch (Exception e2) {
					final Writer result = new StringWriter();
					final PrintWriter print = new PrintWriter(result);
					e2.printStackTrace(print);
					return errorMsg.append(result.toString());
				}
				return errorMsg;
			}
			public void afterExec(Object obj) throws Exception {
				//反馈信息
				StringBuffer isSuccess = (StringBuffer) obj;
				if (isSuccess.length() > 0) {
					MsgBox.showDetailAndOK(null, "刷新预制证失败，请查看详细信息！", isSuccess.toString(), 5);
				}else{
					MsgBox.showInfo("刷新预制证成功！");
				}
			}
		});
		dialog.show();
		/*try {
			actionSave_actionPerformed(e);
			MsgBox.showConfirm2("刷新预制证成功");
		} catch (Exception e2) {
			e2.printStackTrace();
			throw new EASBizException(new NumericExceptionSubItem("","刷新预制证，失败原因："+e2.getLocalizedMessage()));
		}*/
		super.refreshVoucher_actionPerformed(e);
	}
	
	
	
	/**
	 * output actionNumberSign_actionPerformed
	 */
	public void actionNumberSign_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionNumberSign_actionPerformed(e);

	}

	/**
	 * output getBizInterface method
	 */
	protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
	{
		return com.kingdee.eas.custom.bills.ContractPackageFactory.getRemoteInstance();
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
		com.kingdee.eas.custom.bills.ContractPackageInfo objectValue = new com.kingdee.eas.custom.bills.ContractPackageInfo();
		objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));

		return objectValue;
	}

}