/**
 * output package name
 */
package com.kingdee.eas.custom.client;

import java.awt.event.*;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.JFileChooser;

import org.apache.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.streaming.SXSSFCell;
import org.apache.poi.xssf.streaming.SXSSFRow;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;

import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ui.face.IUIWindow;
import com.kingdee.bos.ui.face.UIFactory;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.bos.ctrl.kdf.table.ICell;
import com.kingdee.bos.ctrl.kdf.table.IRow;
import com.kingdee.bos.ctrl.swing.KDWorkButton;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.base.permission.client.longtime.ILongTimeTask;
import com.kingdee.eas.base.permission.client.longtime.LongTimeDialog;
import com.kingdee.eas.base.permission.client.util.UITools;
import com.kingdee.eas.basedata.master.cssp.CustomerInfo;


import com.kingdee.eas.common.client.UIFactoryName;
import com.kingdee.eas.custom.DateUtil;
import com.kingdee.eas.custom.basedata.BizTypeInfo;
import com.kingdee.eas.custom.basedata.TenBizType;
import com.kingdee.eas.custom.basedata.TenBizTypeInfo;
import com.kingdee.eas.custom.basedata.TenantBizTypeInfo;
import com.kingdee.eas.custom.client.DisCheckReport.Field;
import com.kingdee.eas.custom.util.UtilClass;
import com.kingdee.eas.fm.common.FMIsqlFacadeFactory;
import com.kingdee.eas.framework.*;
import com.kingdee.eas.framework.report.util.KDTableUtil;
import com.kingdee.eas.framework.report.util.RptTableColumn;
import com.kingdee.eas.framework.report.util.RptTableHeader;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.MsgBox;


import com.kingdee.jdbc.rowset.IRowSet;

/**
 * output class name
 */
public class IncomeBookInternalReport extends AbstractIncomeBookInternalReport
{
    private static final Logger logger = CoreUIObject.getLogger(IncomeBookInternalReport.class);
   
    //表头
    private RptTableHeader tableHeader = null;
    //业务合同号
    private String tenantContractStr = null;
    //租赁类型
    private TenBizTypeInfo tenantBizTypeInfo = null;
    //收入类型
    private String incomeTypes = null;
    //部门
    private String departments = null;
    //承租人
    private CustomerInfo customer = null;
    //起租日起
    private Date rentStartDate = null;
    //起租日止
    private Date rentEndDate = null;
    private List<IncomeBookInternalHeadBean> resultList = null;

    
    private List<String> periodList = null;
    
    private int currentPage = 1;
    private final int perpage = 1000;
    private int pages = 0;
    /**
     * output class constructor
     */
    public IncomeBookInternalReport() throws Exception
    {
        super();
    }
    class Field {
		public String getName() {
			return name;
		}

		public String getLabel() {
			return label;
		}
		
		public String getGroup() {
			return group;
		}

		String name;
		String label;
		String group;

		public Field(String name, String label, String group) {
			this.name = name;
			this.label = label;
			this.group = group;
		}
	}
    
    private RptTableHeader constructTableHeader(){
    	List<Field> fields = new ArrayList<Field>();
    	fields.add(new Field("所属公司","所属公司","所属公司"));
    	fields.add(new Field("业务合同号","业务合同号","业务合同号"));
    	fields.add(new Field("版本号","版本号","版本号"));
    	fields.add(new Field("承租人","承租人","承租人"));
    	fields.add(new Field("租赁类型","租赁类型","租赁类型"));
    	fields.add(new Field("收入类型","收入类型","收入类型"));
    	fields.add(new Field("部门","部门","部门"));
    	fields.add(new Field("分成比例","分成比例","分成比例"));
    	fields.add(new Field("行业一级分类","行业一级分类","行业一级分类"));
    	fields.add(new Field("行业二级分类","行业二级分类","行业二级分类"));
    	fields.add(new Field("行业三级分类","行业三级分类","行业三级分类"));
    	fields.add(new Field("起租日","起租日","起租日"));
    	fields.add(new Field("到期日","到期日","到期日"));
    	fields.add(new Field("封包日","封包日","封包日"));
    	fields.add(new Field("发行日","发行日","发行日"));
    	fields.add(new Field("出表日","出表日","出表日"));
    	//会计期间行列转换
    	if(this.periodList != null && this.periodList.size() > 0) {
    		for(int i = 0; i < this.periodList.size(); i ++) {
    			String period = this.periodList.get(i);
    			fields.add(new Field(period,period,period));
    		}
    	}
    	
    	RptTableHeader header = new RptTableHeader();
		RptTableColumn col = null;
		String labels[][] = new String[1][fields.size()];
		for (int i = 0; i < fields.size(); i++) {
			Field fld = fields.get(i);
			col = new RptTableColumn(fld.getName());
			col.setWidth(150);
			if (!"业务合同号".equals(fld.getName())
					&& !"承租人".equals(fld.getName())
					&& !"租赁类型".equals(fld.getName())
					&& !"收入类型".equals(fld.getName())) {
				// 数量右对齐
				col.setAligment(2);
				col.setFormatPattern("##,##0.00");
			} 
			header.addColumn(col);
			labels[0][i] = fld.getGroup();

		}
		header.setLabels(labels, true);
		return header;
    }
    @Override
    public void onLoad()throws Exception{
    	super.onLoad();
    	this.searchBtn.setEnabled(true);
    	this.btnExportAll.setEnabled(true);
    	this.btnPre.setEnabled(true);
    	this.btnNext.setEnabled(true);
    	
    	this.initTable();
		
    	int year = DateUtil.getYear(new Date());
    	Date firstDayOfThisYear = DateUtil.getFirstDayOfThisMonth(year, 1);
		this.rentStart.setValue(firstDayOfThisYear);
		this.rentEnd.setValue(new Date());
		
		this.setUITitle("收入台账（内部考核）（新）");
    }
    
    private void initTable() {
    	tblMain.checkParsed();
		tblMain.removeColumns();
		tableHeader = constructTableHeader();
		KDTableUtil.setHeader(tableHeader, tblMain);

		tblMain.checkParsed();
		tblMain.getSelectManager().setSelectMode(10);
		tblMain.setEditable(false);
    }
    
    @Override
    public void actionPrePage_actionPerformed(ActionEvent e) throws Exception {
    	if(this.currentPage == 1) return;
    	this.caculatePage(-1);
    	tblMain.removeRows();
    	this.initTable();
    	this.insertRows();
		this.endDataFill();
    }
    
    @Override
    public void actionNextPage_actionPerformed(ActionEvent e) throws Exception {
    	if(this.currentPage == this.pages) return;
    	this.caculatePage(1);
    	tblMain.removeRows();
    	this.initTable();
    	this.insertRows();
		this.endDataFill();
    }
    
    // 计算分页
    private void caculatePage(int op) throws Exception {
    	this.pages = this.resultList.size() / perpage;
    	int lastPage = this.resultList.size() % perpage;
    	if(lastPage > 0) {
    		pages = pages + 1;
    	}
    	//
    	this.currentPage = this.currentPage + op;
    	if(this.currentPage < 1) this.currentPage = 1;
    	if(this.currentPage > pages) this.currentPage = pages;
    	//
    	this.currentPageDisplay.setText("第"+this.currentPage+"页/共"+pages+"页");
    }

    @Override
    public void actionBtu_actionPerformed(ActionEvent e) throws Exception {
    	this.verifyParam();
    	tblMain.removeRows();
    	LongTimeDialog dialog = UITools.getDialog(this);
    	dialog.setLongTimeTask(new ILongTimeTask() {
	    	public Object exec() throws Exception {
		    	Thread.sleep(500); 
		    	queryPeriod();
		    	queryData();
		    	caculatePage(0);
		    	return null;
	    	}
    	    public void afterExec(Object result) throws Exception {
    	    }
	    });
	    dialog.show();
	    
	    this.initTable();
    	this.insertRows();
		this.endDataFill();
    }
    
    
    private void endDataFill() {
		tblMain.setRefresh(true);
		tblMain.revalidate();
		tblMain.getGroupManager().setTotalize(false);
		tblMain.getGroupManager().group();
	}
    private void queryPeriod() throws Exception {
    	this.periodList = new ArrayList<String>();
    	StringBuilder sql = new StringBuilder();
    	sql.append(" /*dialect*/ ");
    	sql.append(" SELECT ");
    	sql.append(" 	DISTINCT CONCAT(SUBSTRING(A.CFPeriod,1,4),'-',SUBSTRING(A.CFPeriod,5,6)) AS PERIOD ");
    	sql.append(" FROM ");
    	sql.append(" 	CT_BUS_TenantCRCE A ");
    	sql.append(" INNER JOIN CT_BUS_TENANTCONTRACT B ON A.FPARENTID=B.FID  ");
    	sql.append(" WHERE A.CFPeriod IS NOT NULL ");
    	sql.append(" 		AND B.CFIsLast='1' ");
    	// 查询条件
    	if(this.tenantBizTypeInfo != null) {
    		TenBizTypeInfo tenantBizTypeInfo =  (TenBizTypeInfo) this.tenantType.getValue();
    		BOSUuid bizType = tenantBizTypeInfo.getId();
    	
    		sql.append("and B.CFTenBizTypeID = '"+bizType+"'");
    	}
    	if(this.customer != null) {
    		CustomerInfo customer = (CustomerInfo) this.tenant.getValue();
    		BOSUuid tenants = customer.getId();
    		sql.append("and B.CFTenantID = '"+tenants+"' ");
    	}
    	
    	if(this.tenantContractStr != null) {
		sql.append(" and  B.FNumber  like '%" + this.tenantContractStr + "%' ");
	    }
    	if(this.departments != null) {
		sql.append(" and B.CFDepartStr like '%"+this.departments+"%' ");
	   }
    	if(this.rentStartDate != null) {
    		String start = DateUtil.convert2String(this.rentStartDate, "yyyy-MM-dd") + " ";
    		sql.append(" and  B.CFStartDate   >= N'" + start + "' ");
    	}
    	if(this.rentEndDate != null) {
    		String end = DateUtil.convert2String(this.rentEndDate, "yyyy-MM-dd") + " 23:59:59";
    		sql.append(" and  B.CFStartDate   <= N'" + end + "' ");
    	}
    
    	IRowSet rs = FMIsqlFacadeFactory.getRemoteInstance().executeQuery(sql.toString(), new Object[]{});
   
    	while(rs.next()){
    		this.periodList.add(rs.getString("PERIOD"));
    	}
    	// 排序
    	Collections.sort(this.periodList, new Comparator<String>() {
            @Override
            public int compare(String s1, String s2) {
                return  s1.compareTo(s2);
            }
        });
    }
    
    private void queryData() throws Exception {
    	this.resultList = new ArrayList<IncomeBookInternalHeadBean>();
    	StringBuilder sql = new StringBuilder();
    	sql.append(" /*dialect*/ ");
    	sql.append(" select * from CV_A_IncomeBookInternal where 1=1 ");
    	if(this.tenantContractStr != null) {
    		sql.append(" and  contractNumber  like '%" + this.tenantContractStr + "%' ");
    	}
    	if(this.rentStartDate != null) {
    		String start = DateUtil.convert2String(this.rentStartDate, "yyyy-MM-dd") + " 00:00:00";
    		sql.append(" and  startDate   >= N'" + start + "' ");
    	}
    	if(this.rentEndDate != null) {
    		String end = DateUtil.convert2String(this.rentEndDate, "yyyy-MM-dd") + " 23:59:59";
    		sql.append(" and  startDate   <= N'" + end + "' ");
    	}
    	if(this.departments != null) {
    		sql.append(" and department='"+this.departments+"' ");
    	}
    	if(this.tenantBizTypeInfo != null){
    		sql.append(" and rentType ='"+this.tenantBizTypeInfo.getName()+ "' ");
    	}
    	if("咨询费收入".equals(this.incomeTypes) ) {
    		sql.append(" and incomeType ='咨询费收入' ");
    	} else if ("利息收入".equals(this.incomeTypes)){
    		sql.append(" and incomeType= '利息收入' ");
    	} else if ("手续费收入".equals(this.incomeTypes)){
    		sql.append(" and incomeType= '手续费收入' ");
    	}
      	if(this.customer != null){
    		sql.append("and tenantName='"+this.customer.getName()+"'");
    	}
    	sql.append(" order by companyNumber, contractNumber, incomeType, period ");
    	IRowSet rs = FMIsqlFacadeFactory.getRemoteInstance().executeQuery(sql.toString(), new Object[]{});
    	//
    	IncomeBookInternalHeadBean currentHead = null;
    	while(rs.next()){
    		if(currentHead == null 
    				|| !rs.getString("companyNumber").equals(currentHead.getCompanyNumber())
    				|| !rs.getString("contractNumber").equals(currentHead.getContractNumber())
    				|| !rs.getString("incomeType").equals(currentHead.getIncomeType())) {
    			currentHead = new IncomeBookInternalHeadBean();
    			this.resultList.add(currentHead);
    			//
    			currentHead.setCompanyNumber(rs.getString("companyNumber"));
    			currentHead.setCompany(rs.getString("company"));
        		currentHead.setContractNumber(rs.getString("contractNumber"));
        		currentHead.setVersion(rs.getString("version"));
        		currentHead.setTenantName(rs.getString("tenantName"));
        		currentHead.setRentType(rs.getString("rentType"));
        		currentHead.setIncomeType(rs.getString("incomeType"));
        		currentHead.setDepartment(rs.getString("department"));
        		currentHead.setRate(rs.getString("rate"));
        		currentHead.setLevel1(rs.getString("level1"));
        		currentHead.setLevel2(rs.getString("level2"));
        		currentHead.setLevel3(rs.getString("level3"));
        		currentHead.setStartDate(rs.getDate("startDate"));
        		currentHead.setEndDate(rs.getDate("endDate"));
        		currentHead.setPackageDate(rs.getDate("packageDate"));
        		currentHead.setIssueDate(rs.getDate("issueDate"));
        		currentHead.setOutDate(rs.getDate("outDate"));
        		
    		}
    		//
    		IncomeBookInternalBodyBean body = new IncomeBookInternalBodyBean();
    		body.setPeriod(rs.getString("period"));
    		body.setAmount(rs.getBigDecimal("amount"));
    		body.setSubAmount(rs.getBigDecimal("subAmount"));
    		currentHead.getBodyList().add(body);
    	}
    }
    private void insertRows(){
    	int rowIndex = 0;
    	int from = (this.currentPage - 1) * this.perpage;
    	int to = this.currentPage * this.perpage;
    	for(int i = from; i < resultList.size() && i < to; i ++) {
    		IncomeBookInternalHeadBean result = resultList.get(i);
    		IRow row = tblMain.addRow(rowIndex++);
    		row.getCell("所属公司").setValue(result.getCompany());
    		row.getCell("业务合同号").setValue(result.getContractNumber());
    		row.getCell("版本号").setValue(result.getVersion());
    		row.getCell("承租人").setValue(result.getTenantName());
    		row.getCell("租赁类型").setValue(result.getRentType());
    		row.getCell("收入类型").setValue(result.getIncomeType());
    		row.getCell("部门").setValue(result.getDepartment());
    		row.getCell("分成比例").setValue(result.getRate());
    		row.getCell("行业一级分类").setValue(result.getLevel1());
    		row.getCell("行业二级分类").setValue(result.getLevel2());
    		row.getCell("行业三级分类").setValue(result.getLevel3());
    		row.getCell("起租日").setValue(result.getStartDate());
    		row.getCell("到期日").setValue(result.getEndDate());
    		row.getCell("封包日").setValue(result.getPackageDate());
    		row.getCell("发行日").setValue(result.getIssueDate());
    		row.getCell("出表日").setValue(result.getOutDate());
    		for(int k = 0; k < result.getBodyList().size(); k ++) {
    			IncomeBookInternalBodyBean body = result.getBodyList().get(k);
    			ICell cell = row.getCell(body.getPeriod());
    			if(cell != null) {
    				cell.setValue(body.getAmount().add(body.getSubAmount()));
    			}
    		}
    	}
    }
    private void verifyParam() throws Exception {
    	if(this.tenantContract.getText() != null
    			&& !"".equals(this.tenantContract.getText())) {
    		this.tenantContractStr = this.tenantContract.getText();
    	} else {
    		this.tenantContractStr = null;
    	}
    	
    	if(this.tenant.getValue()!= null 
    			&& this.tenant.getValue() instanceof CustomerInfo) {
    		this.customer = (CustomerInfo)this.tenant.getValue();
    	} else {
    		this.customer = null;
    	}
    	
    	if(this.tenantType.getValue() != null
    			&& this.tenantType.getValue() instanceof TenBizTypeInfo) {
    		this.tenantBizTypeInfo = (TenBizTypeInfo)this.tenantType.getValue();
    	} else {
    		this.tenantBizTypeInfo = null;
    	}

    	if(this.rentStart.getSqlDate() != null) {
    		this.rentStartDate = this.rentStart.getSqlDate();
    	} else {
    		this.rentStartDate = null;
    	}
    	if(this.rentEnd.getSqlDate() != null) {
    		this.rentEndDate = this.rentEnd.getSqlDate();
    	} else {
    		this.rentEndDate = null;
    	}
    	if(this.rentStart.getSqlDate() != null
    			&& this.rentEnd.getSqlDate() != null) {
    		if(DateUtil.diffDay(this.rentStart.getSqlDate(), this.rentEnd.getSqlDate()) < 0) {
    			MsgBox.showError("日期区间错误，请重新输入");
    			SysUtil.abort();
    		}
    	}
    	if("手续费收入".equals(this.income.getSelectedItem())  
    			||"咨询费收入".equals(this.income.getSelectedItem())
    			||"利息收入".equals(this.income.getSelectedItem())){
    		this.incomeTypes = (String) this.income.getSelectedItem();
    	} else {
    		this.incomeTypes = null;
    	}
    	if(this.department.getText()!= null&& !"".equals(this.department.getText())){
    		this.departments = this.department.getText();
    	} else {
    		this.departments = null;
    	}
    	
    }
    
    

    private void saveExcel(String filePath) throws Exception {
    	String dateTime = DateUtil.convert2String(new Date(), "yyyyMMddHms");
    	String fileName = filePath + File.separator + dateTime + "收入台账_";
		//
    	List<List<IncomeBookInternalHeadBean>> listList = ExcelXLSX.splistList(this.resultList, 1000);
    	for(int i = 0; i < listList.size(); i ++) {
    		List<IncomeBookInternalHeadBean> currentList = listList.get(i);
    		Workbook excel = ExcelXLSX.export2Excel(currentList, this.periodList, tableHeader);
    		ExcelXLSX.saveWorkBookTemp(excel, fileName + (i+1) + ".xlsx");
    	}
		//
		MsgBox.showInfo("导出完成");
    }
    
    @Override
    public void actionExportAll_actionPerformed(ActionEvent e) throws Exception {
    	if(this.resultList == null || this.resultList.size() == 0
    			|| this.periodList == null || this.periodList.size() == 0) {
    		MsgBox.showError("没有数据");
    		return;
    	}
    	
    	IUIWindow uiWindow = UIFactory.createUIFactory(
    			UIFactoryName.MODEL).create(
    					"com.kingdee.eas.custom.client.FilePathSelect",new HashMap());
    	FilePathSelect dialog = (FilePathSelect)uiWindow.getUIObject();
    	uiWindow.show();

    	final String filePath = (String) dialog.getPageData().get("filePath");
    	if (filePath == null || "".equals(filePath)) {
    		return;
    	}
    	
    	LongTimeDialog dialog2 = UITools.getDialog(this);
    	dialog2.setLongTimeTask(new ILongTimeTask() {
	    	public Object exec() throws Exception {
		    	Thread.sleep(500); 
		    	saveExcel(filePath);
		    	return null;
	    	}
    	    public void afterExec(Object result) throws Exception {
    	    }
	    });
	    dialog2.show();
    }
}