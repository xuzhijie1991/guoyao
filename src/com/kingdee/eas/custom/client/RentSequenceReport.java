/**
 * output package name
 */
package com.kingdee.eas.custom.client;

import java.awt.event.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ctrl.kdf.table.IRow;
import com.kingdee.bos.dao.IObjectCollection;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.base.permission.client.longtime.ILongTimeTask;
import com.kingdee.eas.base.permission.client.longtime.LongTimeDialog;
import com.kingdee.eas.base.permission.client.util.UITools;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.master.cssp.CustomerCompanyInfo;
import com.kingdee.eas.basedata.master.cssp.CustomerInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnit;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.custom.DateUtil;
import com.kingdee.eas.custom.basedata.BizTypeInfo;
import com.kingdee.eas.custom.basedata.TenBizTypeInfo;
import com.kingdee.eas.custom.client.DisCheckReport.Field;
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
public class RentSequenceReport extends AbstractRentSequenceReport
{
    public RentSequenceReport() throws Exception {
		super();
	}

	private static final Logger logger = CoreUIObject.getLogger(RentSequenceReport.class);
    
    private RptTableHeader tableHeader = null;
    //公司
    private CompanyOrgUnitInfo companys = null;
    //业务合同号
    private String tenantContractStr = null;
    //业务类型
    private TenBizTypeInfo bizTypeInfo = null;
    //承租人
    private CustomerInfo customer = null;
    //应收租金
    private BigDecimal rent = null;
    //实收租金
    private BigDecimal realRent =  null;
    //罚息大于
    private BigDecimal punishs = null;
    //起租日期开始
    private Date rentStartDate = null;
    //起租日期截止
    private Date rentEndDate = null;
    //应收日期开始
    private Date receStartDate = null;
    //应收日期截止
    private Date receEndDate = null;
    //实收日期开始
    private Date realReceStartDate = null;
    //实收日期截止
    private Date realReceEndDate = null;
    //会计期间
    private PeriodInfo periodInfo = null;
    //查询起租项目
    private boolean leasesBoolean;
    //查询封包项目
    private boolean packertBoolean;
    //查询出表项目
    private boolean outTableBoolean;
    //查询未出表项目     
    private boolean noOutTableBoolean;
    //未收租金
    private boolean noRentAmtBoolean;
    //抵扣后未收
    private boolean noDKAmtBoolean;
    //不含撤销合同
    private boolean noCancelContBoolean;
    
    private List<Map<String, Object>> resultList = null;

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

    private RptTableHeader constructTableHeader() {
		List<Field> fields = new ArrayList<Field>();
		fields.add(new Field("公司", "公司", "公司"));
		fields.add(new Field("合同号", "合同号", "合同号"));
		fields.add(new Field("承租人", "承租人", "承租人"));
		fields.add(new Field("业务类型", "业务类型", "业务类型"));
		fields.add(new Field("起租日", "起租日", "起租日"));
		fields.add(new Field("资产包", "资产包", "资产包"));
		fields.add(new Field("出表资产", "出表资产", "出表资产"));		
		fields.add(new Field("期次", "期次", "期次"));
		fields.add(new Field("税率", "税率", "税率"));
		fields.add(new Field("应收日期", "应收日期", "应收日期"));
		fields.add(new Field("应收租金", "应收租金", "应收租金"));
		fields.add(new Field("应收本金", "应收本金", "应收本金"));
		fields.add(new Field("应收利息", "应收利息", "应收利息"));
		fields.add(new Field("税后利息", "税后利息", "税后利息"));
		fields.add(new Field("实收日期", "实收日期", "实收日期"));
		fields.add(new Field("实收租金", "实收租金", "实收租金"));
		fields.add(new Field("实收罚息", "实收罚息", "实收罚息"));
		fields.add(new Field("未收租金", "未收租金", "未收租金"));
		fields.add(new Field("保证金抵扣", "保证金抵扣", "保证金抵扣"));
		fields.add(new Field("实际抵扣金额", "实际抵扣金额", "实际抵扣金额"));
		fields.add(new Field("抵扣后未收租金", "抵扣后未收租金", "抵扣后未收租金"));
	
		RptTableHeader header = new RptTableHeader();
		RptTableColumn col = null;
		String labels[][] = new String[1][fields.size()];
		for (int i = 0; i < fields.size(); i++) {
			Field fld = fields.get(i);
			col = new RptTableColumn(fld.getName());
			if("公司".equals(fld.getName())) {
				col.setWidth(45);
			} else if("合同号".equals(fld.getName())) {
				col.setWidth(90);
			} else if("承租人".equals(fld.getName())) {
				col.setWidth(150);
			} else if("业务类型".equals(fld.getName())) {
				col.setWidth(45);
			} else if("起租日".equals(fld.getName())) {
				col.setWidth(80);
			} else if("资产包".equals(fld.getName())) {
				col.setWidth(100);
			} else if("出表资产".equals(fld.getName())) {
				col.setWidth(80);
			} else if("期次".equals(fld.getName())) {
				col.setWidth(40);
			} else if("税率".equals(fld.getName())) {
				col.setWidth(40);
			} else if("应收日期".equals(fld.getName())) {
				col.setWidth(80);
			} else if("应收租金".equals(fld.getName())) {
				col.setWidth(100);
			} else if("应收本金".equals(fld.getName())) {
				col.setWidth(100);
			} else if("应收利息".equals(fld.getName())) {
				col.setWidth(100);
			} else if("税后利息".equals(fld.getName())) {
				col.setWidth(100);
			} else if("实收日期".equals(fld.getName())) {
				col.setWidth(80);
			} else if("实收租金".equals(fld.getName())) {
				col.setWidth(100);
			} else if("实收罚息".equals(fld.getName())) {
				col.setWidth(100);
			} else if("未收租金".equals(fld.getName())) {
				col.setWidth(100);
			} else if("保证金抵扣".equals(fld.getName())) {
				col.setWidth(100);
			} else if("实际抵扣金额".equals(fld.getName())) {
				col.setWidth(100);
			} else if("抵扣后未收租金".equals(fld.getName())) {
				col.setWidth(100);
			} 
			
			if("税率".equals(fld.getName())) {
				col.setAligment(2);
				col.setFormatPattern("##,##0");
			} else if (!"公司".equals(fld.getName())
					&& !"合同号".equals(fld.getName())
					&& !"承租人".equals(fld.getName())
					&& !"业务类型".equals(fld.getName())
					&& !"起租日".equals(fld.getName())
					&& !"资产包".equals(fld.getName())
					&& !"出表资产".equals(fld.getName())
					&& !"期次".equals(fld.getName())
					&& !"应收日期".equals(fld.getName())
					&& !"实收日期".equals(fld.getName())) {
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
    public void onLoad() throws Exception {
    	super.onLoad();
    	this.btuSearch.setEnabled(true);
    	this.btnAddLine.setVisible(false);
    	this.btnCloud.setVisible(false);
    	this.btnInsertLine.setVisible(false);
    	this.btnPageSetup.setVisible(false);
    	this.btnRemoveLine.setVisible(false);
    	this.btnSave.setVisible(false);
    	this.btnSubmit.setVisible(false);
    	this.btnXunTong.setVisible(false);
    	
    	tblMain.checkParsed();
		tblMain.removeColumns();
		tableHeader = constructTableHeader();
		KDTableUtil.setHeader(tableHeader, tblMain);

		tblMain.checkParsed();
		tblMain.getSelectManager().setSelectMode(10);
		tblMain.setEditable(false);
		
		this.rentStart.setValue(null);
		this.rentEnd.setValue(null);
		this.realDataStart.setValue(null);
		this.realDataEnd.setValue(null);
		this.dueDataStast.setValue(null);
		this.dueDataEnd.setValue(null);
		this.noCancelCont.setSelected(true);
		
		EntityViewInfo view = new EntityViewInfo();
        FilterInfo filterInfo = new FilterInfo(); 
        filterInfo.getFilterItems().add(new FilterItemInfo("name", "经营性租赁", CompareType.NOTEQUALS));
        view.setFilter(filterInfo);
        this.bizType.setEntityViewInfo(view);
	
        this.setUITitle("租金序列报表（新）");
    }
    
    @Override
	public void actionBtn_actionPerformed(ActionEvent e) throws Exception {
    	this.verifyParam();
    	tblMain.removeRows();
    	
    	LongTimeDialog dialog = UITools.getDialog(this);
    	dialog.setLongTimeTask(new ILongTimeTask() {
	    	public Object exec() throws Exception {
		    	Thread.sleep(500); 
		    	queryData();
		    	return null;
	    	}
    	    public void afterExec(Object result) throws Exception {}
	    });
	    dialog.show();
    	
    	this.insertRows();
		this.endDataFill();
	}

    
    private void endDataFill() {
		tblMain.setRefresh(true);
		tblMain.revalidate();
		tblMain.getGroupManager().setTotalize(false);
		tblMain.getGroupManager().group();
	}
    
    private void queryData() throws Exception {
    	this.resultList = new ArrayList<Map<String, Object>>();
    	//
    	StringBuilder sql = new StringBuilder();
    	sql.append(" /*dialect*/ ");
    	sql.append(" select * from CV_A_RentSequence where 1=1 ");
    	if(this.companys!=null){
//    		sql.append(" and 公司='"+this.companys.getNumber()+"'");
    		sql.append(" and cfcompanyid='"+this.companys.getId().toString()+"'");
    	}
    	if(this.tenantContractStr != null) {
    		sql.append(" and  合同号  like '%" + this.tenantContractStr + "%' ");
    	}
     	if(this.customer != null){
//    		sql.append(" and 承租人='"+this.customer.getName()+"'");
     		sql.append(" and cftenantid='"+this.customer.getId().toString()+"'");
    	}
     	if(this.bizTypeInfo != null) {
//    		sql.append(" and  业务类型   = '" + this.bizTypeInfo.getName() + "' ");
    		sql.append(" and  CFtenbiztypeid   = '" + this.bizTypeInfo.getId().toString() + "' ");
    	}
     	Date rentStartDateSql = null; 
    	if(this.rentStartDate != null) {
    		String start = DateUtil.convert2String(this.rentStartDate, "yyyy-MM-dd") + " 00:00:00";
    		rentStartDateSql = DateUtil.convert2Date(start, "yyyy-MM-dd HH:mm:ss");
//    		sql.append(" and  起租日   >= N'" + start + "' ");
    	}
    	Date rentEndDateSql = null;
    	if(this.rentEndDate != null) {
    		String end = DateUtil.convert2String(this.rentEndDate, "yyyy-MM-dd") + " 23:59:59";
    		rentEndDateSql = DateUtil.convert2Date(end, "yyyy-MM-dd HH:mm:ss");
//    		sql.append(" and  起租日   <= N'" + end + "' ");
    	}
    	if(this.punishs != null && this.punishs.compareTo(BigDecimal.ZERO) > 0) {
    		sql.append(" and 实收罚息 > '"+this.punishs.doubleValue()+"'");
    	}
    	if(this.rent != null && this.rent.compareTo(BigDecimal.ZERO) > 0) {
    		sql.append(" and 应收租金 = '"+this.rent.doubleValue()+"'");
    	}
    	if(this.realRent != null && this.realRent.compareTo(BigDecimal.ZERO) > 0) {
    		sql.append(" and 实收租金 = '"+this.realRent.doubleValue()+"'");
    	}
    	Date receStartDateSql = null; 
    	if(this.receStartDate != null) {
//    		String start = DateUtil.convert2String(this.receStartDate, "yyyy-MM-dd");
    		receStartDateSql = DateUtil.convert2Date(DateUtil.convert2String(this.receStartDate, "yyyy-MM-dd") + " 00:00:00", "yyyy-MM-dd HH:mm:ss");
//    		sql.append(" and  应收日期   >= N'" + start + "' ");
    	}
    	Date receEndDateSql = null; 
    	if(this.receEndDate != null) {
//    		String end = DateUtil.convert2String(this.receEndDate, "yyyy-MM-dd");
//    		sql.append(" and  应收日期   <= N'" + end + "' ");
    		receEndDateSql = DateUtil.convert2Date(DateUtil.convert2String(this.receEndDate, "yyyy-MM-dd") + " 23:59:59", "yyyy-MM-dd HH:mm:ss");
    	}
    	Date realReceStartDateSql = null;
    	if(this.realReceStartDate != null) {
//    		String start = DateUtil.convert2String(this.realReceStartDate, "yyyy-MM-dd");
//    		sql.append(" and  实收日期   >= N'" + start + "' ");
    		realReceStartDateSql = DateUtil.convert2Date(DateUtil.convert2String(this.realReceStartDate, "yyyy-MM-dd") + " 00:00:00", "yyyy-MM-dd HH:mm:ss");
    	}
    	Date realReceEndDateSql = null;
    	if(this.realReceEndDate != null) {
//    		String end = DateUtil.convert2String(this.realReceEndDate, "yyyy-MM-dd");
//    		sql.append(" and  实收日期   <= N'" + end + "' ");
    		realReceEndDateSql = DateUtil.convert2Date(DateUtil.convert2String(this.realReceEndDate, "yyyy-MM-dd") + " 23:59:59", "yyyy-MM-dd HH:mm:ss");
    	}
    	Date periodEndDate = null;
    	if(this.periodInfo != null){
    		periodEndDate = this.periodInfo.getEndDate();
//    		Date end = this.periodInfo.getEndDate();
//    		sql.append(" and 实收日期  <= '"+end+"' ");		
    	}
    	if(this.leasesBoolean){	
    		sql.append(" and cfstatus = '2' ");
    	}
    	if(this.packertBoolean){
    		sql.append(" and 出表资产  is not null ");
    	}
    	if(this.outTableBoolean){
    		sql.append(" and cfexportDate is not null ");
    	}
        if(this.noOutTableBoolean){
        	sql.append(" and cfexportDate is null ");
        }
        if(this.noRentAmtBoolean) {
        	sql.append(" and (未收租金 is not null and 未收租金 <> 0)");
        }
        if(this.noDKAmtBoolean) {
        	sql.append(" and (抵扣后未收租金 is null or 抵扣后未收租金 = 0)");
        }
        if(this.noCancelContBoolean) {
        	sql.append(" and cfstatus <> '3' ");
        }
        // 排序
        sql.append(" order by 公司,合同号,cast(期次  as int)");
        //
    	IRowSet rs = FMIsqlFacadeFactory.getRemoteInstance().executeQuery(sql.toString(), new Object[]{});
    	while (rs.next()) {
    		Date rentDate = rs.getDate("起租日");
    		Date receDate = rs.getDate("应收日期");
    		Date realDate = rs.getDate("实收日期");
    		if(rentStartDateSql != null) {
    			if(rentDate == null) continue;
    			if(DateUtil.diffSecond(rentStartDateSql, rentDate) < 0) continue;
    		}
    		if(rentEndDateSql != null) {
    			if(rentDate == null) continue;
    			if(DateUtil.diffSecond(rentDate, rentEndDateSql) < 0) continue;
    		}
    		if(receStartDateSql != null) {
    			if(receDate == null) continue;
    			if(DateUtil.diffSecond(receStartDateSql, receDate) < 0) continue;
    		}
    		if(receEndDateSql != null) {
    			if(receDate == null) continue;
    			if(DateUtil.diffSecond(receDate, receEndDateSql) < 0) continue;
    		}
    		if(realReceStartDateSql != null) {
    			if(realDate == null) continue;
    			if(DateUtil.diffSecond(realReceStartDateSql, realDate) < 0) continue;
    		}
    		if(realReceEndDateSql != null) {
    			if(realDate == null) continue;
    			if(DateUtil.diffSecond(realDate, realReceEndDateSql) < 0) continue;
    		}
    		if(periodEndDate != null) {
    			if(realDate == null) continue;
    			if(DateUtil.diffSecond(realDate, periodEndDate) < 0) continue;
    		}
    		Map<String, Object> map = new HashMap<String, Object>();
			map.put("公司", rs.getString("公司"));
    		map.put("合同号", rs.getString("合同号"));
    		map.put("承租人", rs.getString("承租人"));
    		map.put("业务类型", rs.getString("业务类型"));
    		map.put("起租日", rs.getDate("起租日"));
    		map.put("资产包", rs.getString("资产包"));
    		map.put("出表资产", rs.getDate("出表资产"));
    		map.put("期次", rs.getString("期次"));
    		map.put("税率", rs.getBigDecimal("税率"));
    		map.put("应收日期", rs.getDate("应收日期"));
    		map.put("应收租金", rs.getBigDecimal("应收租金"));
    		map.put("应收本金", rs.getBigDecimal("应收本金"));
    		map.put("应收利息", rs.getBigDecimal("应收利息"));
    		map.put("税后利息", rs.getBigDecimal("税后利息"));
    		map.put("实收日期", rs.getDate("实收日期"));
    		map.put("实收租金", rs.getBigDecimal("实收租金"));
    		map.put("实收罚息", rs.getBigDecimal("实收罚息"));
    		map.put("未收租金", rs.getBigDecimal("未收租金"));
    		map.put("保证金抵扣", rs.getBigDecimal("保证金抵扣"));
    		map.put("实际抵扣金额", rs.getBigDecimal("实际抵扣金额"));
    		map.put("抵扣后未收租金", rs.getBigDecimal("抵扣后未收租金"));
  
    		this.resultList.add(map);
    	}
    }
    
    private void insertRows() throws Exception {
    	int rowIndex = 0;
    	for(int i = 0; i < resultList.size(); i ++) {
    		Map<String, Object> result = resultList.get(i);
    		IRow row = tblMain.addRow(rowIndex++);
			row.getCell("公司").setValue(result.get("公司"));
    		row.getCell("合同号").setValue(result.get("合同号"));
    		row.getCell("承租人").setValue(result.get("承租人"));
    		row.getCell("业务类型").setValue(result.get("业务类型"));
    		row.getCell("起租日").setValue(result.get("起租日"));
    		row.getCell("资产包").setValue(result.get("资产包"));
    		row.getCell("出表资产").setValue(result.get("出表资产"));
    		row.getCell("期次").setValue(result.get("期次"));
    		row.getCell("税率").setValue(result.get("税率"));
    		row.getCell("应收日期").setValue(result.get("应收日期"));
    		row.getCell("应收租金").setValue(result.get("应收租金"));
    		row.getCell("应收本金").setValue(result.get("应收本金"));
    		row.getCell("应收利息").setValue(result.get("应收利息"));
    		row.getCell("税后利息").setValue(result.get("税后利息"));
    		row.getCell("实收日期").setValue(result.get("实收日期"));
    		row.getCell("实收租金").setValue(result.get("实收租金"));
    		row.getCell("实收罚息").setValue(result.get("实收罚息"));
    		row.getCell("未收租金").setValue(result.get("未收租金"));
    		row.getCell("保证金抵扣").setValue(result.get("保证金抵扣"));
    		row.getCell("实际抵扣金额").setValue(result.get("实际抵扣金额"));
    		row.getCell("抵扣后未收租金").setValue(result.get("抵扣后未收租金"));
    
    	}
    }
    
    private void verifyParam() throws Exception {
    	//公司
    	if(this.company.getValue()!= null 
    			&& this.company.getValue() instanceof CompanyOrgUnitInfo) {
    		this.companys = (CompanyOrgUnitInfo)this.company.getValue();
    	} else {
    		this.companys = null;
    	}
    	if(this.companys == null) {
    		MsgBox.showError("必须选择公司");
    		SysUtil.abort();
    	}
    	//业务合同号
    	if(this.tenantContract.getText() != null
    			&& !"".equals(this.tenantContract.getText())) {
    		this.tenantContractStr = this.tenantContract.getText();
    	} else {
    		this.tenantContractStr = null;
    	}
    	//承租人
    	if(this.tenant.getValue()!= null 
    			&& this.tenant.getValue() instanceof CustomerInfo) {
    		this.customer = (CustomerInfo)this.tenant.getValue();
    	} else {
    		this.customer = null;
    	}
    	//业务类型
    	if(this.bizType.getValue() != null
    			&& this.bizType.getValue() instanceof TenBizTypeInfo) {
    		this.bizTypeInfo = (TenBizTypeInfo)this.bizType.getValue();
    	} else {
    		this.bizTypeInfo = null;
    	}
    	//应收租金
    	if(this.rentReceivable.getBigDecimalValue()!=null) {
    		this.rent = this.rentReceivable.getBigDecimalValue();
    	} else {
    		this.rent = null;
    	}
    	//实收租金
    	if(this.realRentReceivable.getBigDecimalValue()!=null) {
    		this.realRent = this.realRentReceivable.getBigDecimalValue();
    	} else {
    		this.realRent = null;
    	}
     	//罚息
    	if(this.punish.getBigDecimalValue()!=null) {
    		this.punishs = this.punish.getBigDecimalValue();
    	} else {
    		this.punishs = null;
    	}
    	//起租日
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
       	//应收日期
    	if(this.dueDataStast.getSqlDate() != null) {
    		this.receStartDate = this.dueDataStast.getSqlDate();
    	} else {
    		this.receStartDate = null;
    	}
    	if(this.dueDataEnd.getSqlDate() != null) {
    		this.receEndDate = this.dueDataEnd.getSqlDate();
    	} else {
    		this.receEndDate = null;
    	}
      	//实收日期
    	if(this.realDataStart.getSqlDate() != null) {
    		this.realReceStartDate = this.realDataStart.getSqlDate();
    	} else {
    		this.realReceStartDate = null;
    	}
    	if(this.realDataEnd.getSqlDate() != null) {
    		this.realReceEndDate = this.realDataEnd.getSqlDate();
    	} else {
    		this.realReceEndDate = null;
    	}
    	if(this.period.getValue() != null
    			&& this.period.getValue() instanceof PeriodInfo) {
    		this.periodInfo = (PeriodInfo)this.period.getValue();
    	} else {
    		this.periodInfo = null;
    	}
    	this.leasesBoolean = this.lease.isSelected();
    	this.packertBoolean = this.packet.isSelected();
    	this.outTableBoolean = this.onTable.isSelected();
    	this.noOutTableBoolean = this.noOnTable.isSelected();
    	this.noRentAmtBoolean = this.noRentAmt.isSelected();
    	this.noDKAmtBoolean = this.noDKAmt.isSelected();
    	this.noCancelContBoolean = this.noCancelCont.isSelected();
    }

	@Override
	protected IObjectCollection createNewCollection() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected IObjectValue createNewData() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected ICoreBase getBizInterface() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

}