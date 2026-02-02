package com.kingdee.eas.custom.businessbills.voucherutils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.namespace.QName;
import javax.xml.rpc.ParameterMode;

import org.apache.axis.message.SOAPHeaderElement;

import com.alibaba.fastjson.JSON;
import com.kingdee.eas.fi.gl.ZipUtils;

/**
 * 核算项目余额查询测试
 * @author zhuliang_li
 * @version 2022-08-30
 */
public class GetAsstActBalanceTest extends LoginTest {
	
	protected void process() throws Exception {
		//**************************查询核算项目余额：**************************
		//清理
		call.clearOperation();			
		//调用业务接口
		call.setOperationName("nGetBalance");
		call.setTargetEndpointAddress("http://"+IP+":"+PORT+"/ormrpc/services/WSWSVoucher");
		
		call.addParameter("params", new QName("http://www.w3.org/2001/XMLSchema", "string"), String.class, ParameterMode.IN);
		
		call.setReturnClass(String.class);
		call.setReturnQName(new QName("", "nGetBalanceReturn"));
		
		call.setTimeout(Integer.valueOf(4 * 60 * 60 * 1000));
		call.setMaintainSession(true);
		//设置登录返回的session在soap头 
		SOAPHeaderElement header = new SOAPHeaderElement(
				"http://login.webservice.bos.kingdee.com", "SessionId", ctx.getSessionId());
		call.addHeader(header);
		
		//发起调用
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("rptType", "AsstActBalance");//公司编码
		params.put("companyNumber", "ZZZ02-01");//公司编码
		params.put("fromPeriodNumber", "202207");//开始期间编码
		params.put("toPeriodNumber", "202207");//结束期间编码
		params.put("currencyNumber", "BB01");//币别编码
		params.put("accountNumber", "1131");//科目编码
		params.put("showFor", "true");//显示原币
		params.put("showAsstActNumber", "true");//显示核算项编码
		
		List<Map> asstActTypes = new ArrayList<Map>();
		Map<String, String> map = new HashMap<String, String>();
		map.put("type", "00001");//核算项目类型编码
		map.put("from", "");//核算项目开始编码
		map.put("to", "");//核算项目结束编码
		map.put("number", "");//核算项目编码
		map.put("standard", "");//分组标准编码
		map.put("group", "");//分组编码
		map.put("displayMode", "");//显示模式
		map.put("level", "");//显示级次
		//可以加多个，最多8个。
		asstActTypes.add(map);
		params.put("asstActTypes", asstActTypes);
		
		boolean isCompress = true;
		params.put("isCompress", String.valueOf(isCompress));//是否压缩，如果压缩，结果需要先解压才能用
		String jsonParams = JSON.toJSONString(params);
		String jsonResult = (String) call.invoke(new Object[]{jsonParams});
		if(isCompress) {
			jsonResult = ZipUtils.gunzip(jsonResult);
		}
		Map result =JSON.parseObject(jsonResult, Map.class);
		List<List<String>> rows = ( List<List<String>>)result.get("rows");
		//第一行为列名，第二行为列标标题，后面是具体的数据
		for(List<String> row : rows) {
			for(String str : row) {
				System.out.print(str + "\t");
			}
			System.out.println();
		}
	}
	
	public static void main(String[] args) throws Exception {
		new GetAsstActBalanceTest().execute();
	}
	
}
