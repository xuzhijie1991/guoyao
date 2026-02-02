/**
 * output package name
 */
package com.kingdee.eas.custom.bills.client;

import java.awt.event.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.JFileChooser;

import org.apache.log4j.Logger;
import org.apache.poi4cp.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi4cp.ss.usermodel.Cell;
import org.apache.poi4cp.ss.usermodel.DataFormatter;
import org.apache.poi4cp.ss.usermodel.DateUtil;
import org.apache.poi4cp.ss.usermodel.Row;
import org.apache.poi4cp.ss.usermodel.Sheet;
import org.apache.poi4cp.ss.usermodel.Workbook;
import org.apache.poi4cp.ss.usermodel.WorkbookFactory;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.metadata.IMetaDataPK;
import com.kingdee.bos.metadata.data.SortType;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SorterItemCollection;
import com.kingdee.bos.metadata.entity.SorterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.dao.query.IQueryExecutor;
import com.kingdee.bos.dao.query.SQLExecutorFactory;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.csinterface.syncdatabase.SQLFacadeFactory;
import com.kingdee.eas.custom.bills.IncomeDistributionCollection;
import com.kingdee.eas.custom.bills.IncomeDistributionEntryCollection;
import com.kingdee.eas.custom.bills.IncomeDistributionEntryFactory;
import com.kingdee.eas.custom.bills.IncomeDistributionEntryInfo;
import com.kingdee.eas.custom.bills.IncomeDistributionFactory;
import com.kingdee.eas.custom.bills.IncomeDistributionInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.incomeType;
import com.kingdee.eas.framework.*;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.NumericExceptionSubItem;

/**
 * output class name
 */
public class IncomeCalculateListUI extends AbstractIncomeCalculateListUI
{
    private static final Logger logger = CoreUIObject.getLogger(IncomeCalculateListUI.class);
    
    
    static InputStream inputStream;
    static String url = null ;
    @Override
    protected IQueryExecutor getQueryExecutor(IMetaDataPK arg0,
    		EntityViewInfo info) {
    	FilterInfo oldFilter = info.getFilter();
    	FilterInfo filter = new FilterInfo(); //设置过滤条件
    	filter.getFilterItems().add(new FilterItemInfo("description" ,null,CompareType.EQUALS));
    	filter.getFilterItems().add(new FilterItemInfo("isLast" ,1,CompareType.EQUALS));
    	try {
    		filter.mergeFilter(oldFilter, "AND");
    	} catch (BOSException e) {
    		e.printStackTrace();
    	}
    	info.setFilter(filter);
    	return super.getQueryExecutor(arg0, info);
    }
    
    @Override
    public void onLoad() throws Exception {
    	super.onLoad();
    	this.tblMain.getGroupManager().setGroup(false);
    	//this.tblMain.getGroupManager().removeGroup();
    }
    
    /**
     * 根据合同编号、测算类型和日期排序
     */
    @Override
    protected void beforeExcutQuery(EntityViewInfo ev) {
    	SorterItemCollection sortCol = new SorterItemCollection();
    	SorterItemInfo sort1 = new SorterItemInfo("number");		
    	sort1.setSortType(SortType.DESCEND);
    	SorterItemInfo sort2 = new SorterItemInfo("entrys.date");		
    	sort2.setSortType(SortType.ASCEND);
    	SorterItemInfo sort3 = new SorterItemInfo("typeName");		
    	sort3.setSortType(SortType.DESCEND);
    	sortCol.add(sort1);
    	sortCol.add(sort2);
    	sortCol.add(sort3);
    	ev.setSorter(sortCol);
    	super.beforeExcutQuery(ev);
    }
    /**
     * output class constructor
     */
    public IncomeCalculateListUI() throws Exception
    {
        super();
    }
 
    /**
     * output actionRefresh_actionPerformed
     */
    public void actionRefresh_actionPerformed(ActionEvent e) throws Exception
    {
    	/*TenantContractCollection contractCollection = TenantContractFactory.getRemoteInstance().getTenantContractCollection();
    	String id = "";
    	try {
    		for (int i = 0; i < contractCollection.size(); i++) {
    			id = contractCollection.get(i).getId().toString();
    			if(contractCollection.get(i).getEntrys().size()>0&&contractCollection.get(i).getCashEntry().size()==0){
    			TenantContractInfo info = TenantContractFactory.getRemoteInstance().getTenantContractInfo("select *,company.*,tenant.*,bizTypeDisplay.*,entrys.*," +
    					"Assentrys.*,Assentrys.costType.*  where id = '"+contractCollection.get(i).getId()+"'");
    			info.getEuipment();
    			System.out.println("----------------执行第"+i+"条数据------------------");
    			TenantContractFactory.getRemoteInstance().save(info);
    			}
    		}
		} catch (Exception e2) {
			e2.printStackTrace();
			System.out.println(id);
			throw new EASBizException(new NumericExceptionSubItem("","执行合同"+id+"失败"));
		}*/
    	//获取解析excel后得到的数据
    	  /* String str = "";
    		try {
    			//url = "C:\\Users\\xuehe\\Desktop\\天津合同编号.xlsx";
    			List<Map<String, Object>> listBizNumber = setExcelImport(2,0,1);
    			if(listBizNumber.size()>0){
    				for (int i = 0; i < listBizNumber.size(); i++) {
    					//int z = 1/0;
    					Map<String, Object> map = listBizNumber.get(i);
    					if(listBizNumber.get(i).get("biznumber")!=null){
    						IncomeDistributionCollection collection = null;
    						//IncomeDistributionInfo distributionInfo = new IncomeDistributionInfo();
    						TenantContractCollection info = TenantContractFactory.getRemoteInstance().getTenantContractCollection("where number = '"+listBizNumber.get(i).get("biznumber")+"' and isLast = 1");
    						if(info.size()>0){	
    							collection = IncomeDistributionFactory.getRemoteInstance().getIncomeDistributionCollection("where bizNumber.Id = '"+info.get(0).getId()+"'");
    							distributionInfo.setTenant(info.get(0).getTenant());
    							distributionInfo.setCompany(info.get(0).getCompany());
    							distributionInfo.setCU(info.get(0).getCU());
    							distributionInfo.setBizNumber(info.get(0));
    						if(collection.size()>0){
    							String period = "";
    							if (map.get("incomeType").toString().indexOf(".0") >= 0) {
    								period = map.get("incomeType").toString().replace(".0","");
    							}
    							IncomeDistributionEntryCollection entryCollection = IncomeDistributionEntryFactory.getRemoteInstance().getIncomeDistributionEntryCollection("where parent = '"+collection.get(0).getId()+"'");
    							//int b = 1/0;
    							for (int j = 0; j < entryCollection.size(); j++) {
    								entryCollection.get(j).setDistributionSum(new BigDecimal(map.get(entryCollection.get(j).getPeriod()).toString()));
    								IncomeDistributionEntryFactory.getRemoteInstance().update(new ObjectUuidPK(entryCollection.get(j).getId()), entryCollection.get(j));
    								str = str + entryCollection.get(j).getId()+",";
    							}
    						}
    						System.out.println("执行-----"+i+"行");
    					}else{
							System.out.println(map.get("biznumber")+",未找到对应合同数据");
							int z = 1/0;
						}
    				}
    				//System.out.println(str);
    			}
    		} catch (Exception e1) {
    			// TODO Auto-generated catch block
    			e1.printStackTrace();
    		}*/
    	//合同现金流整理代码
    	/*String sql = "SELECT DISTINCT tcae.FParentID,tcae.CFBeginEnd FROM CT_BUS_TenantContractAssEntry tcae "+
    				"left join  CT_BAS_CostType t2 on tcae.CFCostTypeID = t2.fid "+
    				"left join CT_BUS_TenantContract t3 on t3.fid =  tcae.fparentid "+
    				"where t2.fnumber = 'KXLX_2' and tcae.CFPayWay =3 and tcae.CFBeginEnd = 0";
    	IRowSet rowSet = SQLFacadeFactory.getRemoteInstance().getRowset(sql);
    	int count = 0;
    	while (rowSet.next()) {
			String parentid = rowSet.getObject("FParentID")	== null?"":rowSet.getObject("FParentID").toString();
			String update = "update CT_BUS_TenantContractAssEntry set CFBeginEnd = 1 where CFCostTypeID = 'IBUAAAAY19sda64P' and CFPayWay =3 and CFBeginEnd = 0 and FParentID = '"+parentid+"'";
			SQLFacadeFactory.getRemoteInstance().exeSQL(update);
			TenantContractCollection contractCollection = TenantContractFactory.getRemoteInstance().getTenantContractCollection("select *,entrys.*,entrys.taxRate.*,tenBizType.*,AssEntrys.*,AssEntrys.costType.*,AssEntrys.taxRate.*,RevCalEntry.* where id = '"+parentid+"'");
			if(contractCollection.size()>0){
				try {
					TenantContractFactory.getRemoteInstance().save(contractCollection.get(0));
				} catch (Exception e2) {
					System.out.println("错误条数："+count+++"错误原因："+e2.getMessage());
				}
				
			}
		}*/
        super.actionRefresh_actionPerformed(e);
    }

    
    protected static List<Map<String, Object>> setExcelImport(int sheetNumber,
			int headerNumber,
			int rowStart) throws Exception {
		Date date = new Date();
		//注意日期格式是HH-mm-SS，不是HH:mm:SS   Excel文件名不允许有":"
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH-mm-SS");  
		String now = sdf.format(date);
		//获取用户选择的导入的文件
		url = null ;
		String dec = null ;
		JFileChooser chooser = new JFileChooser();
		chooser.setFileSelectionMode(JFileChooser.FILES_ONLY);//设置只能选择文件
		int returnVal = chooser.showOpenDialog(null);
		if(returnVal == JFileChooser.APPROVE_OPTION) {
			url =chooser.getSelectedFile().getPath() ;
			File fileParent = new File(url);
			inputStream = new FileInputStream(fileParent);
			String fileName  = fileParent.getName();
			String fileType  = fileName.substring(fileName.lastIndexOf("."));
			if (!fileType.toUpperCase().equals(".XLS")&&!fileType.toUpperCase().equals(".XLSX")) {
				throw new EASBizException(new NumericExceptionSubItem("","文件类型错误"));
			}
			return readeExcelData(inputStream,sheetNumber,headerNumber,rowStart);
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
		int hang = 0;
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
				hang = i;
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
			System.out.println("第"+hang+"报错");
			throw new EASBizException(new NumericExceptionSubItem("","数据导入异常，失败原因为："+e.getMessage()));
		}finally{
			try {
				excelInputSteam.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
    
    /**
     * output storeFields method
     */
    public void storeFields()
    {
        super.storeFields();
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
        return com.kingdee.eas.custom.bills.IncomeCalculateFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.bills.IncomeCalculateInfo objectValue = new com.kingdee.eas.custom.bills.IncomeCalculateInfo();
		
        return objectValue;
    }
    
    
   /**
    * 收入分布导入代码（备用）
    * 插入收入分布数据，尽插入期间数据
    */
	//获取解析excel后得到的数据
	   // String str = "";
/*		try {
			url = "C:\\Users\\xuehe\\Desktop\\天津合同编号.xlsx";
			List<Map<String, Object>> listBizNumber = setExcelImport(0,0,1);
			if(listBizNumber.size()>0){
				for (int i = 0; i < listBizNumber.size(); i++) {
					//int z = 1/0;
					Map<String, Object> map = listBizNumber.get(i);
					if(listBizNumber.get(i).get("biznumber")!=null){
						//IncomeDistributionCollection collection = null;
						IncomeDistributionInfo distributionInfo = new IncomeDistributionInfo();
						TenantContractCollection info = TenantContractFactory.getRemoteInstance().getTenantContractCollection("where number = '"+listBizNumber.get(i).get("biznumber")+"' and isLast = 1");
						if(info.size()>0){	
							//collection = IncomeDistributionFactory.getRemoteInstance().getIncomeDistributionCollection("where bizNumber.Id = '"+info.get(0).getId()+"'");
							distributionInfo.setTenant(info.get(0).getTenant());
							distributionInfo.setCompany(info.get(0).getCompany());
							distributionInfo.setCU(info.get(0).getCU());
							distributionInfo.setBizNumber(info.get(0));
						
						
						if(collection.size()>0){
							String period = "";
							if (map.get("incomeType").toString().indexOf(".0") >= 0) {
								period = map.get("incomeType").toString().replace(".0","");
							}
							IncomeDistributionEntryCollection entryCollection = IncomeDistributionEntryFactory.getRemoteInstance().getIncomeDistributionEntryCollection("where parent = '"+collection.get(0).getId()+"' and incomeType = '"+period+"'");
							//int b = 1/0;
							for (int j = 0; j < entryCollection.size(); j++) {
								entryCollection.get(j).setDistributionSum(new BigDecimal(map.get(entryCollection.get(j).getPeriod()).toString()));
								IncomeDistributionEntryFactory.getRemoteInstance().update(new ObjectUuidPK(entryCollection.get(j).getId()), entryCollection.get(j));
								str = str + entryCollection.get(j).getId()+",";
							}
						}
						File fileParent = new File(url);
						inputStream = new FileInputStream(fileParent);
						List<Map<String, Object>> listPeriod = readeExcelData(inputStream,1,0,1);
						IncomeDistributionEntryCollection entryCollection = distributionInfo.getEntrys();
						if(listPeriod.size()>0){
							//int w = 1/0;
							for (int j = 0; j < listPeriod.size(); j++) {
								IncomeDistributionEntryInfo distributionEntryInfoInt = new IncomeDistributionEntryInfo();
								//IncomeDistributionEntryInfo distributionEntryInfoCon = new IncomeDistributionEntryInfo();
								//IncomeDistributionEntryInfo distributionEntryInfoCha = new IncomeDistributionEntryInfo();
								distributionEntryInfoInt.setPeriod(listPeriod.get(j).get("period").toString());
								//distributionEntryInfoCon.setPeriod(listPeriod.get(j).get("period").toString());
								//distributionEntryInfoCha.setPeriod(listPeriod.get(j).get("period").toString());
								distributionEntryInfoInt.setIncomeType(incomeType.INTERESTINCOME);
								//distributionEntryInfoCon.setIncomeType(incomeType.CONSULTINGFEES);
								//distributionEntryInfoCha.setIncomeType(incomeType.POUNDAGE);
								entryCollection.add(distributionEntryInfoInt);
								//entryCollection.add(distributionEntryInfoCon);
								//entryCollection.add(distributionEntryInfoCha);
							}
						}
						IncomeDistributionFactory.getRemoteInstance().addnew(distributionInfo);
					}
					}else{
						System.out.println(map.get("bizNumber")+",未找到对应合同数据");
						int z = 1/0;
					}
				}
				//System.out.println(str);
			}
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
*/
}