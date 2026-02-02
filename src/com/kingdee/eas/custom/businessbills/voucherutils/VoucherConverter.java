package com.kingdee.eas.custom.businessbills.voucherutils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/**
 * 凭证数据转换工具类
 * 1、将List<List<String>>表示的凭证二维数据转换为Map<String, Object>表示的凭证对象数据；
 * 2、将Map<String, Object>表示的凭证对象数据转换为List<List<String>>表示的凭证二维数据。
 * @author zhuliang_li
 * @version 2022-03-22
 */
public class VoucherConverter {
	//凭证头字段
	public static final String COL_CompanyNumber = "companyNumber";
	public static final String COL_VoucherNumber = "voucherNumber";
	public static final String COL_PeriodYear = "periodYear";
	public static final String COL_PeriodNumber = "periodNumber";
	public static final String COL_BookedDate = "bookedDate";
	public static final String COL_BizDate = "bizDate";
	public static final String COL_VoucherType = "voucherType";
	public static final String COL_BizStatus = "bizStatus";
	public static final String COL_Description = "description";
	public static final String COL_VoucherAbstract = "voucherAbstract";
	public static final String COL_Attaches = "attaches";
	public static final String COL_IsCheck = "isCheck";
	public static final String COL_Creator = "creator";
	public static final String COL_Auditor = "auditor";
	public static final String COL_Poster = "poster";
	public static final String COL_Cashier = "cashier";
	public static final String COL_ImportKey = "importKey";
	public static final String COL_SourceSys = "sourceSys";
	public static final String COL_SourceType = "sourceType";
	public static final String COL_SourceBillId = "sourceBillId";
	//分录字段
	public static final String COL_EntrySeq = "entrySeq";
	public static final String COL_ProfitCenterNumber = "profitCenterNumber";
	public static final String COL_AccountNumber = "accountNumber";
	public static final String COL_CurrencyNumber = "currencyNumber";
	public static final String COL_EntryDC = "entryDC";
	public static final String COL_Measurement = "measurement";
	public static final String COL_Cussent = "cussent";
	public static final String COL_CustomerNumber = "customerNumber";
	
	public static final String COL_LocalRate = "localRate";
	public static final String COL_OriginalAmount = "originalAmount";
	public static final String COL_DebitAmount = "debitAmount";
	public static final String COL_CreditAmount = "creditAmount";
	public static final String COL_Qty = "qty";
	public static final String COL_Price = "price";
	//辅助账字段
	public static final String COL_AsstSeq = "asstSeq";
	public static final String COL_AssistAbstract = "assistAbstract";
	public static final String COL_AssistBizDate = "assistBizDate";
	public static final String COL_AssistEndDate = "assistEndDate";
	public static final String COL_SettlementType = "settlementType";
	public static final String COL_SettlementNumber = "settlementNumber";
	public static final String COL_BizNumber = "bizNumber";
	public static final String COL_TicketNumber = "ticketNumber";
	public static final String COL_InvoiceNumber = "invoiceNumber";
	
	public static final String COL_AsstActType = "asstActType";
	public static final String COL_AsstActNumber = "asstActNumber";
	public static final String COL_AsstActName = "asstActName";
	
	//现金流量字段
	public static final String COL_ItemFlag = "itemFlag";
	public static final String COL_OppAccountSeq = "oppAccountSeq";
	public static final String COL_OppAsstSeq = "oppAsstSeq";
	public static final String COL_PrimaryItem = "primaryItem";
	public static final String COL_PrimaryCoef = "primaryCoef";
	public static final String COL_SupplyItem = "supplyItem";
	public static final String COL_SupplyCoef = "supplyCoef";
	public static final String COL_FullInfoItem = "fullInfoItem";
	public static final String COL_Type = "type";
	public static final String COL_CashflowAmountOriginal = "cashflowAmountOriginal";
	public static final String COL_CashflowAmountLocal = "cashflowAmountLocal";
	public static final String COL_CashflowAmountRpt = "cashflowAmountRpt";
	
	//列索引
	private Map<String, Integer> cols = null;
	//有值计数器
	private Map<String, Integer> colCounters = null;
	
	/**
	 * 将List<List<String>>表示的凭证二维数据转换为Map<String, Object>表示的凭证对象数据
	 * @param rows 凭证二维数据
	 * @param isColumnAlias 是否有别名行
	 * @param isVoucherTypeIdField 凭证类型是否为标识字段
	 * @param isBizStatusIdField 凭证状态是否为标识字段
	 * @return 凭证对象数据
	 */
	public synchronized List<Map<String, Object>> toVouchers(List<List<String>> rows,
			boolean isColumnAlias, boolean isVoucherTypeIdField, boolean isBizStatusIdField) {
		List<Map<String, Object>> vouchers = new LinkedList<Map<String, Object>>();
		if(rows == null || isColumnAlias && rows.size() <= 2 || !isColumnAlias && rows.size() <= 1) {
			return vouchers;
		}
		
		cols = new HashMap<String, Integer>();
		List<String> head = rows.get(0);
		for(int i = 0; i < head.size(); i++) {
			String col = head.get(i);
			if(col != null) {
				col = col.trim();
				if(col.length() > 0) {
					cols.put(col, i);
				}
			}
		}
		
		int beginIndex = 1;
		if(isColumnAlias) {
			beginIndex = 2;
		}
		Map<String, String> keyErrors = new HashMap<String, String>();
		Map<String, Object> voucher = null;
		Map<String, Object> entry = null;
		String preVoucherKey = null;
		String preEntrySeq = null;
		List<List<String>> cashflows = new ArrayList<List<String>>();
		for (int rowIndex = beginIndex, count = rows.size(); rowIndex < count; rowIndex++) {
			List<String> row = rows.get(rowIndex);
			String companyNumber = getValue(row, COL_CompanyNumber);
			String periodYear = getValue(row, COL_PeriodYear);
			String periodNumber = getValue(row, COL_PeriodNumber);
			String voucherNumber = getValue(row, COL_VoucherNumber);
			String voucherType = getValue(row, COL_VoucherType);
			String bizStatus = getValue(row, COL_BizStatus);
			String voucherKey = companyNumber + periodYear + periodNumber + voucherNumber;
			if(isVoucherTypeIdField) {
				voucherKey += voucherType;
			}
			if(isBizStatusIdField) {
				voucherKey += bizStatus;
			}
			
			if(keyErrors.containsKey(voucherKey)) {
				continue;
			}
			
			//现金流量记录行
			String itemFlag = getValue(row, COL_ItemFlag);
			if(!(itemFlag == null || itemFlag.length() == 0 || itemFlag.equals("0"))) {
				if(voucherKey.equals(preVoucherKey)) {
					cashflows.add(row);
				}
				continue;
			}
			
			//开始一个新凭证
			if(!voucherKey.equals(preVoucherKey)) {
				//保存前一个
				if(voucher != null && !keyErrors.containsKey(preVoucherKey)) {
					if(cashflows.size() > 0) {
						voucher.put("cashflows", buildCashflows(cashflows));
					}
					vouchers.add(voucher);
				}
				
				entry = null;
				preVoucherKey = null;
				preEntrySeq = null;
				cashflows.clear();
				
				//构建凭证头
				voucher = buildVoucher(row);
				if(voucher == null) {
					keyErrors.put(voucherKey, "HeaderError");
					continue;
				}				
				preVoucherKey = voucherKey;
			}
			
			String entrySeq = getValue(row, COL_EntrySeq);
			if(!entrySeq.equals(preEntrySeq)) {
				preEntrySeq = null;
				//构建凭证分录
				entry = buildEntry(row);
				if(entry == null) {
					keyErrors.put(voucherKey, "EntryError");
					continue;
				}
				((List) voucher.get("entries")).add(entry);
				preEntrySeq = entrySeq;
			}
			
			//构建凭证辅助账
			Map<String, Object> record = buildRecord(row);
			if(record != null) {
				((List) entry.get("records")).add(record);
			}
		}
		
		//最后一个
		if(voucher != null && !keyErrors.containsKey(preVoucherKey)) {
			if(cashflows.size() > 0) {
				voucher.put("cashflows", buildCashflows(cashflows));
			}
			vouchers.add(voucher);
		}
		
		return vouchers;
	}
	
	protected Map<String, Object> buildVoucher(List<String> row) {
		Map<String, Object> voucher = new HashMap<String, Object>();
		voucher.put("entries", new ArrayList<Map<String, Object>>());
		
		setValue(voucher, COL_CompanyNumber, getValue(row, COL_CompanyNumber));
		setValue(voucher, COL_VoucherNumber, getValue(row, COL_VoucherNumber));
		setValue(voucher, COL_PeriodYear, getValue(row, COL_PeriodYear));
		setValue(voucher, COL_PeriodNumber, getValue(row, COL_PeriodNumber));
		
		setValue(voucher, COL_BookedDate, getValue(row, COL_BookedDate));
		setValue(voucher, COL_BizDate, getValue(row, COL_BizDate));
		setValue(voucher, COL_VoucherType, getValue(row, COL_VoucherType));
		setValue(voucher, COL_BizStatus, getValue(row, COL_BizStatus));
		
		setValue(voucher, COL_Description, getValue(row, COL_Description));
		setValue(voucher, COL_VoucherAbstract, getValue(row, COL_VoucherAbstract));
		setValue(voucher, COL_Attaches, getValue(row, COL_Attaches));
		setValue(voucher, COL_IsCheck, getValue(row, COL_IsCheck));
		
		setValue(voucher, COL_Creator, getValue(row, COL_Creator));
		setValue(voucher, COL_Auditor, getValue(row, COL_Auditor));
		setValue(voucher, COL_Poster, getValue(row, COL_Poster));
		setValue(voucher, COL_Cashier, getValue(row, COL_Cashier));
		
		setValue(voucher, COL_ImportKey, getValue(row, COL_ImportKey));
		setValue(voucher, COL_SourceSys, getValue(row, COL_SourceSys));
		setValue(voucher, COL_SourceType, getValue(row, COL_SourceType));
		setValue(voucher, COL_SourceBillId, getValue(row, COL_SourceBillId));
		
		return voucher;
	}
	
	protected Map<String, Object> buildEntry(List<String> row) {
		Map<String, Object> entry = new HashMap<String, Object>();
		entry.put("records", new ArrayList<Map<String, Object>>());
		
		String entrySeq = getValue(row, COL_EntrySeq);
		if(entrySeq.length() == 0) {
			return null;
		}
		setValue(entry, COL_EntrySeq, entrySeq);
		setValue(entry, COL_VoucherAbstract, getValue(row, COL_VoucherAbstract));
		setValue(entry, COL_ProfitCenterNumber, getValue(row, COL_ProfitCenterNumber));
		setValue(entry, COL_AccountNumber, getValue(row, COL_AccountNumber));
		setValue(entry, COL_CurrencyNumber, getValue(row, COL_CurrencyNumber));
		setValue(entry, COL_EntryDC, getValue(row, COL_EntryDC));
		setValue(entry, COL_Measurement, getValue(row, COL_Measurement));
		setValue(entry, COL_Cussent, getValue(row, COL_Cussent));
		setValue(entry, COL_CustomerNumber, getValue(row, COL_CustomerNumber));
		
		setValue(entry, COL_LocalRate, getValue(row, COL_LocalRate));
		setValue(entry, COL_OriginalAmount, getValue(row, COL_OriginalAmount));
		setValue(entry, COL_DebitAmount, getValue(row, COL_DebitAmount));
		setValue(entry, COL_CreditAmount, getValue(row, COL_CreditAmount));
		setValue(entry, COL_Qty, getValue(row, COL_Qty));
		setValue(entry, COL_Price, getValue(row, COL_Price));
		
		return entry;
	}
	
	protected Map<String, Object> buildRecord(List<String> row) {
		Map<String, Object> record = new HashMap<String, Object>();
		
		String asstSeq = getValue(row, COL_AsstSeq);
		if(asstSeq.length() == 0) {
			return null;
		}
		setValue(record, COL_AsstSeq, asstSeq);
		setValue(record, COL_AssistAbstract, getValue(row, COL_AssistAbstract));
		setValue(record, COL_AssistBizDate, getValue(row, COL_AssistBizDate));
		setValue(record, COL_AssistEndDate, getValue(row, COL_AssistEndDate));
		
		setValue(record, COL_SettlementType, getValue(row, COL_SettlementType));
		setValue(record, COL_SettlementNumber, getValue(row, COL_SettlementNumber));
		setValue(record, COL_BizNumber, getValue(row, COL_BizNumber));
		setValue(record, COL_TicketNumber, getValue(row, COL_TicketNumber));
		setValue(record, COL_InvoiceNumber, getValue(row, COL_InvoiceNumber));
		
		setValue(record, COL_Measurement, getValue(row, COL_Measurement));
		setValue(record, COL_OriginalAmount, getValue(row, COL_OriginalAmount));
		setValue(record, COL_DebitAmount, getValue(row, COL_DebitAmount));
		setValue(record, COL_CreditAmount, getValue(row, COL_CreditAmount));
		setValue(record, COL_Qty, getValue(row, COL_Qty));
		setValue(record, COL_Price, getValue(row, COL_Price));
		
		for(int i = 1; i <= 8; i++) {
			setValue(record, COL_AsstActType+i, getValue(row, COL_AsstActType+i));
			setValue(record, COL_AsstActNumber+i, getValue(row, COL_AsstActNumber+i));
			setValue(record, COL_AsstActName+i, getValue(row, COL_AsstActName+i));
		}
		
		return record;
	}
	
	protected List<Map<String, Object>> buildCashflows(List<List<String>> rows) {
		List<Map<String, Object>> cashflows = new ArrayList<Map<String, Object>>(rows.size());
		
		for(List<String> row : rows) {
			Map<String, Object> cashflow = new HashMap<String, Object>();
			setValue(cashflow, COL_EntrySeq, getValue(row, COL_EntrySeq));
			setValue(cashflow, COL_ItemFlag, getValue(row, COL_ItemFlag));
			setValue(cashflow, COL_OppAccountSeq, getValue(row, COL_OppAccountSeq));
			setValue(cashflow, COL_OppAsstSeq, getValue(row, COL_OppAsstSeq));
			setValue(cashflow, COL_PrimaryItem, getValue(row, COL_PrimaryItem));
			setValue(cashflow, COL_PrimaryCoef, getValue(row, COL_PrimaryCoef));
			setValue(cashflow, COL_SupplyItem, getValue(row, COL_SupplyItem));
			setValue(cashflow, COL_SupplyCoef, getValue(row, COL_SupplyCoef));
			setValue(cashflow, COL_FullInfoItem, getValue(row, COL_FullInfoItem));
			setValue(cashflow, COL_Type, getValue(row, COL_Type));
			setValue(cashflow, COL_CashflowAmountOriginal, getValue(row, COL_CashflowAmountOriginal));
			setValue(cashflow, COL_CashflowAmountLocal, getValue(row, COL_CashflowAmountLocal));
			setValue(cashflow, COL_CashflowAmountRpt, getValue(row, COL_CashflowAmountRpt));
			
			for(int i = 1; i <= 8; i++) {
				setValue(cashflow, COL_AsstActType+i, getValue(row, COL_AsstActType+i));
				setValue(cashflow, COL_AsstActNumber+i, getValue(row, COL_AsstActNumber+i));
				setValue(cashflow, COL_AsstActName+i, getValue(row, COL_AsstActName+i));
			}
			
			cashflows.add(cashflow);
		}
		
		return cashflows;
	}
	
	protected String getValue(List<String> row, String col) {
		if(!cols.containsKey(col)) {
			return "";
		}
		int colIndex = cols.get(col);
		if(colIndex >= 0 && colIndex < row.size()) {
			String value = row.get(colIndex);
			if(value != null) {
				return value.trim();
			}
		}
		
		return "";
	}
	
	protected void setValue(Map<String, Object> map, String col, String value) {
		if(value.length() > 0) {
			map.put(col, value);
		}
	}
	
	//******************************************************************************************************************
	/**
	 * 将Map<String, Object>表示的凭证对象数据转换为List<List<String>>表示的凭证二维数据
	 * @param vouchers 凭证对象数据
	 * @return 凭证二维数据
	 */
	public synchronized List<List<String>> toRows(List<Map<String, Object>> vouchers) {
		List<List<String>> rows = new LinkedList<List<String>>();
		List<String> head = buildColumn();
		rows.add(head);
		if(vouchers == null || vouchers.size() == 0) {
			return rows;
		}
		
		cols = new HashMap<String, Integer>();
		List<String> empty = new ArrayList<String>(head.size());
		colCounters = new HashMap<String, Integer>();
		for(int i = 0; i < head.size(); i++) {
			String col = head.get(i);
			cols.put(col, i);
			empty.add("");
			colCounters.put(col, 0);
		}
		
		for(Map<String, Object> voucher : vouchers) {
			List<String> vRow = new ArrayList<String>(head.size());
			vRow.addAll(empty);
			setValue(vRow, COL_CompanyNumber, (String) voucher.get(COL_CompanyNumber));
			setValue(vRow, COL_VoucherNumber, (String) voucher.get(COL_VoucherNumber));
			setValue(vRow, COL_PeriodYear, (String) voucher.get(COL_PeriodYear));
			setValue(vRow, COL_PeriodNumber, (String) voucher.get(COL_PeriodNumber));
			setValue(vRow, COL_VoucherType, (String) voucher.get(COL_VoucherType));
			setValue(vRow, COL_BizStatus, (String) voucher.get(COL_BizStatus));
			setValue(vRow, COL_Creator, (String) voucher.get(COL_Creator));
			
			List<Map<String, Object>> entries = (List<Map<String, Object>>) voucher.get("entries");
			if(entries != null && entries.size() > 0) {
				for(int ei = 0; ei < entries.size(); ei++) {
					Map<String, Object> entry = entries.get(ei);
					List<String> eRow = new ArrayList<String>(head.size());
					eRow.addAll(vRow);
					setValue(eRow, COL_EntrySeq, (String) entry.get(COL_EntrySeq));
					
					List<Map<String, Object>> records = (List<Map<String, Object>>) entry.get("records");
					if(records != null && records.size() > 0) {
						for(int ri = 0; ri < records.size(); ri++) {
							Map<String, Object> record = records.get(ri);
							List<String> rRow = new ArrayList<String>(head.size());
							rRow.addAll(eRow);
							//第一行分录需要完整的凭证信息
							if(ei == 0 && ri == 0) {
								buildVoucher(rRow, voucher);
							}
							//第一行辅助账行需要完整的分录信息
							if(ri == 0) {
								buildEntry(rRow, entry);
							}
							buildRecord(rRow, record);
							rows.add(rRow);
						}
					}
					else {
						//第一行分录需要完整的凭证信息
						if(ei == 0) {
							buildVoucher(eRow, voucher);
						}
						//没有辅助账
						buildEntry(eRow, entry);
						rows.add(eRow);
					}
				}
				
				//现金流量
				List<Map<String, Object>> cashflows = (List<Map<String, Object>>) voucher.get("cashflows");
				if(cashflows != null && cashflows.size() > 0) {
					for(Map<String, Object> cashflow : cashflows) {
						List<String> cRow = new ArrayList<String>(head.size());
						cRow.addAll(vRow);
						buildCashflow(cRow, cashflow);
						rows.add(cRow);
					}
				}
			}
			else {
				//没有分录
				buildVoucher(vRow, voucher);
				rows.add(vRow);
			}
		}
		
		//清除空列：这里可能有点耗性能
		for(int i = head.size()-1; i >= 0; i--) {
			String col = head.get(i);
			if(colCounters.get(col) == 0) {
				int index = cols.get(col);
				for(List<String> row : rows) {
					row.remove(index);
				}
			}
		}
		
		return rows;
	}
	
	protected List<String> buildColumn() {
		List<String> cols = new ArrayList<String>();
		cols.add(COL_CompanyNumber);
		cols.add(COL_VoucherNumber);
		cols.add(COL_PeriodYear);
		cols.add(COL_PeriodNumber);
		cols.add(COL_BookedDate);
		cols.add(COL_BizDate);
		cols.add(COL_VoucherType);
		cols.add(COL_BizStatus);
		cols.add(COL_Description);
		cols.add(COL_VoucherAbstract);
		cols.add(COL_Attaches);
		cols.add(COL_IsCheck);
		cols.add(COL_Creator);
		cols.add(COL_Auditor);
		cols.add(COL_Poster);
		cols.add(COL_Cashier);
		cols.add(COL_ImportKey);
		cols.add(COL_SourceSys);
		cols.add(COL_SourceType);
		cols.add(COL_SourceBillId);
		
		cols.add(COL_EntrySeq);
		cols.add(COL_ProfitCenterNumber);
		cols.add(COL_AccountNumber);
		cols.add(COL_CurrencyNumber);
		cols.add(COL_EntryDC);
		cols.add(COL_Measurement);
		cols.add(COL_Cussent);
		cols.add(COL_CustomerNumber);
		cols.add(COL_LocalRate);
		cols.add(COL_OriginalAmount);
		cols.add(COL_DebitAmount);
		cols.add(COL_CreditAmount);
		cols.add(COL_Qty);
		cols.add(COL_Price);
		
		cols.add(COL_AsstSeq);
		cols.add(COL_AssistAbstract);
		cols.add(COL_AssistBizDate);
		cols.add(COL_AssistEndDate);
		cols.add(COL_SettlementType);
		cols.add(COL_SettlementNumber);
		cols.add(COL_BizNumber);
		cols.add(COL_TicketNumber);
		cols.add(COL_InvoiceNumber);
		
		for(int i = 1; i <= 8; i++) {
			cols.add(COL_AsstActType+i);
			cols.add(COL_AsstActNumber+i);
			cols.add(COL_AsstActName+i);
		}
		
		cols.add(COL_ItemFlag);
		cols.add(COL_OppAccountSeq);
		cols.add(COL_OppAsstSeq);
		cols.add(COL_PrimaryItem);
		cols.add(COL_PrimaryCoef);
		cols.add(COL_SupplyItem);
		cols.add(COL_SupplyCoef);
		cols.add(COL_FullInfoItem);
		cols.add(COL_Type);
		cols.add(COL_CashflowAmountOriginal);
		cols.add(COL_CashflowAmountLocal);
		cols.add(COL_CashflowAmountRpt);
		
		return cols;
	}
	
	protected void buildVoucher(List<String> vRow, Map<String, Object> voucher) {
		setValue(vRow, COL_BookedDate, (String) voucher.get(COL_BookedDate));
		setValue(vRow, COL_BizDate, (String) voucher.get(COL_BizDate));
		setValue(vRow, COL_Description, (String) voucher.get(COL_Description));
		setValue(vRow, COL_VoucherAbstract, (String) voucher.get(COL_VoucherAbstract));
		setValue(vRow, COL_Attaches, (String) voucher.get(COL_Attaches));
		setValue(vRow, COL_IsCheck, (String) voucher.get(COL_IsCheck));
		setValue(vRow, COL_Auditor, (String) voucher.get(COL_Auditor));
		setValue(vRow, COL_Poster, (String) voucher.get(COL_Poster));
		setValue(vRow, COL_Cashier, (String) voucher.get(COL_Cashier));
		setValue(vRow, COL_ImportKey, (String) voucher.get(COL_ImportKey));
		setValue(vRow, COL_SourceSys, (String) voucher.get(COL_SourceSys));
		setValue(vRow, COL_SourceType, (String) voucher.get(COL_SourceType));
		setValue(vRow, COL_SourceBillId, (String) voucher.get(COL_SourceBillId));
	}
	
	protected void buildEntry(List<String> eRow, Map<String, Object> entry) {
		//分录摘要与凭证摘要共字段
		setValue(eRow, COL_VoucherAbstract, (String) entry.get(COL_VoucherAbstract));
		setValue(eRow, COL_ProfitCenterNumber, (String) entry.get(COL_ProfitCenterNumber));
		setValue(eRow, COL_AccountNumber, (String) entry.get(COL_AccountNumber));
		setValue(eRow, COL_CurrencyNumber, (String) entry.get(COL_CurrencyNumber));
		setValue(eRow, COL_EntryDC, (String) entry.get(COL_EntryDC));
		setValue(eRow, COL_Measurement, (String) entry.get(COL_Measurement));
		setValue(eRow, COL_Cussent, (String) entry.get(COL_Cussent));
		setValue(eRow, COL_CustomerNumber, (String) entry.get(COL_CustomerNumber));
		setValue(eRow, COL_LocalRate, (String) entry.get(COL_LocalRate));
		setValue(eRow, COL_OriginalAmount, (String) entry.get(COL_OriginalAmount));
		setValue(eRow, COL_DebitAmount, (String) entry.get(COL_DebitAmount));
		setValue(eRow, COL_CreditAmount, (String) entry.get(COL_CreditAmount));
		setValue(eRow, COL_Qty, (String) entry.get(COL_Qty));
		setValue(eRow, COL_Price, (String) entry.get(COL_Price));
	}
	
	protected void buildRecord(List<String> rRow, Map<String, Object> record) {
		setValue(rRow, COL_AsstSeq, (String) record.get(COL_AsstSeq));
		setValue(rRow, COL_AssistAbstract, (String) record.get(COL_AssistAbstract));
		setValue(rRow, COL_AssistBizDate, (String) record.get(COL_AssistBizDate));
		setValue(rRow, COL_AssistEndDate, (String) record.get(COL_AssistEndDate));
		//辅助账计量单位数值与分录共字段
		setValue(rRow, COL_Measurement, (String) record.get(COL_Measurement));
		setValue(rRow, COL_OriginalAmount, (String) record.get(COL_OriginalAmount));
		setValue(rRow, COL_DebitAmount, (String) record.get(COL_DebitAmount));
		setValue(rRow, COL_CreditAmount, (String) record.get(COL_CreditAmount));
		setValue(rRow, COL_Qty, (String) record.get(COL_Qty));
		setValue(rRow, COL_Price, (String) record.get(COL_Price));
		
		setValue(rRow, COL_SettlementType, (String) record.get(COL_SettlementType));
		setValue(rRow, COL_SettlementNumber, (String) record.get(COL_SettlementNumber));
		setValue(rRow, COL_BizNumber, (String) record.get(COL_BizNumber));
		setValue(rRow, COL_TicketNumber, (String) record.get(COL_TicketNumber));
		setValue(rRow, COL_InvoiceNumber, (String) record.get(COL_InvoiceNumber));
		
		for(int i = 1; i <= 8; i++) {
			setValue(rRow, COL_AsstActType+i, (String) record.get(COL_AsstActType+i));
			setValue(rRow, COL_AsstActNumber+i, (String) record.get(COL_AsstActNumber+i));
			setValue(rRow, COL_AsstActName+i, (String) record.get(COL_AsstActName+i));
		}
	}
	
	protected void buildCashflow(List<String> cRow, Map<String, Object> cashflow) {
		setValue(cRow, COL_EntrySeq, (String) cashflow.get(COL_EntrySeq));
		setValue(cRow, COL_ItemFlag, (String) cashflow.get(COL_ItemFlag));
		setValue(cRow, COL_OppAccountSeq, (String) cashflow.get(COL_OppAccountSeq));
		setValue(cRow, COL_OppAsstSeq, (String) cashflow.get(COL_OppAsstSeq));
		setValue(cRow, COL_PrimaryItem, (String) cashflow.get(COL_PrimaryItem));
		setValue(cRow, COL_PrimaryCoef, (String) cashflow.get(COL_PrimaryCoef));
		setValue(cRow, COL_SupplyItem, (String) cashflow.get(COL_SupplyItem));
		setValue(cRow, COL_SupplyCoef, (String) cashflow.get(COL_SupplyCoef));
		setValue(cRow, COL_FullInfoItem, (String) cashflow.get(COL_FullInfoItem));
		setValue(cRow, COL_Type, (String) cashflow.get(COL_Type));
		setValue(cRow, COL_CashflowAmountOriginal, (String) cashflow.get(COL_CashflowAmountOriginal));
		setValue(cRow, COL_CashflowAmountLocal, (String) cashflow.get(COL_CashflowAmountLocal));
		setValue(cRow, COL_CashflowAmountRpt, (String) cashflow.get(COL_CashflowAmountRpt));
		
		for(int i = 1; i <= 8; i++) {
			setValue(cRow, COL_AsstActType+i, (String) cashflow.get(COL_AsstActType+i));
			setValue(cRow, COL_AsstActNumber+i, (String) cashflow.get(COL_AsstActNumber+i));
			setValue(cRow, COL_AsstActName+i, (String) cashflow.get(COL_AsstActName+i));
		}
	}
	
	private void setValue(List<String> row, String col, String value) {
		if(value != null) {
			value = value.trim();
			if(value.length() > 0) {
				row.set(cols.get(col), value);
				colCounters.put(col, colCounters.get(col)+1);
			}
		}
	}
	
}
