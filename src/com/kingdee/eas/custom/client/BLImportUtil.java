package com.kingdee.eas.custom.client;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.Map.Entry;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.cp.sm.util.DateUtil;
import com.kingdee.eas.custom.ExcelUtil;
import com.kingdee.eas.custom.basedata.CostTypeFactory;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.basedata.MoneyTypeCollection;
import com.kingdee.eas.custom.basedata.MoneyTypeFactory;
import com.kingdee.eas.custom.basedata.MoneyTypeInfo;
import com.kingdee.eas.custom.bills.TaxRateCollection;
import com.kingdee.eas.custom.bills.TaxRateFactory;
import com.kingdee.eas.custom.bills.TaxRateInfo;
import com.kingdee.eas.custom.businessbills.RefFeeTypeUtil;
import com.kingdee.eas.custom.businessbills.RevDirectionEnum;
import com.kingdee.eas.custom.businessbills.TenantContract;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCashEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.beforeOrAfterEnum;
import com.kingdee.eas.custom.util.CheckValue;
import com.kingdee.eas.custom.util.EleasingFacadeUtil;
import com.kingdee.eas.custom.util.MyMsg;
import com.kingdee.eas.custom.util.EleasingFacadeUtil.BaseDataNoFoundException;
import com.kingdee.eas.fm.common.FMIsqlFacadeFactory;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.NumericExceptionSubItem;

public class BLImportUtil {
	private static void baseVerify(String filePath, 
			Map<String, String> fieldsMap,
			Map<String, String> mandatoryFieldsMap,
			Map<String, Integer> headMap, 
			Map<Integer, String> headMap2,
			Map<Integer, Map<String, Object>> bodyMap) throws Exception {
		Workbook workbook = ExcelUtil.readExcelFile(filePath);
		Sheet sheet = workbook.getSheetAt(0);
		// 验证行数
		int rowNum = sheet.getLastRowNum();
		if(rowNum < 2) {
    		throw new Exception("文件内容错误，至少需要一行数据");
		}
		// 表头
		Row firstRow = sheet.getRow(0);
		for(int i = firstRow.getFirstCellNum(); i <= firstRow.getLastCellNum(); i ++) {
			Cell cell = firstRow.getCell(i);
			if(cell != null && fieldsMap.containsKey(cell.getStringCellValue())) {
				headMap.put(cell.getStringCellValue(), i);
				headMap2.put(i, cell.getStringCellValue());
			}
		}
		// 数据
		for(int k = 2; k <= sheet.getLastRowNum(); k ++) {
			Row row = sheet.getRow(k);
			if(row == null) continue;
			Map<String, Object> rowMap = new HashMap<String, Object>();
			for(int i = row.getFirstCellNum(); i <= row.getLastCellNum(); i ++) {
				if(!headMap2.containsKey(i)) continue;
				Cell cell = row.getCell(i);
				if(cell == null) continue;
				String key = headMap2.get(i);
				String type = fieldsMap.get(key);
				if(Cell.CELL_TYPE_STRING == cell.getCellType()) {
					if(cell.getStringCellValue() != null
							&& !"".equals(cell.getStringCellValue())) {
						rowMap.put(key, cell.getStringCellValue());
					}
				} else if(Cell.CELL_TYPE_NUMERIC == cell.getCellType()) {
					if(BLImportField.TYPE_DATE.equals(type)) {
						if(cell.getDateCellValue() != null) {
							rowMap.put(key, cell.getDateCellValue());
						}
					} else {
						rowMap.put(key, cell.getNumericCellValue());
					}
				}
			}
			bodyMap.put(k, rowMap);
		}
		// 验证表头
		for (Map.Entry<String, String> mandatory : mandatoryFieldsMap.entrySet()) {
			if(!headMap.containsKey(mandatory.getKey())) {
				throw new Exception("表头必须包含字段【" + mandatory.getKey() + "】");
			}
	    }
		// 验证数据
		for (Map.Entry<Integer, Map<String, Object>> entry : bodyMap.entrySet()) {
			int row = entry.getKey();
			Map<String, Object> cellMap = entry.getValue();
			for (Map.Entry<String, String> mandatory : mandatoryFieldsMap.entrySet()) {
				if(!cellMap.containsKey(mandatory.getKey())) {
					throw new Exception("第【" + (row+1) + "】行缺少必填字段【" + mandatory.getKey() + "】");
				}
			}
		}
	}
	
	private static Map<String,String> searchFeeTypeFromDb(List<String> feeTypeNameList) throws Exception {
		int size = 2000;
		List<List<String>> subLists = new ArrayList<List<String>>();
		for (int i = 0; i < feeTypeNameList.size(); i += size) {
		    int end = Math.min(i + size, feeTypeNameList.size());
		    subLists.add(feeTypeNameList.subList(i, end));
		}
		Map<String,String> dbMap = new HashMap<String,String>();
		for(int i = 0; i < subLists.size(); i ++) {
			List<String> subSubList = subLists.get(i);
			List<String> paramList = new ArrayList<String>();
			StringBuilder sql = new StringBuilder();
	    	sql.append(" /*dialect*/ ");
	    	sql.append(" select fid,fname_l2 as fname from CT_BAS_CostType where fname_l2 in ( ");
	    	for(int k = 0; k < subSubList.size(); k ++) {
	    		String fname = subSubList.get(k);
	    		paramList.add(fname);
	    		if(k == 0) {
	    			sql.append("?");
	    		} else {
	    			sql.append(",?");
	    		}
	    	}
	    	sql.append(") ");
	    	IRowSet rowSet = FMIsqlFacadeFactory.getRemoteInstance().executeQuery(sql.toString(), paramList.toArray());
	    	while(rowSet.next()) {
	    		dbMap.put(rowSet.getString("fname"), rowSet.getString("fid"));
	    	}
		}
		return dbMap;
	}
	
	private static Map<String,String> searchSupplierFromDb(List<String> supplierNameList) throws Exception {
		int size = 2000;
		List<List<String>> subLists = new ArrayList<List<String>>();
		for (int i = 0; i < supplierNameList.size(); i += size) {
		    int end = Math.min(i + size, supplierNameList.size());
		    subLists.add(supplierNameList.subList(i, end));
		}
		Map<String,String> dbMap = new HashMap<String,String>();
		for(int i = 0; i < subLists.size(); i ++) {
			List<String> subSubList = subLists.get(i);
			List<String> paramList = new ArrayList<String>();
			StringBuilder sql = new StringBuilder();
	    	sql.append(" /*dialect*/ ");
	    	sql.append(" select fid,fname_l2 as fname from T_BD_Supplier where fname_l2 in ( ");
	    	for(int k = 0; k < subSubList.size(); k ++) {
	    		String fname = subSubList.get(k);
	    		paramList.add(fname);
	    		if(k == 0) {
	    			sql.append("?");
	    		} else {
	    			sql.append(",?");
	    		}
	    	}
	    	sql.append(") ");
	    	IRowSet rowSet = FMIsqlFacadeFactory.getRemoteInstance().executeQuery(sql.toString(), paramList.toArray());
	    	while(rowSet.next()) {
	    		dbMap.put(rowSet.getString("fname"), rowSet.getString("fid"));
	    	}
		}
		return dbMap;
	}
	
	private static Map<String,String> searchContractFromDb(List<String> contractNumberList) throws Exception {
		int size = 2000;
		List<List<String>> subLists = new ArrayList<List<String>>();
		for (int i = 0; i < contractNumberList.size(); i += size) {
		    int end = Math.min(i + size, contractNumberList.size());
		    subLists.add(contractNumberList.subList(i, end));
		}
		Map<String,String> dbFnumberMap = new HashMap<String,String>();
		for(int i = 0; i < subLists.size(); i ++) {
			List<String> subSubList = subLists.get(i);
			List<String> paramList = new ArrayList<String>();
			StringBuilder sql = new StringBuilder();
	    	sql.append(" /*dialect*/ ");
	    	sql.append(" select fid,fnumber from ct_bus_tenantcontract where fnumber in ( ");
	    	for(int k = 0; k < subSubList.size(); k ++) {
	    		String fnumber = subSubList.get(k);
	    		paramList.add(fnumber);
	    		if(k == 0) {
	    			sql.append("?");
	    		} else {
	    			sql.append(",?");
	    		}
	    	}
	    	sql.append(") ");
	    	IRowSet rowSet = FMIsqlFacadeFactory.getRemoteInstance().executeQuery(sql.toString(), paramList.toArray());
	    	while(rowSet.next()) {
	    		dbFnumberMap.put(rowSet.getString("fnumber"), rowSet.getString("fid"));
	    	}
		}
		return dbFnumberMap;
	}
	
	private static void deleteOldData(List<String> dbFidList, String table) throws Exception {
		int size = 2000;
		List<List<String>> subLists = new ArrayList<List<String>>();
		for (int i = 0; i < dbFidList.size(); i += size) {
		    int end = Math.min(i + size, dbFidList.size());
		    subLists.add(dbFidList.subList(i, end));
		}
		for(int i = 0; i < subLists.size(); i ++) {
			List<String> subSubList = subLists.get(i);
			List<Object> paramList = new ArrayList<Object>();
			StringBuilder sql = new StringBuilder();
			sql.append(" /*dialect*/ ");
	    	sql.append(" delete from " + table + " where FParentID in ( ");
	    	for(int k = 0; k < subSubList.size(); k ++) {
	    		String fnumber = subSubList.get(k);
	    		paramList.add(fnumber);
	    		if(k == 0) {
	    			sql.append("?");
	    		} else {
	    			sql.append(",?");
	    		}
	    	}
	    	sql.append(") ");
	    	System.out.println(sql.toString());
	    	FMIsqlFacadeFactory.getRemoteInstance().executeSql(sql.toString(), paramList.toArray());
		}
	}
	
	private static void verifyDbFeeType(Map<String,String> dbFeeTypeMap, 
			List<String> dbFnameList, List<String> dbFidList,
			List<String> feeTypeNameList) throws Exception {
		for (Map.Entry<String,String> entry : dbFeeTypeMap.entrySet()) {
			dbFnameList.add(entry.getKey());	
			dbFidList.add(entry.getValue());
		}
		feeTypeNameList.removeAll(dbFnameList);
		String error = "";
		if(feeTypeNameList.size() > 0) {
			for(int i = 0; i < feeTypeNameList.size(); i ++) {
				error += feeTypeNameList.get(i) + ",";
			}
			throw new Exception("以下费用类型在系统中不存在【" + error + "】");
		}
	}
	
	private static void verifyDbSupplier(Map<String,String> dbSupplierMap, 
			List<String> dbFnameList, List<String> dbFidList,
			List<String> suppplierNameList) throws Exception {
		for (Map.Entry<String,String> entry : dbSupplierMap.entrySet()) {
			dbFnameList.add(entry.getKey());	
			dbFidList.add(entry.getValue());
		}
		suppplierNameList.removeAll(dbFnameList);
		String error = "";
		if(suppplierNameList.size() > 0) {
			for(int i = 0; i < suppplierNameList.size(); i ++) {
				error += suppplierNameList.get(i) + ",";
			}
			throw new Exception("以下收付款对象在系统中不存在【" + error + "】");
		}
	}
	
	private static void verifyDbContract(Map<String,String> dbFnumberMap, 
			List<String> dbFnumberList, List<String> dbFidList,
			List<String> contractNumberList) throws Exception {
		for (Map.Entry<String,String> entry : dbFnumberMap.entrySet()) {
			dbFnumberList.add(entry.getKey());	
			dbFidList.add(entry.getValue());
		}
//		contractNumberList.removeAll(dbFnumberList);
//		String error = "";
//		if(contractNumberList.size() > 0) {
//			for(int i = 0; i < contractNumberList.size(); i ++) {
//				error += contractNumberList.get(i) + ",";
//			}
//			throw new Exception("以下合同号在系统中不存在【" + error + "】");
//		}
	}
	
	private static void insertNewData4Entry(Map<Integer, Map<String, Object>> bodyMap, 
			Map<String, String> allFields, Map<String,String> dbFnumberMap) throws Exception {
		for (Map.Entry<Integer, Map<String, Object>> entry : bodyMap.entrySet()) {
			Map<String, Object> rowMap = entry.getValue();
			String keySQL = "";
	    	String valueSQL = "";
	    	List<Object> paramList = new ArrayList<Object>();
	    	String parent = null;
	    	for (Map.Entry<String, Object> subEntry : rowMap.entrySet()) {
	    		if("FID".equals(subEntry.getKey().toUpperCase())) {
	    			continue;
	    		}
	    		if("FPARENTID".equals(subEntry.getKey().toUpperCase())) {
	    			parent = (String)subEntry.getValue();
	    			continue;
	    		}
	    		keySQL += " ," + subEntry.getKey();
	    		valueSQL += " ,?";
	    		String type = allFields.get(subEntry.getKey());
	    		if(BLImportField.TYPE_DATE.equals(type)
	    				&& subEntry.getValue() instanceof Date) {
	    			paramList.add(DateUtil.toString((Date)subEntry.getValue(), "yyyy-MM-dd HH:mm:ss"));
	    		} else {
	    			paramList.add(subEntry.getValue());
	    		}
	    	}
	    	String fparentId = dbFnumberMap.get(parent);
			StringBuilder sql = new StringBuilder();
			sql.append(" /*dialect*/ ");
	    	sql.append(" insert into CT_BUS_TenantContractEntry(fid,FParentID" + keySQL + ") values(?,?" + valueSQL + ") ");
	    	paramList.add(0, fparentId);
	    	paramList.add(0, BOSUuid.create((new TenantContractEntryInfo()).getBOSType()).toString());
			FMIsqlFacadeFactory.getRemoteInstance().executeSql(sql.toString(), paramList.toArray());
		}
	}
	
	private static void insertNewData4AssEntry(
			Map<Integer, Map<String, Object>> bodyMap, 
			Map<String, String> allFields, 
			Map<String,String> dbFnumberMap,
			Map<String,String> dbSupplierMap, 
			Map<String,MoneyTypeInfo> moneyTypeInfoMap) throws Exception {
		for (Map.Entry<Integer, Map<String, Object>> entry : bodyMap.entrySet()) {
			Map<String, Object> rowMap = entry.getValue();
			String keySQL = "";
	    	String valueSQL = "";
	    	List<Object> paramList = new ArrayList<Object>();
	    	String parent = null;
	    	String cfpayway = null;
	    	String cfcosttypeid = null;
	    	for (Map.Entry<String, Object> subEntry : rowMap.entrySet()) {
	    		if("FID".equals(subEntry.getKey().toUpperCase())) {
	    			continue;
	    		}
	    		if("FPARENTID".equals(subEntry.getKey().toUpperCase())) {
	    			parent = (String)subEntry.getValue();
	    			continue;
	    		}
	    		if("CFPAYWAY".equals(subEntry.getKey().toUpperCase())) {
	    			cfpayway = (String)subEntry.getValue();
	    			continue;
	    		}
	    		if("CFCOSTTYPEID".equals(subEntry.getKey().toUpperCase())) {
	    			cfcosttypeid = (String)subEntry.getValue();
	    			continue;
	    		}
	    		keySQL += " ," + subEntry.getKey();
	    		valueSQL += " ,?";
	    		String type = allFields.get(subEntry.getKey());
	    		if(BLImportField.TYPE_DATE.equals(type)
	    				&& subEntry.getValue() instanceof Date) {
	    			paramList.add(DateUtil.toString((Date)subEntry.getValue(), "yyyy-MM-dd HH:mm:ss"));
	    		} else {
	    			if(dbSupplierMap != null && "CFRevObjectID".equals(subEntry.getKey())) {
	    				paramList.add(dbSupplierMap.get(subEntry.getValue()));
	    			} else {
	    				paramList.add(subEntry.getValue());
	    			}
	    		}
	    	}
	    	if (true) {
	    		keySQL += " ,CFPAYWAY,CFCOSTTYPEID,CFBeginEnd";
	    		valueSQL += " ,?,?,?";
	    		String key = cfpayway + "|" + cfcosttypeid;
	    		MoneyTypeInfo mi =  moneyTypeInfoMap.get(key);
	    		if(mi != null) {
	    			paramList.add(mi.getPayWay().getValue());
		    		paramList.add(mi.getCostType().getId().toString());
		    		paramList.add(mi.getBeforeOrAfter().getValue());
	    		} else {
	    			paramList.add(null);
		    		paramList.add(null);
		    		paramList.add(null);
	    		}
	    	}
	    	String fparentId = dbFnumberMap.get(parent);
	    	if(fparentId != null) {
				StringBuilder sql = new StringBuilder();
				sql.append(" /*dialect*/ ");
		    	sql.append(" insert into CT_BUS_TenantContractAssEntry(fid,FParentID" + keySQL + ") values(?,?" + valueSQL + ") ");
		    	paramList.add(0, fparentId);
		    	paramList.add(0, BOSUuid.create((new TenantContractAssEntryInfo()).getBOSType()).toString());
				FMIsqlFacadeFactory.getRemoteInstance().executeSql(sql.toString(), paramList.toArray());
	    	}
	    }
	}
	
	public static void impHead(String filePath) throws Exception {
		Map<String, Integer> headMap = new HashMap<String, Integer>();
		Map<Integer, String> headMap2 = new HashMap<Integer, String>();
		Map<Integer, Map<String, Object>> bodyMap = new HashMap<Integer, Map<String, Object>>();
		Map<String, String> allFields = BLImportField.getHeadFields();
		Map<String, String> mandatoryFields = BLImportField.getHeadMandatoryFields();
		baseVerify(filePath, 
				allFields,
				mandatoryFields,
				headMap,
				headMap2,
				bodyMap);
		// 更新
		for (Map.Entry<Integer, Map<String, Object>> entry : bodyMap.entrySet()) {
			Map<String, Object> rowMap = entry.getValue();
			List<Object> param = new ArrayList<Object>();
			StringBuilder sql = new StringBuilder();
	    	sql.append(" /*dialect*/ ");
	    	sql.append(" update ct_bus_tenantcontract set ");
	    	String fnumber = null;
	    	for (Map.Entry<String, Object> subEntry : rowMap.entrySet()) {
	    		if("FNUMBER".equals(subEntry.getKey().toUpperCase())) {
	    			fnumber = (String)subEntry.getValue();
	    			continue;
	    		}
	    		sql.append(" " + subEntry.getKey() + "=?, ");
	    		String type = allFields.get(subEntry.getKey());
	    		if(BLImportField.TYPE_DATE.equals(type)
	    				&& subEntry.getValue() instanceof Date) {
	    			param.add(DateUtil.toString((Date)subEntry.getValue(), "yyyy-MM-dd HH:mm:ss"));
	    		} else {
	    			if("CFInvType".equals(subEntry.getKey())) {  // 发票类型
	    				if(subEntry.getValue() != null 
	    						&& ((String)subEntry.getValue()).contains("增值税")) {
	    					param.add(1);
	    				} else {
	    					param.add(0);
	    				}
	    			} else if("CFIsXW".equals(subEntry.getKey())) {	// 是否小薇
	    				if(subEntry.getValue() != null 
	    						&& ((String)subEntry.getValue()).equals("是")) {
	    					param.add(1);
	    				} else {
	    					param.add(0);
	    				}
	    			} else {
	    				param.add(subEntry.getValue());
	    			}
	    		}
	    	}
	    	sql.append(" fnumber=? where fnumber=? and cfislast=1 ");
	    	param.add(fnumber);
	    	param.add(fnumber);
	    	System.out.println(sql.toString());
	    	FMIsqlFacadeFactory.getRemoteInstance().executeSql(sql.toString(), param.toArray());
		}
    }
	
	public static void impEntry(String filePath) throws Exception {
		Map<String, Integer> headMap = new HashMap<String, Integer>();
		Map<Integer, String> headMap2 = new HashMap<Integer, String>();
		Map<Integer, Map<String, Object>> bodyMap = new HashMap<Integer, Map<String, Object>>();
		Map<String, String> allFields = BLImportField.getEntryFields();
		Map<String, String> mandatoryFields = BLImportField.getEntryMandatoryFields();
		baseVerify(filePath, 
				allFields,
				mandatoryFields,
				headMap,
				headMap2,
				bodyMap);
		// 查询合同	FParentID 是fnumber
		List<String> contractNumberList = new ArrayList<String>();
		for (Map.Entry<Integer, Map<String, Object>> entry : bodyMap.entrySet()) {
			Map<String, Object> rowMap = entry.getValue();
			String contractNumber = (String)rowMap.get("FParentID");
			if(!contractNumberList.contains(contractNumber)) {
				contractNumberList.add(contractNumber);
			}
		}
		Map<String,String> dbFnumberMap = searchContractFromDb(contractNumberList);
		List<String> dbFnumberList = new ArrayList<String>();
		List<String> dbFidList = new ArrayList<String>();
		verifyDbContract(dbFnumberMap, dbFnumberList, dbFidList, contractNumberList);
		// 删除旧数据
		deleteOldData(dbFidList, "CT_BUS_TenantContractEntry");
		// 新增新数据
		insertNewData4Entry(bodyMap, allFields, dbFnumberMap);
    }
	
	public static void impAssEntry(String filePath) throws Exception {
		Map<String, Integer> headMap = new HashMap<String, Integer>();
		Map<Integer, String> headMap2 = new HashMap<Integer, String>();
		Map<Integer, Map<String, Object>> bodyMap = new HashMap<Integer, Map<String, Object>>();
		Map<String, String> allFields = BLImportField.getAssEntryFields();
		Map<String, String> mandatoryFields = BLImportField.getAssEntryMandatoryFields();
		baseVerify(filePath, 
				allFields,
				mandatoryFields,
				headMap,
				headMap2,
				bodyMap);
		// 查询合同	FParentID 是fnumber
		List<String> contractNumberList = new ArrayList<String>();
		List<String> supplierNameList = new ArrayList<String>();
		Map<String, String[]> feeTypeNameMap = new HashMap<String, String[]>();
		for (Map.Entry<Integer, Map<String, Object>> entry : bodyMap.entrySet()) {
			Map<String, Object> rowMap = entry.getValue();
			String contractNumber = (String)rowMap.get("FParentID");
			if(!contractNumberList.contains(contractNumber)) {
				contractNumberList.add(contractNumber);
			}
			String supplierName = (String)rowMap.get("CFRevObjectID");
			if(supplierName != null && !supplierNameList.contains(supplierName)) {
				supplierNameList.add(supplierName);
			}
			String feeTypeName = (String)rowMap.get("CFCostTypeID");
			String payWay = (String)rowMap.get("CFPayWay");
			String key = payWay + "|" + feeTypeName;
			if(!feeTypeNameMap.containsKey(key)) {
				feeTypeNameMap.put(key, new String[]{ payWay, feeTypeName });
			}
		}
		Map<String,String> dbFnumberMap = searchContractFromDb(contractNumberList);
		List<String> dbFnumberList = new ArrayList<String>();
		List<String> dbFidList = new ArrayList<String>();
		verifyDbContract(dbFnumberMap, dbFnumberList, dbFidList, contractNumberList);
		// 查询收付对象（供应商）
		Map<String,String> dbSupplierMap = searchSupplierFromDb(supplierNameList);
		List<String> dbFnameList4Supplier = new ArrayList<String>();
		List<String> dbFidList4Supplier = new ArrayList<String>();
		verifyDbSupplier(dbSupplierMap, dbFnameList4Supplier, dbFidList4Supplier, supplierNameList);
		// 查询费用类型
		Map<String, MoneyTypeInfo> moneyTypeInfoMap = new HashMap<String, MoneyTypeInfo>();
		for (Map.Entry<String, String[]> entry : feeTypeNameMap.entrySet()) {
			String key = entry.getKey();
			String[] value = entry.getValue();
			String payWay = value[0];
			String feeTypeName = value[1];
			MoneyTypeInfo mi = getCostType(feeTypeName, payWay);
			moneyTypeInfoMap.put(key, mi);
		}
		// 删除旧数据
		deleteOldData(dbFidList, "CT_BUS_TenantContractAssEntry");
		// 新增新数据
		insertNewData4AssEntry(bodyMap, allFields, dbFnumberMap, dbSupplierMap, moneyTypeInfoMap);
    }
	
	public static void impHead2(String filePath) throws Exception {
		Map<String, Integer> headMap = new HashMap<String, Integer>();
		Map<Integer, String> headMap2 = new HashMap<Integer, String>();
		Map<Integer, Map<String, Object>> bodyMap = new HashMap<Integer, Map<String, Object>>();
		Map<String, String> allFields = BLImportField.getHead2Fields();
		Map<String, String> mandatoryFields = BLImportField.getHead2MandatoryFields();
		baseVerify(filePath, 
				allFields,
				mandatoryFields,
				headMap,
				headMap2,
				bodyMap);
		// 更新
		for (Map.Entry<Integer, Map<String, Object>> entry : bodyMap.entrySet()) {
			Map<String, Object> rowMap = entry.getValue();
			List<Object> param = new ArrayList<Object>();
	    	String fnumber = null;
	    	for (Map.Entry<String, Object> subEntry : rowMap.entrySet()) {
	    		if("FNUMBER".equals(subEntry.getKey().toUpperCase())) {
	    			fnumber = (String)subEntry.getValue();
	    			continue;
	    		}
	    	}
	    	if(fnumber == null) {
	    		continue;
	    	}
	    	EntityViewInfo viewInfo = new EntityViewInfo();  
			viewInfo.setFilter(new FilterInfo());
	        viewInfo.getFilter().getFilterItems().add(
	        		new FilterItemInfo("number", fnumber, CompareType.EQUALS));
	        viewInfo.getFilter().getFilterItems().add(
	        		new FilterItemInfo("islast", 1, CompareType.EQUALS));
	        viewInfo.getSelector().add(new SelectorItemInfo("*"));
	        viewInfo.getSelector().add(new SelectorItemInfo("entrys.*"));
	        viewInfo.getSelector().add(new SelectorItemInfo("assEntrys.*"));
	        viewInfo.getSelector().add(new SelectorItemInfo("assEntrys.costType.*"));
	    	TenantContractCollection coll = TenantContractFactory.getRemoteInstance()
	    		.getTenantContractCollection(viewInfo);
	    	if(coll.size() == 0) {
	    		continue;
	    	}
	    	TenantContractInfo info = coll.get(0);
	    	setAmountSumAndTax(info);
	    	//
	    	if(true) {
	    		StringBuilder sql = new StringBuilder();
		    	sql.append(" /*dialect*/ ");
		    	sql.append(" update ct_bus_tenantcontract set CFTotalInterestNoTax=? ");
		    	sql.append(" where fid=? ");
		    	param = new ArrayList<Object>();
		    	param.add(info.getTotalInterestNoTax());
		    	param.add(info.getId().toString());
		    	System.out.println(sql.toString());
		    	FMIsqlFacadeFactory.getRemoteInstance().executeSql(sql.toString(), param.toArray());
	    	}
	    	// 
	    	for(int i = 0; i < info.getEntrys().size(); i ++) {
	    		TenantContractEntryInfo entryInfo = info.getEntrys().get(i);
	    		StringBuilder sql = new StringBuilder();
		    	sql.append(" /*dialect*/ ");
		    	sql.append(" update CT_BUS_TenantContractEntry set CFNoTaxInterest=?,CFTaxRateStr=? ");
		    	sql.append(" where fid=? ");
		    	param = new ArrayList<Object>();
		    	param.add(entryInfo.getNoTaxInterest());
		    	param.add(entryInfo.getTaxRateStr());
		    	param.add(entryInfo.getId().toString());
		    	System.out.println(sql.toString());
		    	FMIsqlFacadeFactory.getRemoteInstance().executeSql(sql.toString(), param.toArray());
	    	}
	    	// 
	    	for(int i = 0; i < info.getAssEntrys().size(); i ++) {
	    		TenantContractAssEntryInfo entryInfo = info.getAssEntrys().get(i);
	    		StringBuilder sql = new StringBuilder();
		    	sql.append(" /*dialect*/ ");
		    	sql.append(" update CT_BUS_TenantContractAssEntry set CFTaxRateStr=? ");
		    	sql.append(" where fid=? ");
		    	param = new ArrayList<Object>();
		    	param.add(entryInfo.getTaxRateStr());
		    	param.add(entryInfo.getId().toString());
		    	System.out.println(sql.toString());
		    	FMIsqlFacadeFactory.getRemoteInstance().executeSql(sql.toString(), param.toArray());
	    	}
		}
    }
	
	private static void setAmountSumAndTax(TenantContractInfo info)
	throws EASBizException, BOSException {
		int entryRow = info.getEntrys().size();
		int assEntryRow = info.getAssEntrys().size();

		//业务类型
		if(CheckValue.getValueIsNull(info.getTenBizType())&&!CheckValue.getValueIsNull(info.getSourceSys())){
			throw new EASBizException(new NumericExceptionSubItem("","合同业务编号为："+info.getNumber()+"的业务类型为空,请维护"));
		}
		BigDecimal appRent =new BigDecimal(0.0000);
		BigDecimal appInterest =new BigDecimal(0.0000);
		TaxRateInfo taxinfo = null;
		TaxRateInfo taxAssinfo = null;
		BigDecimal tax =new BigDecimal(0.0000);
		BigDecimal oneAddTax = BigDecimal.ZERO;
		BigDecimal noTaxInterest = BigDecimal.ZERO;
//		BigDecimal totalNoTaxInterest = BigDecimal.ZERO ;
		BigDecimal sumNoTaxInterest = BigDecimal.ZERO;

		Map <String, Object> map = new TreeMap<String, Object>();

		//根据业务类型和费用类型，给收付计划的税率赋值
		taxAssinfo = setAssEntryTax(info, assEntryRow, taxAssinfo,map);

		for (int i = 0; i < entryRow; i++) {
			CostTypeInfo costType ;
			Map <String, Object> rentMap = new HashMap<String, Object>();
			TaxRateCollection taxCollect;
			//遍历租金序列分录
			TenantContractEntryInfo rentInfo = info.getEntrys().get(i);
			//如果未收租金等于空
//			if(CheckValue.getValueIsNull(rentInfo.getNotRent())){
//				rentInfo.setNotRent(rentInfo.getAppRent());
//			}else{
				BigDecimal revRent = rentInfo.getRevRent()==null?BigDecimal.ZERO:rentInfo.getRevRent();
				BigDecimal tenNotRent = rentInfo.getAppRent().subtract(revRent);
				rentInfo.setNotRent(tenNotRent);
//			}

			//如果应收租金为空
			if(CheckValue.getValueIsNull(rentInfo.getAppRent())){
				throw new EASBizException(new NumericExceptionSubItem("","合同业务编号为："+info.getNumber()+"的租金序列第"+(i+1)+"行应收租金为空"));
			}
			//如果应收利息为空
			if(CheckValue.getValueIsNull(rentInfo.getAppInterest())){
				throw new EASBizException(new NumericExceptionSubItem("","合同业务编号为："+info.getNumber()+"的租金序列第"+(i+1)+"行应收利息为空"));
			}
			try {
				if(CheckValue.getValueIsNull(rentInfo.getTaxRateStr())){
					taxCollect = TaxRateFactory.getRemoteInstance().getTaxRateCollection("select *,taxRate.* where bizType = '"+info.getTenBizType().getId().toString()+"' and (costType.name = '租金' or costType.name = '罚息') and startUsing = 1");
					if(taxCollect.size()<=0){
						throw new EASBizException(new NumericExceptionSubItem("","找不到业务类型为:"+info.getTenBizType()+"，款项类型为:租金或罚息的税率"));
					}
					taxinfo = taxCollect.get(0);
					rentInfo.setTaxRateStr(taxinfo.getTax());
					// Richard-2023-Start
					if(RefFeeTypeUtil.isEnableRefFeeType(null)) {
						// 租金序列不需要处理
					}
					// Richard-2023-End
					tax = taxinfo.getTax().divide(new BigDecimal(100));
				}else{
					rentInfo.setTaxRateStr(rentInfo.getTaxRateStr());
					tax = rentInfo.getTaxRateStr().divide(new BigDecimal(100));
				}
			} catch (Exception e) {
				e.printStackTrace();
				throw new EASBizException(new NumericExceptionSubItem("","找不到业务类型为:"+info.getTenBizType()+"，款项类型为:租金或罚息的税率"));
			}
//			appRent = appRent.add(rentInfo.getAppRent());//累计租金总额
//			appInterest = appInterest.add(rentInfo.getAppInterest());//累计利息总额
//			sumNoTaxInterest = noTaxInterest.add(sumNoTaxInterest) ;//累计税后利息总额
//
//			//1+税率
//			oneAddTax = BigDecimal.ONE.add(tax);
//			//判断是否为最后一行租金序列
//			if(i==(entryRow-1)){
//				//表头税后利息总额
//				totalNoTaxInterest = appInterest.divide(oneAddTax,2,RoundingMode.HALF_EVEN);
//				//税后利息   =  税后利息总额- 累计税后分录利息总额
//				noTaxInterest =  totalNoTaxInterest.subtract(sumNoTaxInterest);
//				info.setTotalRent(appRent);//租金总额
//				info.setTotalInterest(appInterest);//利息总额
//				info.setTotalInterestNoTax(totalNoTaxInterest);//税后利息总额
//			}else{
//				//税后利息 = 应收利息/税率
//				noTaxInterest = rentInfo.getAppInterest().divide(oneAddTax,2,RoundingMode.HALF_EVEN);
//			}
//			rentInfo.setNoTaxInterest(noTaxInterest);

			//1+税率
			oneAddTax = BigDecimal.ONE.add(tax);
			//税后利息 = 应收利息/(1+税率)
			noTaxInterest = rentInfo.getAppInterest().divide(oneAddTax,2,RoundingMode.HALF_EVEN);
			sumNoTaxInterest = noTaxInterest.add(sumNoTaxInterest) ;
			//租金序列行 税后利息
			rentInfo.setNoTaxInterest(noTaxInterest);

			appRent = appRent.add(rentInfo.getAppRent());//累计租金总额
			appInterest = appInterest.add(rentInfo.getAppInterest());//累计利息总额
			
			try {
				costType = CostTypeFactory.getRemoteInstance().getCostTypeInfo("where name ='租金'");
			} catch (Exception e) {
				throw new EASBizException(new NumericExceptionSubItem("","找不到叫租金的款项类型"));
			}
			rentMap.put("计划日期", rentInfo.getAppDate());//应收日期
			rentMap.put("款项类型", costType);
			rentMap.put("金额", rentInfo.getAppRent());//应收租金
			rentMap.put("期次", rentInfo.getIssue());//期次
			rentMap.put("收付", "0");//收付方向  ：收
			if(CheckValue.getValueIsNull(rentInfo.getAppDate())){
				throw new EASBizException(new NumericExceptionSubItem("","租金序列第"+(i+1)+"行，应收日期为空"));
			}
			map.put(rentInfo.getAppDate().toString()+0, rentMap);
		}

		System.out.println(map);

//		if(info.getCashEntry().size()>0){
//			info.getCashEntry().clear();
//		}
//		for (Entry<String, Object> entry : map.entrySet()) {
//			TenantContractCashEntryInfo CashEntryInfo = new TenantContractCashEntryInfo();
//			CashEntryInfo.setId(BOSUuid.create(CashEntryInfo.getBOSType()));
//			Map<String, Object> map2 =  (Map<String, Object>) entry.getValue();
//			BigDecimal amount =BigDecimal.ZERO;
//			if(beforeOrAfterEnum.before.equals(map2.get("期次"))){
//				cashOrderByIssue(info, CashEntryInfo, map2, amount);
//			}
//		}
//		for (Entry<String, Object> entry : map.entrySet()) {
//			TenantContractCashEntryInfo CashEntryInfo = new TenantContractCashEntryInfo();
//			CashEntryInfo.setId(BOSUuid.create(CashEntryInfo.getBOSType()));
//			Map<String, Object> map2 =  (Map<String, Object>) entry.getValue();
//			BigDecimal amount =BigDecimal.ZERO;
//			if(!(beforeOrAfterEnum.before.equals(map2.get("期次"))||beforeOrAfterEnum.after.equals(map2.get("期次")))){
//				cashOrderByIssue(info, CashEntryInfo, map2, amount);
//			}
//		}
//		for (Entry<String, Object> entry : map.entrySet()) {
//			TenantContractCashEntryInfo CashEntryInfo = new TenantContractCashEntryInfo();
//			CashEntryInfo.setId(BOSUuid.create(CashEntryInfo.getBOSType()));
//			Map<String, Object> map2 =  (Map<String, Object>) entry.getValue();
//			BigDecimal amount =BigDecimal.ZERO;
//			if(beforeOrAfterEnum.after.equals(map2.get("期次"))){
//				cashOrderByIssue(info, CashEntryInfo, map2, amount);
//			}
//		}
		//保证金返还，以返回保证金扣减现金流表中的租金，从后向前
		//找到返还的保证金
		//除返还保证金，从后向前循环
//		BigDecimal sumAmount = BigDecimal.ZERO;
//		BigDecimal balance = BigDecimal.ZERO;
//		Set<TenantContractCashEntryInfo> set = new HashSet<TenantContractCashEntryInfo>();
//		for (int j = 0; j < info.getCashEntry().size(); j++) {
//			TenantContractCashEntryInfo cashEntryInfo = info.getCashEntry().get(info.getCashEntry().size()-1);
//			BigDecimal lastAmount = cashEntryInfo.getAmount(); 
//			if(lastAmount.compareTo(BigDecimal.ZERO)==-1){
//				sumAmount =sumAmount.add(info.getCashEntry().get(info.getCashEntry().size()-(j+2)).getAmount());
//				balance = lastAmount.add(sumAmount);
//				if(balance.compareTo(BigDecimal.ZERO)!=1){
//					//set.add(cashEntryInfo);
//					set.add(info.getCashEntry().get(info.getCashEntry().size()-(j+2)));
//				}else{
//					info.getCashEntry().get(info.getCashEntry().size()-(j+2)).setAmount(balance);
//					set.add(cashEntryInfo);
//					break;
//					//int i = 1/0;
//				}
//			}
//		}
//		for (TenantContractCashEntryInfo cashEntryInfo : set) {
//			info.getCashEntry().remove(cashEntryInfo);
//		}
		info.setTotalRent(appRent);//租金总额合计
		info.setTotalInterest(appInterest);//利息总额合计
		info.setTotalInterestNoTax(sumNoTaxInterest);//税后利息合计
		
//		//设备款
//		BigDecimal euipment = info.getEuipment() == null ? BigDecimal.ZERO :info.getEuipment();
//		//首付款
//		BigDecimal initialPayment = info.getInitialPayment() == null ? BigDecimal.ZERO :info.getInitialPayment();
//		//租金总额=设备款-首付款+利息总额
//		BigDecimal total = euipment.subtract(initialPayment).add(appInterest);
//		BigDecimal dif = total.subtract(appRent).setScale(2,BigDecimal.ROUND_HALF_EVEN);
//		String cuId = "";
//		if(info.getCU()!=null){	
//			cuId = info.getCU().getId() == null?"":info.getCU().getId().toString();
//		}
//		if(dif.compareTo(BigDecimal.ZERO)!=0&&!cuId.equals("IBUAAAAACHrM567U")){
//			throw new EASBizException(new NumericExceptionSubItem("","租金总额=设备款-首付款+利息总额,差额为:"+dif.setScale(2,BigDecimal.ROUND_HALF_EVEN)));
//		}
	}
	
	private static TaxRateInfo setAssEntryTax(TenantContractInfo info,
			int assEntryRow, TaxRateInfo taxAssinfo, Map<String, Object> map) throws EASBizException ,BOSException{
		TaxRateCollection taxCollectAss;
		for (int i = 0; i < assEntryRow; i++) {

			String costType;
			Map <String, Object> assMap = new HashMap<String, Object>();
			TenantContractAssEntryInfo entryInfo = info.getAssEntrys().get(i);
			//如果未核销金额为空，未核销金额等于应收金额
//			if(CheckValue.getValueIsNull(entryInfo.getNotCancelAmount())){
//				entryInfo.setNotCancelAmount(entryInfo.getTaxAmount());
//			}else{
				BigDecimal cancelAmount = entryInfo.getCancelAmount()==null?BigDecimal.ZERO:entryInfo.getCancelAmount();
				BigDecimal assNotCancelAmount = entryInfo.getTaxAmount().subtract(cancelAmount);
				entryInfo.setNotCancelAmount(assNotCancelAmount);
//			}

			if(CheckValue.getValueIsNull(entryInfo.getCostType())){
				throw new EASBizException(new NumericExceptionSubItem("","合同业务编号为："+info.getNumber()+",基础资产第"+(i+1)+"行款项类型为空"));
			}
			costType = entryInfo.getCostType().getId().toString();
			try {
				if(CheckValue.getValueIsNull(entryInfo.getTaxRateStr())){
					taxCollectAss = TaxRateFactory.getRemoteInstance().getTaxRateCollection("where bizType = '"+info.getTenBizType().getId().toString()+"' and costType = '"+costType+"' and startUsing = 1");
					if(taxCollectAss.size()<=0){
						entryInfo.setTaxRateStr(null);
					}else{
						taxAssinfo = taxCollectAss.get(0);
						entryInfo.setTaxRateStr(taxAssinfo.getTax());
						// Richard-2023-Start
						if(RefFeeTypeUtil.isEnableRefFeeType(null)) {
							CostTypeInfo ctInfo = RefFeeTypeUtil.getCostTypeInfoById(null, costType);
							if(RefFeeTypeUtil.feeTypeNameNeedChangeRate().contains(ctInfo.getName())
									&& info.getRefFeeType() != null) {
								BigDecimal refRate = RefFeeTypeUtil.getRateByFeeTypeName(null, info.getRefFeeType());
								entryInfo.setTaxRateStr(refRate);
							}
						}
						// Richard-2023-End
					}
				}else{
					entryInfo.setTaxRateStr(entryInfo.getTaxRateStr());
				}
			} catch (Exception e) {
				e.printStackTrace();
				throw new EASBizException(new NumericExceptionSubItem("","找不到业务类型为:"+info.getTenBizType()+"，款项类型为:"+entryInfo.getCostType().getName()+"的税率"));
			}

			String number = entryInfo.getCostType().getNumber();
			if(number.equals("KXLX_2")||number.equals("KXLX_3")||number.equals("KXLX_4")||number.equals("KXLX_9")||number.equals("KXLX_11")){
			if(entryInfo.getPayWay().equals(RevDirectionEnum.PAYMENT)||entryInfo.getPayWay().equals(RevDirectionEnum.PAYMENT_deduction)){
				assMap.put("收付", "1");//收付方向 ：付
			}else{
				assMap.put("收付", "0");//收付方向： 收
			}
			//如果是小微C合同。计划日期=计划日期(小微字段实体添加字段，需要重新查询)
			TenantContractInfo ainfo = null;
			if(info.getId()!=null){
				ainfo = TenantContractFactory.getRemoteInstance().getTenantContractInfo(new ObjectUuidPK(info.getId()));
			}else{
				ainfo = info ;
			}
			if(ainfo.isIsXW()){
				assMap.put("计划日期", entryInfo.getPlanDate());
			}else {
				//收入分布现金流 为前期或者空
				if(beforeOrAfterEnum.before.equals(entryInfo.getBeginEnd())||CheckValue.getValueIsNull(entryInfo.getBeginEnd())){
					assMap.put("计划日期", info.getStartDate());//手工合同  计划日期为起租日  
				}else{
					assMap.put("计划日期", entryInfo.getPlanDate());//非手工合同
				}
			}
			//收入分布现金流为空  && 计划日期等于起租日
			if(CheckValue.getValueIsNull(entryInfo.getBeginEnd())&&entryInfo.getPlanDate().equals(info.getStartDate())){
				assMap.put("期次", beforeOrAfterEnum.before);//期次 为起租日
			}else{
				assMap.put("期次", entryInfo.getBeginEnd());//期次
			}
			assMap.put("款项类型", entryInfo.getCostType());//款项类型
			assMap.put("金额", entryInfo.getTaxAmount());//金额
			if(CheckValue.getValueIsNull(entryInfo.getPlanDate())){	
				throw new EASBizException(new NumericExceptionSubItem("","基础资产第"+(i+1)+"行，计划日期为空"));
			}
			map.put(entryInfo.getPlanDate().toString()+"abc"+i, assMap);
			}
		}
		return taxAssinfo;
	}
	
	private static void cashOrderByIssue(TenantContractInfo info,
			TenantContractCashEntryInfo CashEntryInfo,
			Map<String, Object> map2, BigDecimal amount) {
		Date planDate = (Date) map2.get("计划日期");
		CostTypeInfo costType = (CostTypeInfo) map2.get("款项类型");
		String issue = (String) map2.get("期次").toString();
		String payWay = (String) map2.get("收付");
		if("1".equals(payWay)){
			amount = (BigDecimal) map2.get("金额");
			amount = amount.multiply(new BigDecimal(-1));
		}else if("0".equals(payWay)){
			amount = (BigDecimal) map2.get("金额");
		}
		CashEntryInfo.setPlanDate(planDate);
		CashEntryInfo.setCostType(costType);
		CashEntryInfo.setAmount(amount);
		CashEntryInfo.setIssue(issue);
		info.getCashEntry().add(CashEntryInfo);
	}
	
	private static MoneyTypeInfo getCostType(String number,String payWayStr)throws BaseDataNoFoundException, Exception {
		MoneyTypeCollection mc = MoneyTypeFactory.getRemoteInstance().getMoneyTypeCollection("select *,costType.* where number='" + number+ "' and payWayStr='" + payWayStr + "'");
		if (mc.size() == 0) {
			return null;
		} else if (mc.get(0).getCostType() == null) {
			throw new BaseDataNoFoundException("费用类型对照未维护" + number+ payWayStr + "所对应的EAS费用类型");
		} else if (mc.get(0).getBeforeOrAfter() == null) {
			throw new BaseDataNoFoundException("费用类型对照未维护" + number+ payWayStr + "所对应的EAS收入分布现金流");
		} else if (mc.get(0).getPayWay() == null) {
			throw new BaseDataNoFoundException("费用类型对照未维护" + number+ payWayStr + "所对应的EAS收付方向");
		}else {
			return mc.get(0);
		}
	}
}
