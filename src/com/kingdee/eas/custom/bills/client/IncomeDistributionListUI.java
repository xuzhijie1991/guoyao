/**
 * output package name
 */
package com.kingdee.eas.custom.bills.client;

import java.awt.event.ActionEvent;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import javax.swing.JFileChooser;

import org.apache.log4j.Logger;
import org.apache.poi4cp.hssf.usermodel.HSSFCellStyle;
import org.apache.poi4cp.hssf.usermodel.HSSFFont;
import org.apache.poi4cp.hssf.usermodel.HSSFRow;
import org.apache.poi4cp.hssf.usermodel.HSSFSheet;
import org.apache.poi4cp.hssf.usermodel.HSSFWorkbook;
import org.apache.poi4cp.hssf.util.CellRangeAddress;
import org.apache.poi4cp.hssf.util.HSSFColor;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.ctrl.kdf.table.KDTable;
import com.kingdee.bos.ctrl.kdf.table.util.KDTableUtil;
import com.kingdee.bos.ctrl.kdf.util.style.Styles;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.dao.query.IQueryExecutor;
import com.kingdee.bos.metadata.IMetaDataPK;
import com.kingdee.bos.metadata.data.SortType;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SorterItemCollection;
import com.kingdee.bos.metadata.entity.SorterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ui.face.IUIWindow;
import com.kingdee.bos.ui.face.UIFactory;
import com.kingdee.eas.base.commonquery.client.CommonQueryDialog;
import com.kingdee.eas.base.commonquery.client.CustomerQueryPanel;
import com.kingdee.eas.basedata.assistant.ISystemStatusCtrol;
import com.kingdee.eas.basedata.assistant.PeriodFactory;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolFactory;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolInfo;
import com.kingdee.eas.basedata.master.cssp.CustomerCollection;
import com.kingdee.eas.basedata.master.cssp.CustomerFactory;
import com.kingdee.eas.basedata.org.CompanyOrgUnitCollection;
import com.kingdee.eas.basedata.org.CompanyOrgUnitFactory;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.OprtState;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.common.client.UIContext;
import com.kingdee.eas.common.client.UIFactoryName;
import com.kingdee.eas.custom.basedata.TenBizTypeCollection;
import com.kingdee.eas.custom.basedata.TenBizTypeFactory;
import com.kingdee.eas.custom.bills.IncomeDistributionCollection;
import com.kingdee.eas.custom.bills.IncomeDistributionEntryCollection;
import com.kingdee.eas.custom.bills.IncomeDistributionEntryFactory;
import com.kingdee.eas.custom.bills.IncomeDistributionFactory;
import com.kingdee.eas.custom.bills.IncomeDistributionInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.framework.SystemEnum;
import com.kingdee.eas.scm.common.client.SCMPromptBoxFactory;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.util.NumericExceptionSubItem;

/**
 * output class name
 */
public class IncomeDistributionListUI extends AbstractIncomeDistributionListUI
{
	private static final Logger logger = CoreUIObject.getLogger(IncomeDistributionListUI.class);

	CustomerQueryPanel filterUI;
	/**
	 * output class constructor
	 */
	public IncomeDistributionListUI() throws Exception
	{
		super();
		tblMain.getColumn("tenant.name").setWidth(240);
		tblMain.getColumn("company.number").setWidth(40);
        tblMain.getColumn("tenant.name").setWidth(220);
        tblMain.getColumn("entrys.bizType.name").setWidth(40);
        tblMain.getColumn("entrys.incomeType").setWidth(70);
        tblMain.getColumn("bizNumber.number").setWidth(140);
        tblMain.getColumn("entrys.incomeType").getStyleAttributes().setLocked(true);
        tblMain.getColumn("entrys.startDate").getStyleAttributes().setHorizontalAlign(Styles.HorizontalAlignment.CENTER);
        tblMain.getColumn("entrys.bizType.name").getStyleAttributes().setHorizontalAlign(Styles.HorizontalAlignment.CENTER);
        tblMain.getColumn("entrys.incomeType").getStyleAttributes().setHorizontalAlign(Styles.HorizontalAlignment.CENTER);
        tblMain.getColumn("entrys.departureDate").getStyleAttributes().setHorizontalAlign(Styles.HorizontalAlignment.CENTER);
        tblMain.getColumn("entrys.endMonth").getStyleAttributes().setHorizontalAlign(Styles.HorizontalAlignment.CENTER);
        tblMain.getColumn("entrys.startMonth").getStyleAttributes().setHorizontalAlign(Styles.HorizontalAlignment.CENTER);
        tblMain.getColumn("entrys.endMonth").setWidth(80);
        tblMain.getColumn("entrys.startMonth").setWidth(80);
		this.kDEditBiz.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
		this.exportExcel.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
	}
	
    /**
     * 根据合同编号、收入类型和期间排序
     */
    @Override
    protected void beforeExcutQuery(EntityViewInfo ev) {
    	SorterItemCollection sortCol = new SorterItemCollection();
    	SorterItemInfo sort1 = new SorterItemInfo("bizNumber.number");		
    	sort1.setSortType(SortType.DESCEND);	
    	SorterItemInfo sort2 = new SorterItemInfo("entrys.incomeType");		
    	sort2.setSortType(SortType.DESCEND);	
    	SorterItemInfo sort3 = new SorterItemInfo("entrys.period");		
    	sort3.setSortType(SortType.ASCEND);
    	sortCol.add(sort1);
    	sortCol.add(sort2);
    	sortCol.add(sort3);
    	ev.setSorter(sortCol);
    	super.beforeExcutQuery(ev);
    }
    
    @Override
    protected FilterInfo getDefaultFilterForQuery() {
    	FilterInfo filter = new FilterInfo();
    	CompanyOrgUnitInfo companyFI = SysContext.getSysContext().getCurrentFIUnit();
    	String id=companyFI.getId().toString();
    	String longName = companyFI.getLongNumber().toString()+"%";
    	//是否是虚体 
    	//是：true 否：false 
    	if(!companyFI.isIsBizUnit()){
    		filter.getFilterItems().add(new FilterItemInfo("CU.longNumber" ,longName , CompareType.LIKE));
    	}else{
    		filter.getFilterItems().add(new FilterItemInfo("CU.id" ,id , CompareType.EQUALS));
    	}
    	return filter;
//    	return super.getDefaultFilterForQuery();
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
		this.actionAttachment.setVisible(false);
		this.actionAuditResult.setVisible(false);
//		this.actionEdit.setVisible(true);
		this.actionEditBiz.setEnabled(true);
		this.actionExportExcel.setEnabled(true);
		this.tblMain.getGroupManager().setGroup(false);
		tblMain.refresh();
//		this.actionRemove.setVisible(true);
//		this.actionEdit.setVisible(true);
		menuItemRemove.setVisible(false);
	}
	
	
/*	    *//**
     * 获取自定义查询框
     * @return
     * @throws Exception
     */
    private CustomerQueryPanel getFilerUI()throws Exception {
    	filterUI = new IncomeSummaryFilterUI();
    	filterUI.getUIContext().put("incomeDis", true);
    	return filterUI;
	}
    
    /**
     * 列表界面打开是否打开过滤
     */
    @Override
    protected boolean initDefaultFilter() {
    	return true;
    }
    
    /**
     * 获取自定义查询界面
     */
    @Override
    protected CommonQueryDialog initCommonQueryDialog() {
    	CommonQueryDialog abc = super.initCommonQueryDialog();
    	abc.setWidth(500);
    	abc.setHeight(400);
    	try {
    		SCMPromptBoxFactory scmF7Factory =
    			new SCMPromptBoxFactory(getFilerUI(), getMainBizOrgType());
    		abc.setPromptBoxFactory(scmF7Factory);
    		abc.addUserPanel(getFilerUI());
    	} catch (Exception e) {
    	}
    	return abc;
    }

	@Override
	protected IQueryExecutor getQueryExecutor(IMetaDataPK metaDataPK,
			EntityViewInfo info) {
		int period = 0;
		PeriodInfo periodInfo = getPeriod();
		if(periodInfo!=null){
			period  = periodInfo.getNumber();
		}
		FilterInfo oldFilter = info.getFilter();
		FilterInfo filter = new FilterInfo(); //设置过滤条件
		filter.getFilterItems().add(new FilterItemInfo("entrys.distributionSum" ,null,CompareType.NOTEQUALS));
		filter.getFilterItems().add(new FilterItemInfo("entrys.distributionSum" ,0,CompareType.NOTEQUALS));
		//filter.getFilterItems().add(new FilterItemInfo("entrys.period",period,CompareType.EQUALS));
		try {
			filter.mergeFilter(oldFilter, "AND");
		} catch (BOSException e) {
			e.printStackTrace();
		}
		info.setFilter(filter);
		return super.getQueryExecutor(metaDataPK, info);
	}
	
	@Override
	protected void kDEditBiz_actionPerformed(ActionEvent e) throws Exception {
		Map map = new UIContext(this);
		String param = "DISEdit";
		//向弹出界面传入参数
		map.put("bizParam", param);
		IUIWindow uiWindow = null;
		//新建弹出界面
		uiWindow = UIFactory.createUIFactory(UIFactoryName.NEWWIN).create(
				"com.kingdee.eas.custom.bills.client.IncomeSummaryUpdateUI", map, null, OprtState.VIEW);
		if(uiWindow!=null){
			//设置弹出窗口title
			uiWindow.getUIObject().setUITitle("收入分布修改");
			uiWindow.show();
		}
		super.kDEditBiz_actionPerformed(e);
	}


	@Override
	protected void exportExcel_actionPerformed(ActionEvent e) throws Exception {
		try{
			int result = setExcelExporter(tblMain);
			if(result == 0){
				MsgBox.showConfirm2("收入分布导出成功");
			}
		}catch (Exception e2) {
			throw new EASBizException(new NumericExceptionSubItem("","收入分布导出失败，失败原因："+e2.getMessage()));
		}
		
		super.exportExcel_actionPerformed(e);

	}
	/**   
	 * @Title: setExcelExporter1   
	 * @Description: TODO(个人Excel导出测试类，勿用)   
	 * @param: @param tblMain      
	 * @return: void      
	 * @throws   
	 */
	protected static int setExcelExporter(KDTable tblMain) throws Exception {
		Date date = new Date();
		//注意日期格式是HH-mm-SS，不是HH:mm:SS   Excel文件名不允许有":"
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH-mm-SS");  
		String now = sdf.format(date);
		//获取用户选择的导出路径
		String url = null ;
		String dec = null ;
		JFileChooser chooser = new JFileChooser();
		chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);//设置只能选择目录
		int returnVal = chooser.showOpenDialog(null);
		if(returnVal == JFileChooser.APPROVE_OPTION) {
			url =chooser.getSelectedFile().getPath() ;

			String  srcfile = url + "\\收入分布";
			File fileParent = new File(srcfile);
			if(!fileParent.exists()){
				fileParent.mkdirs();   //创建文件夹  
			}
			dec = srcfile + "\\收入分布("+now+").xls";
			//创建HSSFWorkbook对象(excel的文档对象)
			HSSFWorkbook workBook = new HSSFWorkbook();
			//设置字体样式
			HSSFFont font = workBook.createFont();
			font.setColor(HSSFColor.BLACK.index);                 // 颜色
			font.setFontHeightInPoints((short) 15);             // 字体大小
			font.setFontName("仿宋_GB2312");                     // 字体
			font.setBoldweight(HSSFFont.BOLDWEIGHT_NORMAL);     // 加粗
			//font.setItalic(true);                               // 设置斜体
			//font.setUnderline(HSSFFont.U_SINGLE);               // 设置下划线

			//设置单元格样式
			HSSFCellStyle cellStyle = workBook.createCellStyle();
			cellStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN); //下边框
			cellStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);   //左边框
			cellStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);    //上边框
			cellStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);  //右边框

			cellStyle.setAlignment(HSSFCellStyle.ALIGN_JUSTIFY);
			cellStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
			//cellStyle.setFillForegroundColor(HSSFColor.RED.index);           //设置前景色 
			cellStyle.setFillBackgroundColor(HSSFColor.YELLOW.index);    //设置背景颜色    
			cellStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER); // 水平居中
			//设置日期格式  其他类型的字段，也在cellStyle下设置
			//cellStyle.setDataFormat(HSSFDataFormat.getBuiltinFormat(“m/d/yy h:mm”));  
			cellStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER); // 上下居中

			//建立新的sheet对象（excel的表单）
			HSSFSheet sheet = workBook.createSheet(now);       //创建工作表（Excel页签）
			sheet.setDefaultRowHeightInPoints(10);                //设置行高
			sheet.setDefaultColumnWidth(20);					//设置列宽
			HSSFRow row = sheet.createRow(0); //创建Excel的第一行
			row.createCell(0).setCellValue("收入分布");        //给第一行的单元格赋值       


			row.getCell(0).setCellStyle(cellStyle);              //设置单元格样式
			row.getCell(0).getCellStyle().setFont(font);         //设置字体格式   (注意：字体样式写在单元格样式后)
			//row1.setRowStyle(cellStyle);                       //将样式应用到行，但有些样式只对单元格起作用
			//合并单元格          构造参数依次为起始行，截至行，起始列， 截至列
			sheet.addMergedRegion(new CellRangeAddress(0,0,0,10));
			HSSFRow row0 = sheet.createRow(1);
			row0.createCell(0).setCellValue("公司简称");
			row0.createCell(1).setCellValue("业务编号");
			row0.createCell(2).setCellValue("承租人");
			row0.createCell(3).setCellValue("业务类型");
			row0.createCell(4).setCellValue("收入类型");
			row0.createCell(5).setCellValue("起租日");
			row0.createCell(6).setCellValue("资产出表日");
			row0.createCell(7).setCellValue("停息月");
			row0.createCell(8).setCellValue("起息月");
			row0.createCell(9).setCellValue("期间");
			row0.createCell(10).setCellValue("收入分布");
			int[] rows = KDTableUtil.getSelectedRows(tblMain);
			IncomeDistributionCollection collection = new IncomeDistributionCollection();
			Set<String> set = new HashSet<String>();
			if(rows.length>0){
				for (int i = 0; i < rows.length; i++) {
					Object object = tblMain.getRow(rows[i]).getCell("id").getValue();
					String id = object == null?"":object.toString();
					set.add(id);
				}
			}else{
				MsgBox.showConfirm2("请至少选择一条数据");
			}
			for (String id : set) {
				if(!"".equals(id)){
					IncomeDistributionInfo info;
					try {
						info = IncomeDistributionFactory.getRemoteInstance().getIncomeDistributionInfo(new ObjectUuidPK(id));
						collection.add(info);
					} catch (Exception e) {
						MsgBox.showConfirm2("收入分布导出失败,失败原因："+e.getMessage());
					} 
				}
			}
			SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
			for (int i = 0; i < collection.size(); i++) {
				IncomeDistributionEntryCollection entryCollection = IncomeDistributionEntryFactory.getRemoteInstance().getIncomeDistributionEntryCollection("where parent = '"+collection.get(i).getId()+"'");
				for (int j = 0; j < entryCollection.size(); j++) {
					HSSFRow row2 = sheet.createRow(j+2);
					if(collection.get(i).getCompany()!=null){
						CompanyOrgUnitCollection orgUnitInfo = CompanyOrgUnitFactory.getRemoteInstance().getCompanyOrgUnitCollection("where id = '"+collection.get(i).getCompany().getId()+"'");
						if(orgUnitInfo.size()>0){
							row2.createCell(0).setCellValue(orgUnitInfo.get(0).getName());
						}
					}else{
						row2.createCell(0).setCellValue("");
					}
					if(collection.get(i).getBizNumber()!=null){
						TenantContractCollection contractInfo = TenantContractFactory.getRemoteInstance().getTenantContractCollection("where id = '"+collection.get(i).getBizNumber().getId()+"'");
						if(contractInfo.size()>0){
							row2.createCell(1).setCellValue(contractInfo.get(0).getNumber());
						}
					}else{
						row2.createCell(1).setCellValue("");
					}
					if(collection.get(i).getTenant()!=null){
						CustomerCollection info = CustomerFactory.getRemoteInstance().getCustomerCollection("where id = '"+collection.get(i).getTenant().getId()+"'");
						if(info.size()>0){
							row2.createCell(2).setCellValue(info.get(0).getName());
						}
					}else{
						row2.createCell(2).setCellValue("");
					}
					if(entryCollection.get(j).getBizType()!=null){
						TenBizTypeCollection info = TenBizTypeFactory.getRemoteInstance().getTenBizTypeCollection("where id  = '"+entryCollection.get(j).getBizType().getId()+"'");
						if(info.size()>0){
							row2.createCell(3).setCellValue(info.get(0).getName());
						}
					}else{
						row2.createCell(3).setCellValue("");
					}
					if(entryCollection.get(j).getIncomeType()!=null){
						row2.createCell(4).setCellValue(entryCollection.get(j).getIncomeType().toString());
					}else{
						row2.createCell(4).setCellValue("");
					}
					if(entryCollection.get(j).getStartDate()!=null){
						row2.createCell(5).setCellValue(entryCollection.get(j).getStartDate().toString());
					}else{
						row2.createCell(5).setCellValue("");
					}
					if(entryCollection.get(j).getDepartureDate()!=null){
						row2.createCell(6).setCellValue(format.format(entryCollection.get(j).getDepartureDate()));
					}else{
						row2.createCell(6).setCellValue("");
					}
					if(entryCollection.get(j).getEndMonth()!=null){
						row2.createCell(7).setCellValue(convert(entryCollection.get(j).getEndMonth()));
					}else{
						row2.createCell(7).setCellValue("");
					}
					if(entryCollection.get(j).getStartMonth()!=null){
						row2.createCell(8).setCellValue(convert(entryCollection.get(j).getStartMonth()));
					}else{
						row2.createCell(8).setCellValue("");
					}
					if(entryCollection.get(j).getPeriod()!=null){
						row2.createCell(9).setCellValue(convert(entryCollection.get(j).getPeriod()));
					}else{
						row2.createCell(9).setCellValue("");
					}
					if(entryCollection.get(j).getDistributionSum()!=null){
						row2.createCell(10).setCellValue(Double.valueOf(entryCollection.get(j).getDistributionSum().toString()));
						//row2.getCell(10).setCellType(HSSFCell.);
						//row2.getCell(10).getCellStyle().setDataFormat(s);
					}else{
						row2.createCell(10).setCellValue("");
					}

				}

			}
			FileOutputStream fileOut = null ;

			try {
				File srcFile = new File(url);
				File decFile = new File(dec);
				if(srcFile.exists()){  //当文件已存在时，
					//处理方式二：
					//将Excel复制到指定地方在创建新的Excel。
					//cutFile(srcFile, decFile);

					//处理方式一：
					//删除原有 。导出时，最好关闭原有的Excel，并且打卡新导出的Excel时，最好刷新下当前文件夹，以为重复操作有时会存在缓存。
					srcFile.delete();
				}
				fileOut = new FileOutputStream(decFile);
				workBook.write(fileOut);
			} catch (FileNotFoundException e) {
				e.printStackTrace();
			} catch (IOException e) {
				e.printStackTrace();
			} finally{
				try {
					fileOut.close();
				} catch (IOException e) {
					e.printStackTrace();
				}

			}
		}
		return returnVal;
	}
	
	/**
	 * 转换时间格式，将“YYYYMM”类型的字符串转为“YYYY-MM-dd”
	 * 默认为当月的第一天
	 * @param source
	 * @return
	 */
	private static String convert (String source)
    {
        try
        {
            SimpleDateFormat sdf = new SimpleDateFormat ("yyyyMM");
            SimpleDateFormat sdf2 = new SimpleDateFormat ("yyyy-MM-dd");
            Date date = sdf.parse (source);
            Calendar calendar = Calendar.getInstance ();
            calendar.setTime (date);
            //calendar.add (Calendar.MONTH, 1);
            return sdf2.format (calendar.getTime ());
        }
        catch (ParseException e)
        {
            e.printStackTrace ();
        }
        return "";
    }
	/**
	 * output tblMain_tableClicked method
	 */
	protected void tblMain_tableClicked(com.kingdee.bos.ctrl.kdf.table.event.KDTMouseEvent e) throws Exception
	{
		super.tblMain_tableClicked(e);
	}

	/**
	 * output tblMain_tableSelectChanged method
	 */
	protected void tblMain_tableSelectChanged(com.kingdee.bos.ctrl.kdf.table.event.KDTSelectEvent e) throws Exception
	{
		super.tblMain_tableSelectChanged(e);
	}

	/**
	 * output menuItemImportData_actionPerformed method
	 */
	protected void menuItemImportData_actionPerformed(java.awt.event.ActionEvent e) throws Exception
	{
		super.menuItemImportData_actionPerformed(e);
	}

	/**
	 * output actionPageSetup_actionPerformed
	 */
	public void actionPageSetup_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionPageSetup_actionPerformed(e);
	}

	/**
	 * output actionExitCurrent_actionPerformed
	 */
	public void actionExitCurrent_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionExitCurrent_actionPerformed(e);
	}

	/**
	 * output actionHelp_actionPerformed
	 */
	public void actionHelp_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionHelp_actionPerformed(e);
	}

	/**
	 * output actionAbout_actionPerformed
	 */
	public void actionAbout_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionAbout_actionPerformed(e);
	}

	/**
	 * output actionOnLoad_actionPerformed
	 */
	public void actionOnLoad_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionOnLoad_actionPerformed(e);
	}

	/**
	 * output actionSendMessage_actionPerformed
	 */
	public void actionSendMessage_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionSendMessage_actionPerformed(e);
	}

	/**
	 * output actionCalculator_actionPerformed
	 */
	public void actionCalculator_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionCalculator_actionPerformed(e);
	}

	/**
	 * output actionExport_actionPerformed
	 */
	public void actionExport_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionExport_actionPerformed(e);
	}

	/**
	 * output actionExportSelected_actionPerformed
	 */
	public void actionExportSelected_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionExportSelected_actionPerformed(e);
	}

	/**
	 * output actionRegProduct_actionPerformed
	 */
	public void actionRegProduct_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionRegProduct_actionPerformed(e);
	}

	/**
	 * output actionPersonalSite_actionPerformed
	 */
	public void actionPersonalSite_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionPersonalSite_actionPerformed(e);
	}

	/**
	 * output actionProcductVal_actionPerformed
	 */
	public void actionProcductVal_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionProcductVal_actionPerformed(e);
	}

	/**
	 * output actionExportSave_actionPerformed
	 */
	public void actionExportSave_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionExportSave_actionPerformed(e);
	}

	/**
	 * output actionExportSelectedSave_actionPerformed
	 */
	public void actionExportSelectedSave_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionExportSelectedSave_actionPerformed(e);
	}

	/**
	 * output actionKnowStore_actionPerformed
	 */
	public void actionKnowStore_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionKnowStore_actionPerformed(e);
	}

	/**
	 * output actionAnswer_actionPerformed
	 */
	public void actionAnswer_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionAnswer_actionPerformed(e);
	}

	/**
	 * output actionRemoteAssist_actionPerformed
	 */
	public void actionRemoteAssist_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionRemoteAssist_actionPerformed(e);
	}

	/**
	 * output actionPopupCopy_actionPerformed
	 */
	public void actionPopupCopy_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionPopupCopy_actionPerformed(e);
	}

	/**
	 * output actionHTMLForMail_actionPerformed
	 */
	public void actionHTMLForMail_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionHTMLForMail_actionPerformed(e);
	}

	/**
	 * output actionExcelForMail_actionPerformed
	 */
	public void actionExcelForMail_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionExcelForMail_actionPerformed(e);
	}

	/**
	 * output actionHTMLForRpt_actionPerformed
	 */
	public void actionHTMLForRpt_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionHTMLForRpt_actionPerformed(e);
	}

	/**
	 * output actionExcelForRpt_actionPerformed
	 */
	public void actionExcelForRpt_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionExcelForRpt_actionPerformed(e);
	}

	/**
	 * output actionLinkForRpt_actionPerformed
	 */
	public void actionLinkForRpt_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionLinkForRpt_actionPerformed(e);
	}

	/**
	 * output actionPopupPaste_actionPerformed
	 */
	public void actionPopupPaste_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionPopupPaste_actionPerformed(e);
	}

	/**
	 * output actionToolBarCustom_actionPerformed
	 */
	public void actionToolBarCustom_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionToolBarCustom_actionPerformed(e);
	}

	/**
	 * output actionCloudFeed_actionPerformed
	 */
	public void actionCloudFeed_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionCloudFeed_actionPerformed(e);
	}

	/**
	 * output actionCloudShare_actionPerformed
	 */
	public void actionCloudShare_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionCloudShare_actionPerformed(e);
	}

	/**
	 * output actionCloudScreen_actionPerformed
	 */
	public void actionCloudScreen_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionCloudScreen_actionPerformed(e);
	}

	/**
	 * output actionXunTongFeed_actionPerformed
	 */
	public void actionXunTongFeed_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionXunTongFeed_actionPerformed(e);
	}

	/**
	 * output actionAddNew_actionPerformed
	 */
	public void actionAddNew_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionAddNew_actionPerformed(e);
	}

	/**
	 * output actionView_actionPerformed
	 */
	public void actionView_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionView_actionPerformed(e);
	}

	/**
	 * output actionEdit_actionPerformed
	 */
	public void actionEdit_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionEdit_actionPerformed(e);
	}

	/**
	 * output actionRemove_actionPerformed
	 */
	public void actionRemove_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionRemove_actionPerformed(e);
	}

	/**
	 * output actionRefresh_actionPerformed
	 */
	public void actionRefresh_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionRefresh_actionPerformed(e);
	}

	/**
	 * output actionPrint_actionPerformed
	 */
	public void actionPrint_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionPrint_actionPerformed(e);
	}

	/**
	 * output actionPrintPreview_actionPerformed
	 */
	public void actionPrintPreview_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionPrintPreview_actionPerformed(e);
	}

	/**
	 * output actionLocate_actionPerformed
	 */
	public void actionLocate_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionLocate_actionPerformed(e);
	}

	/**
	 * output actionQuery_actionPerformed
	 */
	public void actionQuery_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionQuery_actionPerformed(e);
	}

	/**
	 * output actionImportData_actionPerformed
	 */
	public void actionImportData_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionImportData_actionPerformed(e);
	}

	/**
	 * output actionAttachment_actionPerformed
	 */
	public void actionAttachment_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionAttachment_actionPerformed(e);
	}

	/**
	 * output actionExportData_actionPerformed
	 */
	public void actionExportData_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionExportData_actionPerformed(e);
	}

	/**
	 * output actionToExcel_actionPerformed
	 */
	public void actionToExcel_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionToExcel_actionPerformed(e);
	}

	/**
	 * output actionStartWorkFlow_actionPerformed
	 */
	public void actionStartWorkFlow_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionStartWorkFlow_actionPerformed(e);
	}

	/**
	 * output actionPublishReport_actionPerformed
	 */
	public void actionPublishReport_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionPublishReport_actionPerformed(e);
	}

	/**
	 * output actionCancel_actionPerformed
	 */
	public void actionCancel_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionCancel_actionPerformed(e);
	}

	/**
	 * output actionCancelCancel_actionPerformed
	 */
	public void actionCancelCancel_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionCancelCancel_actionPerformed(e);
	}

	/**
	 * output actionQueryScheme_actionPerformed
	 */
	public void actionQueryScheme_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionQueryScheme_actionPerformed(e);
	}

	/**
	 * output actionCreateTo_actionPerformed
	 */
	public void actionCreateTo_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionCreateTo_actionPerformed(e);
	}

	/**
	 * output actionCopyTo_actionPerformed
	 */
	public void actionCopyTo_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionCopyTo_actionPerformed(e);
	}

	/**
	 * output actionTraceUp_actionPerformed
	 */
	public void actionTraceUp_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionTraceUp_actionPerformed(e);
	}

	/**
	 * output actionTraceDown_actionPerformed
	 */
	public void actionTraceDown_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionTraceDown_actionPerformed(e);
	}

	/**
	 * output actionVoucher_actionPerformed
	 */
	public void actionVoucher_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionVoucher_actionPerformed(e);
	}

	/**
	 * output actionDelVoucher_actionPerformed
	 */
	public void actionDelVoucher_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionDelVoucher_actionPerformed(e);
	}

	/**
	 * output actionAuditResult_actionPerformed
	 */
	public void actionAuditResult_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionAuditResult_actionPerformed(e);
	}

	/**
	 * output actionViewDoProccess_actionPerformed
	 */
	public void actionViewDoProccess_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionViewDoProccess_actionPerformed(e);
	}

	/**
	 * output actionMultiapprove_actionPerformed
	 */
	public void actionMultiapprove_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionMultiapprove_actionPerformed(e);
	}

	/**
	 * output actionNextPerson_actionPerformed
	 */
	public void actionNextPerson_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionNextPerson_actionPerformed(e);
	}

	/**
	 * output actionWorkFlowG_actionPerformed
	 */
	public void actionWorkFlowG_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionWorkFlowG_actionPerformed(e);
	}

	/**
	 * output actionSendSmsMessage_actionPerformed
	 */
	public void actionSendSmsMessage_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionSendSmsMessage_actionPerformed(e);
	}

	/**
	 * output actionSignature_actionPerformed
	 */
	public void actionSignature_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionSignature_actionPerformed(e);
	}

	/**
	 * output actionWorkflowList_actionPerformed
	 */
	public void actionWorkflowList_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionWorkflowList_actionPerformed(e);
	}

	/**
	 * output actoinViewSignature_actionPerformed
	 */
	public void actoinViewSignature_actionPerformed(ActionEvent e) throws Exception
	{
		super.actoinViewSignature_actionPerformed(e);
	}

	/**
	 * output actionNumberSign_actionPerformed
	 */
	public void actionNumberSign_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionNumberSign_actionPerformed(e);
	}

	/**
	 * output actionTDPrint_actionPerformed
	 */
	public void actionTDPrint_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionTDPrint_actionPerformed(e);
	}

	/**
	 * output actionTDPrintPreview_actionPerformed
	 */
	public void actionTDPrintPreview_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionTDPrintPreview_actionPerformed(e);
	}

	/**
	 * output getBizInterface method
	 */
	protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
	{
		return com.kingdee.eas.custom.bills.IncomeDistributionFactory.getRemoteInstance();
	}

	/**
	 * output createNewData method
	 */
	protected com.kingdee.bos.dao.IObjectValue createNewData()
	{
		com.kingdee.eas.custom.bills.IncomeDistributionInfo objectValue = new com.kingdee.eas.custom.bills.IncomeDistributionInfo();

		return objectValue;
	}
	
	
	/**
	 * 获取当前会计期间
	 * @return 
	 * @throws BOSException 
	 * @throws BOSException
	 * @throws EASBizException 
	 * @throws EASBizException
	 */
	public static PeriodInfo getPeriod() {
		try {
			CompanyOrgUnitInfo companyInfo= SysContext.getSysContext().getCurrentFIUnit();//获取当前公司组织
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
		} catch (Exception e) {
			System.out.println("获取当前会计期间失败，失败原因："+e.getLocalizedMessage());
			return null;
		}
	}

}