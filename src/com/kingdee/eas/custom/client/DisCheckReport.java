/**
 * output package name
 */
package com.kingdee.eas.custom.client;

import java.awt.event.*;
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
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.base.permission.client.longtime.ILongTimeTask;
import com.kingdee.eas.base.permission.client.longtime.LongTimeDialog;
import com.kingdee.eas.base.permission.client.util.UITools;
import com.kingdee.eas.custom.DateUtil;
import com.kingdee.eas.custom.basedata.BizTypeInfo;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.fm.common.FMIsqlFacadeFactory;
import com.kingdee.eas.framework.*;
import com.kingdee.eas.framework.report.util.KDTableUtil;
import com.kingdee.eas.framework.report.util.RptTableColumn;
import com.kingdee.eas.framework.report.util.RptTableHeader;
import com.kingdee.jdbc.rowset.IRowSet;

/**
 * output class name
 */
public class DisCheckReport extends AbstractDisCheckReport
{
    private static final Logger logger = CoreUIObject.getLogger(DisCheckReport.class);
    
    private RptTableHeader tableHeader = null;
    private String tenantContractStr = null;
    private BizTypeInfo bizTypeInfo = null;
    private Date rentStartDate = null;
    private Date rentEndDate = null;
    private int isRebatGreateZero = 0;
    private int isDiff = 0;
    private List<Map<String, Object>> resultList = null;
    
    /**
     * output class constructor
     */
    public DisCheckReport() throws Exception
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

    private RptTableHeader constructTableHeader() {
		List<Field> fields = new ArrayList<Field>();
		fields.add(new Field("公司编码", "公司编码", "公司编码"));
		fields.add(new Field("业务合同编号", "业务合同编号", "业务合同编号"));
		fields.add(new Field("承租人", "承租人", "承租人"));
		fields.add(new Field("业务类型", "业务类型", "业务类型"));
		fields.add(new Field("起租日", "起租日", "起租日"));
		fields.add(new Field("利息", "利息", "利息"));
		fields.add(new Field("咨询费", "咨询费", "咨询费"));
		fields.add(new Field("手续费", "手续费", "手续费"));
		fields.add(new Field("返利收入", "返利收入", "返利收入"));
		fields.add(new Field("税后利息", "税后利息", "税后利息"));
		fields.add(new Field("税后咨询费", "税后咨询费", "税后咨询费"));
		fields.add(new Field("税后手续费", "税后手续费", "税后手续费"));
		fields.add(new Field("税后返利收入", "税后返利收入", "税后返利收入"));
		fields.add(new Field("合同信息利息收入", "合同信息利息收入", "合同信息利息收入"));
		fields.add(new Field("合同信息咨询费收入", "合同信息咨询费收入", "合同信息咨询费收入"));
		fields.add(new Field("合同信息手续费收入", "合同信息手续费收入", "合同信息手续费收入"));
		fields.add(new Field("收入分布利息收入", "收入分布利息收入", "收入分布利息收入"));
		fields.add(new Field("收入分布咨询费收入", "收入分布咨询费收入", "收入分布咨询费收入"));
		fields.add(new Field("收入分布手续费收入", "收入分布手续费收入", "收入分布手续费收入"));
		fields.add(new Field("合同信息利息收入差异", "合同信息利息收入差异", "合同信息利息收入差异"));
		fields.add(new Field("合同信息咨询费收入差异", "合同信息咨询费收入差异", "合同信息咨询费收入差异"));
		fields.add(new Field("合同信息手续费收入差异", "合同信息手续费收入差异", "合同信息手续费收入差异"));
		fields.add(new Field("收入分布利息收入差异", "收入分布利息收入差异", "收入分布利息收入差异"));
		fields.add(new Field("收入分布咨询费收入差异", "收入分布咨询费收入差异", "收入分布咨询费收入差异"));
		fields.add(new Field("收入分布手续费收入差异", "收入分布手续费收入差异", "收入分布手续费收入差异"));
		fields.add(new Field("是否差异", "是否差异", "是否差异"));

		RptTableHeader header = new RptTableHeader();
		RptTableColumn col = null;
		String labels[][] = new String[1][fields.size()];
		for (int i = 0; i < fields.size(); i++) {
			Field fld = fields.get(i);
			col = new RptTableColumn(fld.getName());
			col.setWidth(150);
			if (!"业务合同编号".equals(fld.getName())
					&& !"承租人".equals(fld.getName())
					&& !"业务类型".equals(fld.getName())
					&& !"起租日".equals(fld.getName())) {
				// 数量右对齐
				col.setAligment(2);
				col.setFormatPattern("##,##0.00");
			} 
			header.addColumn(col);
			labels[0][i] = fld.getGroup();
//			labels[1][i] = fld.getLabel();
		}
		header.setLabels(labels, true);
		return header;
	}

    @Override
    public void onLoad() throws Exception {
    	super.onLoad();
    	this.btnSearch.setEnabled(true);
    	
    	tblMain.checkParsed();
		tblMain.removeColumns();
		tableHeader = constructTableHeader();
		KDTableUtil.setHeader(tableHeader, tblMain);

		tblMain.checkParsed();
		tblMain.getSelectManager().setSelectMode(10);
		tblMain.setEditable(false);
		
		this.rentStart.setValue(null);
		this.rentEnd.setValue(null);
		
		EntityViewInfo view = new EntityViewInfo();
        FilterInfo filterInfo = new FilterInfo(); 
        filterInfo.getFilterItems().add(new FilterItemInfo("name", "经营性租赁", CompareType.NOTEQUALS));
        view.setFilter(filterInfo);
        this.bizType.setEntityViewInfo(view);
    }
    
    @Override
    public void actionSearch_actionPerformed(ActionEvent e) throws Exception {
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
    	sql.append(" select * from CV_A_DISCHECK where 1=1 ");
    	if(this.tenantContractStr != null) {
    		sql.append(" and  业务合同编号  like '%" + this.tenantContractStr + "%' ");
    	}
    	if(this.rentStartDate != null) {
    		String start = DateUtil.convert2String(this.rentStartDate, "yyyy-MM-dd") + " 00:00:00";
    		sql.append(" and  起租日   >= N'" + start + "' ");
    	}
    	if(this.rentEndDate != null) {
    		String end = DateUtil.convert2String(this.rentEndDate, "yyyy-MM-dd") + " 23:59:59";
    		sql.append(" and  起租日   <= N'" + end + "' ");
    	}
    	if(this.bizTypeInfo != null) {
    		sql.append(" and  业务类型   = '" + this.bizTypeInfo.getName() + "' ");
    	}
    	if(this.isRebatGreateZero == 1) {
    		sql.append(" and  返利收入  > 0 ");
    	} else if (this.isRebatGreateZero == 2) {
    		sql.append(" and  返利收入  = 0 ");
    	}
    	if(this.isDiff == 1) {
    		sql.append(" and  是否差异  = '是' ");
    	} else if (this.isDiff == 2) {
    		sql.append(" and  是否差异  = '否' ");
    	}
    	IRowSet rs = FMIsqlFacadeFactory.getRemoteInstance().executeQuery(sql.toString(), new Object[]{});
    	while (rs.next()) {
    		Map<String, Object> map = new HashMap<String, Object>();
			map.put("公司编码", rs.getString("公司编码"));
    		map.put("业务合同编号", rs.getString("业务合同编号"));
    		map.put("承租人", rs.getString("承租人"));
    		map.put("业务类型", rs.getString("业务类型"));
    		map.put("起租日", rs.getDate("起租日"));
    		map.put("利息", rs.getBigDecimal("利息"));
    		map.put("咨询费", rs.getBigDecimal("咨询费"));
    		map.put("手续费", rs.getBigDecimal("手续费"));
    		map.put("返利收入", rs.getBigDecimal("返利收入"));
    		map.put("税后利息", rs.getBigDecimal("税后利息"));
    		map.put("税后咨询费", rs.getBigDecimal("税后咨询费"));
    		map.put("税后手续费", rs.getBigDecimal("税后手续费"));
    		map.put("税后返利收入", rs.getBigDecimal("税后返利收入"));
    		map.put("合同信息利息收入", rs.getBigDecimal("合同信息利息收入"));
    		map.put("合同信息咨询费收入", rs.getBigDecimal("合同信息咨询费收入"));
    		map.put("合同信息手续费收入", rs.getBigDecimal("合同信息手续费收入"));
    		map.put("收入分布利息收入", rs.getBigDecimal("收入分布利息收入"));
    		map.put("收入分布咨询费收入", rs.getBigDecimal("收入分布咨询费收入"));
    		map.put("收入分布手续费收入", rs.getBigDecimal("收入分布手续费收入"));
    		map.put("合同信息利息收入差异", rs.getBigDecimal("合同信息利息收入差异"));
    		map.put("合同信息咨询费收入差异", rs.getBigDecimal("合同信息咨询费收入差异"));
    		map.put("合同信息手续费收入差异", rs.getBigDecimal("合同信息手续费收入差异"));
    		map.put("收入分布利息收入差异", rs.getBigDecimal("收入分布利息收入差异"));
    		map.put("收入分布咨询费收入差异", rs.getBigDecimal("收入分布咨询费收入差异"));
    		map.put("收入分布手续费收入差异", rs.getBigDecimal("收入分布手续费收入差异"));
    		map.put("是否差异", rs.getString("是否差异"));
    		this.resultList.add(map);
    	}
    }
    
    private void insertRows() throws Exception {
    	int rowIndex = 0;
    	for(int i = 0; i < resultList.size(); i ++) {
    		Map<String, Object> result = resultList.get(i);
    		IRow row = tblMain.addRow(rowIndex++);
			row.getCell("公司编码").setValue(result.get("公司编码"));
    		row.getCell("业务合同编号").setValue(result.get("业务合同编号"));
    		row.getCell("承租人").setValue(result.get("承租人"));
    		row.getCell("业务类型").setValue(result.get("业务类型"));
    		row.getCell("起租日").setValue(result.get("起租日"));
    		row.getCell("利息").setValue(result.get("利息"));
    		row.getCell("咨询费").setValue(result.get("咨询费"));
    		row.getCell("手续费").setValue(result.get("手续费"));
    		row.getCell("返利收入").setValue(result.get("返利收入"));
    		row.getCell("税后利息").setValue(result.get("税后利息"));
    		row.getCell("税后咨询费").setValue(result.get("税后咨询费"));
    		row.getCell("税后手续费").setValue(result.get("税后手续费"));
    		row.getCell("税后返利收入").setValue(result.get("税后返利收入"));
    		row.getCell("合同信息利息收入").setValue(result.get("合同信息利息收入"));
    		row.getCell("合同信息咨询费收入").setValue(result.get("合同信息咨询费收入"));
    		row.getCell("合同信息手续费收入").setValue(result.get("合同信息手续费收入"));
    		row.getCell("收入分布利息收入").setValue(result.get("收入分布利息收入"));
    		row.getCell("收入分布咨询费收入").setValue(result.get("收入分布咨询费收入"));
    		row.getCell("收入分布手续费收入").setValue(result.get("收入分布手续费收入"));
    		row.getCell("合同信息利息收入差异").setValue(result.get("合同信息利息收入差异"));
    		row.getCell("合同信息咨询费收入差异").setValue(result.get("合同信息咨询费收入差异"));
    		row.getCell("合同信息手续费收入差异").setValue(result.get("合同信息手续费收入差异"));
    		row.getCell("收入分布利息收入差异").setValue(result.get("收入分布利息收入差异"));
    		row.getCell("收入分布咨询费收入差异").setValue(result.get("收入分布咨询费收入差异"));
    		row.getCell("收入分布手续费收入差异").setValue(result.get("收入分布手续费收入差异"));
    		row.getCell("是否差异").setValue(result.get("是否差异"));
    	}
    }
    
    private void verifyParam() throws Exception {
    	if(this.tenantContract.getText() != null
    			&& !"".equals(this.tenantContract.getText())) {
    		this.tenantContractStr = this.tenantContract.getText();
    	} else {
    		this.tenantContractStr = null;
    	}
    	if(this.bizType.getValue() != null
    			&& this.bizType.getValue() instanceof BizTypeInfo) {
    		this.bizTypeInfo = (BizTypeInfo)this.bizType.getValue();
    	} else {
    		this.bizTypeInfo = null;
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
    	if(this.hasRebate.getSelectedIndex() == 1 || this.hasRebate.getSelectedIndex() == 2) {
    		this.isRebatGreateZero = this.hasRebate.getSelectedIndex();
    	} else {
    		this.isRebatGreateZero = 0;
    	}
    	if(this.hasDiff.getSelectedIndex() == 1 || this.hasDiff.getSelectedIndex() == 2) {
    		this.isDiff = this.hasDiff.getSelectedIndex();
    	} else {
    		this.isDiff = 0;
    	}
    }
}