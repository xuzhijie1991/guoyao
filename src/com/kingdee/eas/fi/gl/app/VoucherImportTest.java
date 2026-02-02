package com.kingdee.eas.fi.gl.app;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.namespace.QName;
import javax.xml.rpc.ParameterMode;

import org.apache.axis.message.SOAPHeaderElement;

import com.alibaba.fastjson.JSON;
import com.kingdee.bos.Context;
import com.kingdee.eas.fi.gl.WSVoucherFactory;
import com.kingdee.eas.fi.gl.ZipUtils;

/**
 *凭证引入测试类
 * @author zhuliang_li
 * @version 2022-03-22
 */
public class VoucherImportTest {
	
	//凭证引入
	public static void process(Context ctx) throws Exception {
		//清理
		
		//发起调用
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("isSubmit", "true");
		params.put("extend", "true");
		params.put("isImpCashflow", "true");
		boolean isCompress = false;
		params.put("isCompress", String.valueOf(isCompress));
		String jsonParams = JSON.toJSONString(params);
		
		List<List<String>> rows = buildDatas();
		String jsonRows = JSON.toJSONString(rows);
		if(isCompress) {
			jsonRows = ZipUtils.gzip(jsonRows);
		}
		
		long start = System.currentTimeMillis();
		String jsonResult = WSVoucherFactory.getLocalInstance(ctx).nImportVoucher(jsonRows, jsonParams);
		long used = System.currentTimeMillis() - start;
		
		
		if(isCompress) {
			jsonResult = ZipUtils.gunzip(jsonResult);
		}
		Map result =JSON.parseObject(jsonResult, Map.class);
		Map sucs = (Map) result.get("sucs");
		Map errs = (Map) result.get("errs");
    	
		if(sucs.size() > 0) {
    		System.out.println("成功信息：");
    		for(Object key : sucs.keySet()) {
    			Map suc = (Map) sucs.get(key);
    			String info = "　　数据起始行" + key;
    			info += ", 组织"+suc.get("companyNumber");
				info += ", 期间"+suc.get("periodNumber");
				info += ", 原凭证号"+suc.get("voucherNumber");
    			info += ", 新凭证号" + suc.get("number");
    			info += ", ID " + suc.get("id");
    			System.out.println(info);
    		}
    	}
    	
		if(errs.size() > 0) {
			System.out.println("错误信息：");
    		for(Object key : errs.keySet()) {
    			Map err = (Map) errs.get(key);
    			if("v".equals(err.get("type"))) {
    				String info = "　　数据起始行" + key;
    				info += ", 组织"+err.get("companyNumber");
    				info += ", 期间"+err.get("periodNumber");
    				info += ", 原凭证号"+err.get("voucherNumber");
        			info += ": " + err.get("msg");
        			System.out.println(info);
        			if(err.containsKey("ex")) {
        				System.out.println((String) err.get("ex"));
        			}
    			}
    			else {
    				String info = "　　数据行" + key;
        			if(err.containsKey("col")) {
        				info += ", 数据列" + err.get("col");
        			}
        			if(err.containsKey("val")) {
        				info += "[" + err.get("val") + "]";
        			}
        			info += ": " + err.get("msg");
        			//重复引入
        			if("description".equals(err.get("col")) || "importKey".equals(err.get("col"))) {
        				if(err.containsKey("row")) {
        					info += ", 相关行" + err.get("row");
        				}
        				else if(err.containsKey("id")) {
        					info += ", 相关凭证, 组织" + err.get("companyNumber") + ",期间" + err.get("periodNumber") + ",编码" + err.get("number") + ",ID[" + err.get("id") +"]";
        				}
        			}
        			System.out.println(info);
        			if(err.containsKey("ex")) {
        				System.out.println((String) err.get("ex"));
        			}
    			}
    		}
		}
		
		StringBuffer info = new StringBuffer();
		info.append("本次调用耗时：" + used + "ms");
		info.append(", 后端处理耗时：" + result.get("totalTime") + "ms （" + "转换：" + result.get("prepareTime") + "ms, 解析：" + result.get("analysisTime") + "ms, 保存：" + result.get("saveTime") + "ms）");
		info.append(", 网络框架耗时：" + (used - Long.parseLong(result.get("totalTime").toString())) + "ms");
		System.out.println(info.toString());
	}
	
	protected static List<List<String>> buildDatas() {
		List<List<String>> rows = new ArrayList<List<String>>();
		String companyNumber = "SHZL";
		String voucherNumber = "v001";
		String periodYear = "2025";
		String periodNumber = "3";
		String date = "2025-03-09";
		String voucherType = "记";
		String description = "webservice test";
		String voucherAbstract = "webservice test";
		String creator = "zhanglingyu";
		
		//列名
		List<String> cols = new ArrayList<String>();
		cols.add("companyNumber");
		cols.add("voucherNumber");
		cols.add("periodYear");
		cols.add("periodNumber");
		cols.add("bookedDate");
		cols.add("bizDate");
		cols.add("voucherType");
		cols.add("description");
		cols.add("voucherAbstract");
		cols.add("creator");
		
		cols.add("entrySeq");
		cols.add("accountNumber");
		cols.add("currencyNumber");
		cols.add("entryDC");
		
		cols.add("originalAmount");
		cols.add("debitAmount");
		cols.add("creditAmount");
		
		cols.add("asstSeq");
		cols.add("asstActType1");
		cols.add("asstActNumber1");
		cols.add("asstActName1");
		cols.add("asstActType2");
		cols.add("asstActNumber2");
		cols.add("asstActName2");
		
		cols.add("itemFlag");
		cols.add("oppAccountSeq");
		cols.add("oppAsstSeq");
		cols.add("primaryItem");
		cols.add("type");
		cols.add("cashflowAmountOriginal");
		cols.add("cashflowAmountLocal");
		rows.add(cols);
		
		//数据行1
		List<String> row = new ArrayList<String>();
		row.add(companyNumber);//companyNumber
		row.add(voucherNumber);//voucherNumber
		row.add(periodYear);//periodYear
		row.add(periodNumber);//periodNumber
		row.add(date);//bookedDate
		row.add(date);//bizDate
		row.add(voucherType);//voucherType
		row.add(description);//description
		row.add(voucherAbstract);//voucherAbstract
		row.add(creator);//creator
		
		row.add("1");//entrySeq
		row.add("1001");//accountNumber
		row.add("BB01");//currencyNumber
		row.add("1");//entryDC
		
		row.add("10");//originalAmount
		row.add("10");//debitAmount
		row.add("");//creditAmount
		
		row.add("");//asstSeq
		row.add("");//asstActType1
		row.add("");//asstActNumber1
		row.add("");//asstActName1
		row.add("");//asstActType2
		row.add("");//asstActNumber2
		row.add("");//asstActName2
		
		row.add("0");//itemFlag
		row.add("");//oppAccountSeq
		row.add("");//oppAsstSeq
		row.add("");//primaryItem
		row.add("");//type
		row.add("");//cashflowAmountOriginal
		row.add("");//cashflowAmountLocal
		rows.add(row);
				
		//数据行2
		row = new ArrayList<String>();
		row.add(companyNumber);//companyNumber
		row.add(voucherNumber);//voucherNumber
		row.add(periodYear);//periodYear
		row.add(periodNumber);//periodNumber
		row.add(date);//bookedDate
		row.add(date);//bizDate
		row.add(voucherType);//voucherType
		row.add(description);//description
		row.add(voucherAbstract);//voucherAbstract
		row.add(creator);//creator
		
		row.add("2");//entrySeq
		row.add("2203009");//accountNumber
		row.add("BB01");//currencyNumber
		row.add("1");//entryDC
		
		row.add("5");//originalAmount
		row.add("");//debitAmount
		row.add("5");//creditAmount

		row.add("1");//asstSeq
		row.add("供应商");//asstActType1
		row.add("05-016418");//asstActNumber1
		row.add("莒县国城建设有限公司");//asstActName1
		row.add("");//asstActType2
		row.add("");//asstActNumber2
		row.add("");//asstActName2
		
		row.add("0");//itemFlag
		row.add("");//oppAccountSeq
		row.add("");//oppAsstSeq
		row.add("");//primaryItem
		row.add("");//type
		row.add("");//cashflowAmountOriginal
		row.add("");//cashflowAmountLocal
		rows.add(row);
		
		//数据行3
		row = new ArrayList<String>();
		row.add(companyNumber);//companyNumber
		row.add(voucherNumber);//voucherNumber
		row.add(periodYear);//periodYear
		row.add(periodNumber);//periodNumber
		row.add(date);//bookedDate
		row.add(date);//bizDate
		row.add(voucherType);//voucherType
		row.add(description);//description
		row.add(voucherAbstract);//voucherAbstract
		row.add(creator);//creator
		
		row.add("2");//entrySeq
		row.add("1531001001");//accountNumber
		row.add("BB01");//currencyNumber
		row.add("0");//entryDC
		
		row.add("5");//originalAmount
		row.add("");//debitAmount
		row.add("5");//creditAmount

		row.add("2");//asstSeq
		row.add("项目");//asstActType1
		row.add("PL2018001969-01");//asstActNumber1
		row.add("PL2018001969-01");//asstActName1
		row.add("供应商");//asstActType2
		row.add("04-999999");//asstActNumber2
		row.add("默认值");//asstActName2
		
		row.add("0");//itemFlag
		row.add("");//oppAccountSeq
		row.add("");//oppAsstSeq
		row.add("");//primaryItem
		row.add("");//type
		row.add("");//cashflowAmountOriginal
		row.add("");//cashflowAmountLocal
		rows.add(row);
		
		
		
		return rows;
	}
	
	
}
