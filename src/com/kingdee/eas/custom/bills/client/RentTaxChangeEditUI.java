/**
 * output package name
 */
package com.kingdee.eas.custom.bills.client;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.swing.JFileChooser;

import org.apache.log4j.Logger;
import org.apache.poi4cp.hssf.usermodel.HSSFCellStyle;
import org.apache.poi4cp.hssf.usermodel.HSSFFont;
import org.apache.poi4cp.hssf.usermodel.HSSFRow;
import org.apache.poi4cp.hssf.usermodel.HSSFSheet;
import org.apache.poi4cp.hssf.usermodel.HSSFWorkbook;
import org.apache.poi4cp.hssf.util.CellRangeAddress;
import org.apache.poi4cp.hssf.util.HSSFColor;
import org.apache.poi4cp.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi4cp.ss.usermodel.Cell;
import org.apache.poi4cp.ss.usermodel.CellStyle;
import org.apache.poi4cp.ss.usermodel.DataFormat;
import org.apache.poi4cp.ss.usermodel.DataFormatter;
import org.apache.poi4cp.ss.usermodel.DateUtil;
import org.apache.poi4cp.ss.usermodel.Row;
import org.apache.poi4cp.ss.usermodel.Sheet;
import org.apache.poi4cp.ss.usermodel.Workbook;
import org.apache.poi4cp.ss.usermodel.WorkbookFactory;
import org.apache.poi4cp.ss.util.RegionUtil;

import com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox;
import com.kingdee.bos.ctrl.kdf.table.IRow;
import com.kingdee.bos.ctrl.kdf.table.KDTable;
import com.kingdee.bos.ctrl.kdf.table.event.KDTEditEvent;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.query.ISQLExecutor;
import com.kingdee.bos.dao.query.SQLExecutorFactory;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.bills.IncomeSummaryCollection;
import com.kingdee.eas.custom.bills.IncomeSummaryFactory;
import com.kingdee.eas.custom.bills.RentTaxChangeEntryInfo;
import com.kingdee.eas.custom.bills.RentTaxChangeInfo;
import com.kingdee.eas.custom.businessbills.ChangeManageFactory;
import com.kingdee.eas.custom.businessbills.SalesInvoiceBillCollection;
import com.kingdee.eas.custom.businessbills.SalesInvoiceBillEntryCollection;
import com.kingdee.eas.custom.businessbills.SalesInvoiceBillEntryFactory;
import com.kingdee.eas.custom.businessbills.SalesInvoiceBillFactory;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.NumericExceptionSubItem;

/**
 * output class name
 */
public class RentTaxChangeEditUI extends AbstractRentTaxChangeEditUI
{
	private static final Logger logger = CoreUIObject.getLogger(RentTaxChangeEditUI.class);

	/**
	 * output class constructor
	 */
	public RentTaxChangeEditUI() throws Exception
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

	/**
	 * output storeFields method
	 */
	public void storeFields()
	{
		super.storeFields();
	}
	@Override
	public void onLoad() throws Exception {
		super.onLoad();
		
		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		screenSize.setSize(1470, 900);
		this.setPreferredSize(screenSize);
		
		//this.toolBar.setVisible(false);
		this.actionAttachment.setVisible(false);
		this.actionAuditResult.setVisible(false);
		//this.menuBar.setVisible(false);
		this.kDUpdate.setEnabled(true);
		this.kDUpdateBasis.setEnabled(true);
		this.kDTemplate.setEnabled(true);
		this.KDImport.setEnabled(true);
		this.kDCreateVoucher.setVisible(false);
		setContractFilter();
		setTaxRateFilter();
	}

	private void setContractFilter() {
		KDBizPromptBox bizNumberF7 = (KDBizPromptBox)this.kdtEntrys.getColumn("contractNo").getEditor().getComponent();
		EntityViewInfo entity = new EntityViewInfo(); 
		bizNumberF7.getEntityViewInfo();
		FilterInfo filter = new FilterInfo();
		filter.getFilterItems().add(new FilterItemInfo("isLast",true,CompareType.EQUALS));
		filter.getFilterItems().add(new FilterItemInfo("status","1",CompareType.EQUALS));
		filter.getFilterItems().add(new FilterItemInfo("status","2",CompareType.EQUALS));
		filter.getFilterItems().add(new FilterItemInfo("status","5",CompareType.EQUALS));
		filter.setMaskString("#0 and (#1 or #2 or #3)");
		entity.setFilter(filter); 
		bizNumberF7.setEntityViewInfo(entity);
	}
	
	/**
	 * 税率过滤条件
	 */
	private void setTaxRateFilter(){
		EntityViewInfo entity = new EntityViewInfo(); 
		FilterInfo filter = new FilterInfo();
		//设置过滤条件 
		filter.getFilterItems().add(new FilterItemInfo("startUsing",1,CompareType.EQUALS));
		filter.getFilterItems().add(new FilterItemInfo("costType.number","paymentType01",CompareType.EQUALS));
		filter.setMaskString("#0 and #1");
		entity.setFilter(filter);
		((KDBizPromptBox) kdtEntrys.getColumn("aftTax").getEditor().getComponent()).setEntityViewInfo(entity);
	}
	
	
	@Override
	protected void kDUpdate_actionPerformed(ActionEvent e) throws Exception {
		kdtEntrys.getEditManager().stopEditing();
		//verifyInput(e);
		String msg = "";
		String bizNumber = "";
		//获取分录总条数
		int count = kdtEntrys.getRowCount();
		for (int i = 0; i < count; i++) {
			//获取分录合同对象
			TenantContractInfo info = (TenantContractInfo) kdtEntrys.getRow(i).getCell("contractNo").getValue();
			//获取分录期次
			Object object  =  kdtEntrys.getRow(i).getCell("issue").getValue();
			String issue = object==null?"":object.toString();
			//通过合同编号，期次查找对应合同数据
			if(info!=null&&object!=null){
				bizNumber = bizNumber + info.getNumber();
				info = TenantContractFactory.getRemoteInstance().getTenantContractInfo("select *,Tenant.*,TenBizType.*,Entrys.*,AssEntrys.* where number = '"+info.getNumber()+"' and islast = 1 ");
				//通过合同查找对应的租金的开票信息
				BigDecimal rentInvAmount = BigDecimal.ZERO;
				//暂时注释。后面销项开票单没问题后放开
//				SalesInvoiceBillCollection saBillCollection = SalesInvoiceBillFactory.getRemoteInstance().getSalesInvoiceBillCollection("select *,contractNumber.*,entry.* where contractNumber.id = '"+info.getId()+"'");
//				for (int j = 0; j < saBillCollection.size(); j++) {
//					SalesInvoiceBillEntryCollection invoiceBillEntryCollection = SalesInvoiceBillEntryFactory.getRemoteInstance().getSalesInvoiceBillEntryCollection("select * where parent = '"+saBillCollection.get(j)+"' and periodNumber = "+issue);
//					for (int k = 0; k < invoiceBillEntryCollection.size(); k++) {
//						rentInvAmount = rentInvAmount.add(invoiceBillEntryCollection.get(k).getTotalAmount());
//					}
//				}
				String sql ="select * from  CT_BUS_TenantContractEntry where FParentId = '"+info.getId()+"' and CFIssue = '"+issue+"'" ;
				ISQLExecutor executor = SQLExecutorFactory.getRemoteInstance(sql);
				IRowSet rs = executor.executeSQL(); //获取结果集
				IRow row = kdtEntrys.getRow(i);
				row.getCell("contractNo").setValue(info);
				row.getCell("lessee").setValue(info.getTenant());
				row.getCell("TenBizType").setValue(info.getTenBizType());
				row.getCell("packetDate").setValue(info.getExportDate());
				if(rs.size()>0){
					while (rs.next()) {
						//String rateId = rs.getObject("CFtaxrateID")==null?"":rs.getObject("CFtaxrateId").toString();
						//TaxRateCollection rateCollection =  TaxRateFactory.getRemoteInstance().getTaxRateCollection("where id = '"+rateId+"' and startUsing = 1");
						row.getCell("befTaxRate").setValue(rs.getObject("CFTaxRateStr"));
						row.getCell("appDate").setValue(rs.getObject("CFappdate"));
						row.getCell("appRent").setValue(rs.getObject("CFapprent"));
						row.getCell("appPrincipal").setValue(rs.getObject("CFappprincipal"));
						row.getCell("appInterest").setValue(rs.getObject("CFappinterest"));
						BigDecimal appInterest = rs.getObject("CFappinterest")==null?BigDecimal.ZERO:new BigDecimal(rs.getObject("CFappinterest").toString());
						//变更前本金未开金额
						BigDecimal befPriNotOpenTax = BigDecimal.ZERO;
						//变更前利息未开金额
						BigDecimal befIntNotOpenTax = BigDecimal.ZERO;
						//变更前本金未开金额
						if(!info.getTenBizType().getNumber().equals("YWLX_1")){
							//（非直租项目）变更前本金未开金额 = 0-本金开票金额
							befPriNotOpenTax = BigDecimal.ZERO.subtract(rentInvAmount);
							row.getCell("befPriNotOpenTax").setValue(befPriNotOpenTax);
						}else{
							String strTax = rs.getObject("CFTaxRateStr")==null?"0":rs.getObject("CFTaxRateStr").toString();
							BigDecimal befTax = new BigDecimal(strTax);
							BigDecimal tax = BigDecimal.ZERO;
							if(befTax.compareTo(BigDecimal.ONE)==1||befTax.compareTo(BigDecimal.ONE)==0){
								tax = befTax.divide(new BigDecimal(100));
							}else{
								tax = befTax;
							}
							//（直租项目）变更前本金未开金额 = 应收本金 - 本金开票金额
							String appPrincipalSrt = rs.getObject("CFappprincipal")==null?"0":rs.getObject("CFappprincipal").toString();
							BigDecimal appPrincipal = new BigDecimal(appPrincipalSrt);
							//BigDecimal amount = appPrincipal.divide((BigDecimal.ONE.add(tax)),2,BigDecimal.ROUND_HALF_EVEN);
							//BigDecimal priAmount = amount.multiply(tax).setScale(2, BigDecimal.ROUND_HALF_EVEN);
							befPriNotOpenTax = appPrincipal.subtract(rentInvAmount);
							row.getCell("befPriNotOpenTax").setValue(befPriNotOpenTax);
						}
						//变更前利息未开金额
						BigDecimal appInterestNoTax = rs.getObject("CFNoTaxInterest")==null?BigDecimal.ZERO:new BigDecimal(rs.getObject("CFNoTaxInterest").toString());
						//利息税额 = 应收利息-不含税利息
						BigDecimal interestTax = appInterest.subtract(appInterestNoTax);
						//----------------利息开票金额来源尚不清楚，此处利息开票金额暂时写死，后续需要进行调整-------------------
						BigDecimal intInvAmount = BigDecimal.ZERO;
						befIntNotOpenTax = interestTax.subtract(intInvAmount);
						row.getCell("befIntNotOpenTax").setValue(befIntNotOpenTax);
						//变更本金税金
						row.getCell("changePriTax").setValue(adjTaxCount(rs.getObject("CFTaxRateStr"),row.getCell("aftTaxRate").getValue(),befPriNotOpenTax));
						//变更利息税金
						row.getCell("changeIntTax").setValue(adjTaxCount(rs.getObject("CFTaxRateStr"),row.getCell("aftTaxRate").getValue(),befIntNotOpenTax));
					}
				}else{
					if("".equals(msg)){
						msg = msg+"合同号为："+info.getNumber()+"不存在"+issue+"期次";
					}else{
						msg = msg+"/合同号为："+info.getNumber()+"不存在"+issue+"期次";
					}
				}
			}else if(info == null&&object !=null){
				if("".equals(msg)){
					msg = msg+"第"+(i+1)+"行合同号编号为空";
				}else{
					msg = msg+"/第"+(i+1)+"行合同号编号为空";
				}
			}else if(info!=null&&object == null){
				if("".equals(msg)){
					msg = msg+"第"+(i+1)+"行期次为空";
				}else{
					msg = msg+"/第"+(i+1)+"行期次为空";
				}
			}else{
				if("".equals(msg)){
					msg = msg+"第"+(i+1)+"行数据不完整";
				}else{
					msg = msg+"/第"+(i+1)+"行数据不完整";
				}
			}
		}
		if(!"".equals(msg)){
			MsgBox.showInfo(msg);
		}else if(!"".equals(bizNumber)){
			MsgBox.showInfo("数据更新成功");
		}
		//IncomeDisUtil.incomeCount("123456");
		super.kDUpdate_actionPerformed(e);
	}
	
	/**
	 * 变更本金税金、变更利息税金计算公式
	 * @param berTax
	 * @param aftTax
	 * @param amount
	 * @return
	 */
	private BigDecimal adjTaxCount(Object berTax,Object aftTax,Object amount){
		BigDecimal adjustTax = new BigDecimal(0.0000);
		if(berTax!=null&&aftTax!=null&&amount!=null){
			BigDecimal decimalBerTax = (new BigDecimal(berTax.toString())).divide(BigDecimal.valueOf(100));
			BigDecimal decimalaftTax = (new BigDecimal(aftTax.toString())).divide(BigDecimal.valueOf(100));
			BigDecimal decimaladjAmount = new BigDecimal(amount.toString());
			if(decimalBerTax.compareTo(BigDecimal.ZERO)==1&&decimalaftTax.compareTo(BigDecimal.ZERO)==1){
				BigDecimal befAdj = (decimaladjAmount.divide(decimalBerTax.add(BigDecimal.ONE),2,BigDecimal.ROUND_HALF_UP)).multiply(decimalBerTax);
				BigDecimal aftAdj = (decimaladjAmount.divide(decimalaftTax.add(BigDecimal.ONE),2,BigDecimal.ROUND_HALF_UP)).multiply(decimalaftTax);
				adjustTax =  aftAdj.subtract(befAdj);
			}
		}
		return adjustTax;
	}
	
	@Override
	protected void verifyInput(ActionEvent e) throws Exception {
		for (Iterator iterator = editData.getEntrys().iterator(); iterator.hasNext();) {
			RentTaxChangeEntryInfo entry = (RentTaxChangeEntryInfo) iterator.next();
		    if(entry.getIssue()==null){
		        MsgBox.showWarning(this, "期次不能为空！");
		        SysUtil.abort();
		    }
		    if(entry.getContractNo()==null){
		    	 MsgBox.showWarning(this, "业务合同编号不能为空！");
		    	 SysUtil.abort();
		    }
		    if(entry.getAftTaxRate()==null){
		    	 MsgBox.showWarning(this, "变更后税率不能为空！");
		    	 SysUtil.abort();
		    }
		}	
		super.verifyInput(e);
	}
	//刷新租金序列按钮逻辑
	@Override
	protected void kDUpdateBasis_actionPerformed(ActionEvent e)
	throws Exception {
		kdtEntrys.getEditManager().stopEditing();
		try{
			verifyInput(e);
			RentTaxChangeInfo changeInfo = this.editData;
			changeInfo.put("updateRent", true);
			actionSave_actionPerformed(e);
			MsgBox.showConfirm2("租金序列税率变更成功");
		}catch (Exception e2) {
			throw new  EASBizException(new NumericExceptionSubItem("",e2.getMessage()));
		}
		
		super.kDUpdateBasis_actionPerformed(e);
	}
	
	/**
	 * 数据导入
	 */
	@Override
	protected void KDImport_actionPerformed(ActionEvent e) throws Exception {
		try {
			//获取解析excel后得到的数据
			List<Map<String, Object>> list = setExcelImport();
			if(list != null){
				for (int i = 0; i < list.size(); i++) {
					int rowCount =  kdtEntrys.getRowCount();
					Map<String, Object> map =  list.get(i);
					if(i<rowCount){
						IRow row = kdtEntrys.getRow(i);
						if(map.get("contractNo")!=null){
							TenantContractCollection tenantContractCollection = TenantContractFactory.getRemoteInstance().getTenantContractCollection("where number='"+map.get("contractNo")+"'");
							if(tenantContractCollection.size()>0){
								row.getCell("contractNo").setValue(tenantContractCollection.get(0));
							}else{
								kdtEntrys.removeRows();
								throw new Exception("没有找到对应的合同，合同编码为："+map.get("contractNo"));
							}
						}
						if(map.get("issue")!=null){
							row.getCell("issue").setValue(map.get("issue"));
						}
						if(map.get("taxRate")!=null){
							if(isNumeric(map.get("taxRate").toString())){
								Long number =Math.round(new Double(map.get("taxRate").toString()));
								row.getCell("aftTaxRate").setValue(number.toString());
							}else{
								kdtEntrys.removeRows();
								throw new Exception("税率格式不对："+map.get("taxRate"));
							}
						}
					}else{
						IRow row = kdtEntrys.addRow();
						if(map.get("contractNo")!=null){
							TenantContractCollection tenantContractCollection = TenantContractFactory.getRemoteInstance().getTenantContractCollection("where number='"+map.get("contractNo")+"'");
							if(tenantContractCollection.size()>0){
								row.getCell("contractNo").setValue(tenantContractCollection.get(0));
							}else{
								kdtEntrys.removeRows();
								throw new Exception("没有找到对应的合同，合同编码为："+map.get("contractNo"));
							}
						}
						if(map.get("issue")!=null){
							row.getCell("issue").setValue(map.get("issue"));
						}
						if(map.get("taxRate")!=null){
							if(isNumeric(map.get("taxRate").toString())){
								Long number =Math.round(new Double(map.get("taxRate").toString()));
								row.getCell("aftTaxRate").setValue(number.toString());
							}else{
								kdtEntrys.removeRows();
								throw new Exception("税率格式不对："+map.get("taxRate"));
							}
						}
					}
				}
			MsgBox.showConfirm2("数据导入成功！");
			}
		} catch (Exception e2) {
			MsgBox.showConfirm2("数据导入失败，失败原因："+e2.getMessage());
			e2.printStackTrace();
		}
		//super.KDImport_actionPerformed(e);
	}
	
	/**
	 * 模板导出
	 */
	@Override
	protected void kDTemplate_actionPerformed(ActionEvent e) throws Exception {
		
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
				File file = new File(url+"\\租金序列税率变更模板.xls");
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
				HSSFSheet sheet = workBook.createSheet("租金序列税率变更");       //创建工作表（Excel页签）
				sheet.setDefaultRowHeightInPoints(10);                //设置行高
				HSSFRow row = sheet.createRow(0); //创建Excel的第一行
				row.createCell(0).setCellValue("租金序列税率");        //给第一行的单元格赋值    
				row.getCell(0).setCellStyle(cellStyle);
				row.getCell(0).getCellStyle().setFont(font);         //设置字体格式   (注意：字体样式写在单元格样式后)
				//row1.setRowStyle(cellStyle);                       //将样式应用到行，但有些样式只对单元格起作用
				//合并单元格          构造参数依次为起始行，截至行，起始列， 截至列
				CellRangeAddress cellRangeAddress = new CellRangeAddress(0,0,0,2); 
				sheet.addMergedRegion(cellRangeAddress);
				//添加边框
	            RegionUtil.setBorderTop(1, cellRangeAddress, sheet, workBook);
	            RegionUtil.setBorderBottom(1, cellRangeAddress, sheet, workBook);
	            RegionUtil.setBorderLeft(1, cellRangeAddress, sheet, workBook);
	            RegionUtil.setBorderRight(1, cellRangeAddress, sheet, workBook);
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
				row0.createCell(1).setCellValue("租金期次");
				row0.createCell(2).setCellValue("变更税率");
				row0.getCell(0).setCellStyle(style1);
				row0.getCell(1).setCellStyle(style1);
				row0.getCell(2).setCellStyle(style1);
				HSSFRow row1 = sheet.createRow(2);
				CellStyle style2 = workBook.createCellStyle();
				style2.setAlignment(HSSFCellStyle.ALIGN_CENTER); // 水平居中 
				style2.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER); // 上下居中
				row1.createCell(0).setCellValue("contractNo");
				row1.createCell(1).setCellValue("issue");
				row1.createCell(2).setCellValue("taxRate");
				row1.getCell(0).setCellStyle(style2);
				row1.getCell(1).setCellStyle(style2);
				row1.getCell(2).setCellStyle(style2);
				//File srcFile = new File(url);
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
				MsgBox.showConfirm2("基础资产税率变更模板导出成功！");
			}
		} catch (Exception e2) {
			// TODO: handle exception
			e2.printStackTrace();
			throw new  EASBizException(new NumericExceptionSubItem("","模板导出失败，失败原因："+e2.getMessage()));
		}
		//super.kDTemplate_actionPerformed(e);
	}
	
	/**
	 * 黄学恒：导入逻辑代码
	 * @param tblMain
	 * @return
	 * @throws Exception
	 */
	protected static List<Map<String, Object>> setExcelImport() throws Exception {
		Date date = new Date();
		//注意日期格式是HH-mm-SS，不是HH:mm:SS   Excel文件名不允许有":"
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH-mm-SS");  
		String now = sdf.format(date);
		//获取用户选择的导入的文件
		String url = null ;
		String dec = null ;
		JFileChooser chooser = new JFileChooser();
		chooser.setFileSelectionMode(JFileChooser.FILES_ONLY);//设置只能选择文件
		int returnVal = chooser.showOpenDialog(null);
		if(returnVal == JFileChooser.APPROVE_OPTION) {
			url =chooser.getSelectedFile().getPath() ;
			File fileParent = new File(url);
			InputStream inputStream = new FileInputStream(fileParent);
			String fileName  = fileParent.getName();
			String fileType  = fileName.substring(fileName.lastIndexOf("."));
			if (!fileType.toUpperCase().equals(".XLS")&&!fileType.toUpperCase().equals(".XLSX")) {
				throw new EASBizException(new NumericExceptionSubItem("","文件类型错误"));
			}
			return readeExcelData(inputStream,0,2,3);
		}else{
			return null;
		}
	}
	
	/**
	 * 黄学恒：导入逻辑代码
	 * @param excelInputSteam 输入流
	 * @param sheetNumber  sheet页号
	 * @param headerNumber 头部行号
	 * @param rowStart  数据开始行
	 * @return
	 * @throws IOException
	 * @throws InvalidFormatException
	 * @throws EASBizException
	 */
	public static List<Map<String, Object>> readeExcelData(InputStream excelInputSteam,
			int sheetNumber,
			int headerNumber,
			int rowStart) throws IOException, InvalidFormatException, EASBizException {
		try {
			//需要的变量以及要返回的数据
			List<Map<String, Object>> result = new ArrayList<Map<String, Object>>();
			List<String> headers = new ArrayList<String>();
			//生成工作表
			Workbook workbook = WorkbookFactory.create(excelInputSteam);
			Sheet sheet = workbook.getSheetAt(sheetNumber);
			Row header = sheet.getRow(headerNumber);
			//最后一行数据
			int rowEnd = sheet.getLastRowNum();
			DataFormatter dataFormatter = new DataFormatter();
			//获取标题信息
			for (int i = 0; i < header.getLastCellNum(); ++i) {
				Cell cell = header.getCell(i);
				headers.add(dataFormatter.formatCellValue(cell));
			}
			//获取内容信息
			for (int i = rowStart; i <= rowEnd; ++i) {
				Row currentRow = sheet.getRow(i);
				if (currentRow == null) {
					continue;
				}
				Map<String, Object> dataMap = new HashMap<String, Object>();
				for (int j = 0; j < currentRow.getLastCellNum(); ++j) {
					//将null转化为Blank
					Cell data = currentRow.getCell(j, Row.CREATE_NULL_AS_BLANK);
					if (data == null) {     //感觉这个if有点多余
						dataMap.put(headers.get(j), null);
					} else {
						switch (data.getCellType()) {   //不同的类型分别进行存储
						case Cell.CELL_TYPE_STRING:
							dataMap.put(headers.get(j), data.getRichStringCellValue().getString());
							break;
						case Cell.CELL_TYPE_NUMERIC:
							if(!headers.get(j).equals("period")){
								if (DateUtil.isCellDateFormatted(data)) {
									dataMap.put(headers.get(j), data.getDateCellValue());
								} else {
									dataMap.put(headers.get(j), data.getNumericCellValue());
								}
							}else{
								data.setCellType(Cell.CELL_TYPE_STRING);
								dataMap.put(headers.get(j), data.getStringCellValue());
							}
							break;
						case Cell.CELL_TYPE_FORMULA:
							dataMap.put(headers.get(j), data.getCellFormula());
							break;
						case Cell.CELL_TYPE_BOOLEAN:
							dataMap.put(headers.get(j), data.getBooleanCellValue());
							break;
						default:
							dataMap.put(headers.get(j), null);
						}
					}
				}
				result.add(dataMap);
			}
			return result;
		} catch (Exception e) {
			e.printStackTrace();
			throw new EASBizException(new NumericExceptionSubItem("","数据导入异常，失败原因为："+e.getMessage()));
		}finally{
			try {
				excelInputSteam.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
	
	@Override
	protected void kdtEntrys_editStopped(KDTEditEvent e) throws Exception {
		super.kdtEntrys_editStopped(e);
		int rowIndex = e.getRowIndex();
		IRow row = kdtEntrys.getRow(rowIndex);
		if(e.getColIndex()==kdtEntrys.getColumnIndex("aftTaxRate")){
			BigDecimal aftTax = new  BigDecimal(0.00); 
			Object aftTaxRate =  row.getCell("aftTaxRate").getValue();
			aftTax = aftTaxRate == null?BigDecimal.ZERO:new BigDecimal(aftTaxRate.toString());
			BigDecimal befTax = new BigDecimal(0.00);
			Object befTaxRate = row.getCell("befTaxRate").getValue();
			befTax = befTaxRate == null?BigDecimal.ZERO:new BigDecimal(befTaxRate.toString());
			row.getCell("changePriTax").setValue(adjTaxCount(befTax, aftTax, row.getCell("befPriNotOpenTax").getValue()));
			row.getCell("changeIntTax").setValue(adjTaxCount(befTax, aftTax, row.getCell("befIntNotOpenTax").getValue()));
		}
		if(e.getColIndex()==kdtEntrys.getColumnIndex("contractNo")){
			//获取分录合同对象
			TenantContractInfo info = (TenantContractInfo) row.getCell("contractNo").getValue();
			if(info!=null){
				info = TenantContractFactory.getRemoteInstance().getTenantContractInfo("select *,Tenant.*,TenBizType.*,Entrys.*,AssEntrys.* where number = '"+info.getNumber()+"' and islast = 1 ");
				row.getCell("contractNo").setValue(info);
				row.getCell("lessee").setValue(info.getTenant());
				row.getCell("TenBizType").setValue(info.getTenBizType());
				row.getCell("packetDate").setValue(info.getExportDate());
			}
			row.getCell("changePriTax").setValue(null);
			row.getCell("changeIntTax").setValue(null);
			row.getCell("befPriNotOpenTax").setValue(null);
			row.getCell("befIntNotOpenTax").setValue(null);
			row.getCell("befTaxRate").setValue(null);
			row.getCell("appDate").setValue(null);
			row.getCell("appRent").setValue(null);
			row.getCell("appPrincipal").setValue(null);
			row.getCell("appInterest").setValue(null);
			row.getCell("issue").setValue(null);
			
		}
		if(e.getColIndex()==kdtEntrys.getColumnIndex("issue")){
			//获取分录合同对象
			TenantContractInfo info = (TenantContractInfo) row.getCell("contractNo").getValue();
			Object object  =  row.getCell("issue").getValue();
			String issue = object==null?"":object.toString();
			if(info!=null&&object!=null){
				//actionUpdateDtata()
				//通过合同查找对应的租金的开票信息
				BigDecimal rentInvAmount = BigDecimal.ZERO;
				//暂时注释。后面销项开票单没问题后放开
//				SalesInvoiceBillCollection saBillCollection = SalesInvoiceBillFactory.getRemoteInstance().getSalesInvoiceBillCollection("select *,contractNumber.*,entry.* where contractNumber.id = '"+info.getId()+"'");
//				for (int j = 0; j < saBillCollection.size(); j++) {
//					SalesInvoiceBillEntryCollection invoiceBillEntryCollection = SalesInvoiceBillEntryFactory.getRemoteInstance().getSalesInvoiceBillEntryCollection("select * where parent = '"+saBillCollection.get(j)+"' and periodNumber = "+issue);
//					for (int k = 0; k < invoiceBillEntryCollection.size(); k++) {
//						rentInvAmount = rentInvAmount.add(invoiceBillEntryCollection.get(k).getTotalAmount());
//					}
//				}
				info = TenantContractFactory.getRemoteInstance().getTenantContractInfo("select *,Tenant.*,TenBizType.*,Entrys.*,AssEntrys.* where number = '"+info.getNumber()+"' and islast = 1 ");
				String sql ="select * from  CT_BUS_TenantContractEntry where FParentId = '"+info.getId()+"' and CFIssue = '"+issue+"'" ;
				ISQLExecutor executor = SQLExecutorFactory.getRemoteInstance(sql);
				IRowSet rs = executor.executeSQL(); //获取结果集
				if(rs.size()>0){
					while (rs.next()) {
						//String rateId = rs.getObject("CFtaxrateID")==null?"":rs.getObject("CFtaxrateId").toString();
						//TaxRateCollection rateCollection =  TaxRateFactory.getRemoteInstance().getTaxRateCollection("where id = '"+rateId+"' and startUsing = 1");
						row.getCell("befTaxRate").setValue(rs.getObject("CFTaxRateStr"));
						row.getCell("appDate").setValue(rs.getObject("CFappdate"));
						row.getCell("appRent").setValue(rs.getObject("CFapprent"));
						row.getCell("appPrincipal").setValue(rs.getObject("CFappprincipal"));
						row.getCell("appInterest").setValue(rs.getObject("CFappinterest"));
						BigDecimal appInterest = rs.getObject("CFappinterest")==null?BigDecimal.ZERO:new BigDecimal(rs.getObject("CFappinterest").toString());
						//变更前本金未开金额
						BigDecimal befPriNotOpenTax = BigDecimal.ZERO;
						//变更前利息未开金额
						BigDecimal befIntNotOpenTax = BigDecimal.ZERO;
						//变更前本金未开金额
						if(!info.getTenBizType().getNumber().equals("YWLX_1")){
							//（非直租项目）变更前本金未开金额 = 0-本金开票金额
							befPriNotOpenTax = BigDecimal.ZERO.subtract(rentInvAmount);
							row.getCell("befPriNotOpenTax").setValue(befPriNotOpenTax);
						}else{
							String strTax = rs.getObject("CFTaxRateStr")==null?"0":rs.getObject("CFTaxRateStr").toString();
							BigDecimal befTax = new BigDecimal(strTax);
							BigDecimal tax = BigDecimal.ZERO;
							if(befTax.compareTo(BigDecimal.ONE)==1||befTax.compareTo(BigDecimal.ONE)==0){
								tax = befTax.divide(new BigDecimal(100));
							}else{
								tax = befTax;
							}
							//（直租项目）变更前本金未开金额 = 应收本金 - 本金开票金额
							String appPrincipalSrt = rs.getObject("CFappprincipal")==null?"0":rs.getObject("CFappprincipal").toString();
							BigDecimal appPrincipal = new BigDecimal(appPrincipalSrt);
							//BigDecimal amount = appPrincipal.divide((BigDecimal.ONE.add(tax)),2,BigDecimal.ROUND_HALF_EVEN);
							//BigDecimal priAmount = amount.multiply(tax).setScale(2, BigDecimal.ROUND_HALF_EVEN);
							befPriNotOpenTax = appPrincipal.subtract(rentInvAmount);
							row.getCell("befPriNotOpenTax").setValue(befPriNotOpenTax);
						}
						//变更前利息未开金额
						BigDecimal appInterestNoTax = rs.getObject("CFNoTaxInterest")==null?BigDecimal.ZERO:new BigDecimal(rs.getObject("CFNoTaxInterest").toString());
						//利息税额 = 应收利息-不含税利息
						BigDecimal interestTax = appInterest.subtract(appInterestNoTax);
						//----------------利息开票金额来源尚不清楚，此处利息开票金额暂时写死，后续需要进行调整-------------------
						BigDecimal intInvAmount = BigDecimal.ZERO;
						befIntNotOpenTax = interestTax.subtract(intInvAmount);
						row.getCell("befIntNotOpenTax").setValue(befIntNotOpenTax);
						//变更本金税金
						row.getCell("changePriTax").setValue(adjTaxCount(rs.getObject("CFTaxRateStr"),row.getCell("aftTaxRate").getValue(),befPriNotOpenTax));
						//变更利息税金
						row.getCell("changeIntTax").setValue(adjTaxCount(rs.getObject("CFTaxRateStr"),row.getCell("aftTaxRate").getValue(),befIntNotOpenTax));
					}
				}else{
					row.getCell("changePriTax").setValue(null);
					row.getCell("changeIntTax").setValue(null);
					row.getCell("befPriNotOpenTax").setValue(null);
					row.getCell("befIntNotOpenTax").setValue(null);
					row.getCell("befTaxRate").setValue(null);
					row.getCell("appDate").setValue(null);
					row.getCell("appRent").setValue(null);
					row.getCell("appPrincipal").setValue(null);
					row.getCell("appInterest").setValue(null);
					MsgBox.showConfirm2("合同："+info.getNumber()+",不存在期次为"+issue+"的租金序列");
				}
			}else{
				row.getCell("changePriTax").setValue(null);
				row.getCell("changeIntTax").setValue(null);
				row.getCell("befPriNotOpenTax").setValue(null);
				row.getCell("befIntNotOpenTax").setValue(null);
				row.getCell("befTaxRate").setValue(null);
				row.getCell("appDate").setValue(null);
				row.getCell("appRent").setValue(null);
				row.getCell("appPrincipal").setValue(null);
				row.getCell("appInterest").setValue(null);
			}
		}
		
	}
	
	/**
	 * 校验是否为数字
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
		return com.kingdee.eas.custom.bills.RentTaxChangeFactory.getRemoteInstance();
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
		com.kingdee.eas.custom.bills.RentTaxChangeInfo objectValue = new com.kingdee.eas.custom.bills.RentTaxChangeInfo();
		objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));

		return objectValue;
	}

}