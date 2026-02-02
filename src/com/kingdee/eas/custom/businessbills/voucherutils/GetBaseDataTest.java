package com.kingdee.eas.custom.businessbills.voucherutils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.namespace.QName;
import javax.xml.rpc.ParameterMode;

import org.apache.axis.message.SOAPHeaderElement;

import com.alibaba.fastjson.JSON;
import com.kingdee.eas.fi.gl.ZipUtils;

/**
 * 基础资料查询测试
 * @author zhuliang_li
 * @version 2022-03-23
 */
public class GetBaseDataTest extends LoginTest {
	
	protected void process() throws Exception {
		//**************************查询科目：**************************
		//清理
		call.clearOperation();			
		//调用业务接口
		call.setOperationName("nGetAccounts");
		call.setTargetEndpointAddress("http://"+IP+":"+PORT+"/ormrpc/services/WSWSVoucher");
		
		call.addParameter("params", new QName("http://www.w3.org/2001/XMLSchema", "string"), String.class, ParameterMode.IN);
		
		call.setReturnClass(String.class);
		call.setReturnQName(new QName("", "nGetAccountsReturn"));
		
		call.setTimeout(Integer.valueOf(4 * 60 * 60 * 1000));
		call.setMaintainSession(true);
		//设置登录返回的session在soap头 
		SOAPHeaderElement header = new SOAPHeaderElement(
				"http://login.webservice.bos.kingdee.com", "SessionId", ctx.getSessionId());
		call.addHeader(header);
		
		//发起调用
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("companyNumber", "ZZZ02-01");//公司编码
//		params.put("periodNumber", "202203");//期间编码
//		params.put("accountNumber", "1131.01.01");//科目编码
		boolean isCompress = true;
		params.put("isCompress", String.valueOf(isCompress));//是否压缩，如果压缩，结果需要先解压才能用
		String jsonParams = JSON.toJSONString(params);
		String jsonResult = (String) call.invoke(new Object[]{jsonParams});
		if(isCompress) {
			jsonResult = ZipUtils.gunzip(jsonResult);
		}
		Map result =JSON.parseObject(jsonResult, Map.class);
		List<Map> accounts = ( List<Map>)result.get("rows");
		Map account11310101 = null;
		if(accounts != null) {
			for(Map account : accounts) {
				String number = (String) account.get("number");
				if("1131.01.01".equals(number)) {
					account11310101 = account;
					System.out.println("科目1131.01.01的信息：");
					System.out.println(account);
					break;
				}
			}
		}
		
		
		//**************************查询科目的核算项目类型**************************：
		if(account11310101 == null) {
			return;
		}
		//取出科目的辅助账类型
		String asstAccountNumber = (String) account11310101.get("CAA.number");
		if(asstAccountNumber == null) {
			return;
		}
		//清理
		call.clearOperation();			
		//调用业务接口
		call.setOperationName("nGetAsstActTypes");
		call.setTargetEndpointAddress("http://"+IP+":"+PORT+"/ormrpc/services/WSWSVoucher");
		
		call.addParameter("params", new QName("http://www.w3.org/2001/XMLSchema", "string"), String.class, ParameterMode.IN);
		
		call.setReturnClass(String.class);
		call.setReturnQName(new QName("", "nGetAsstActTypesReturn"));
		
		call.setTimeout(Integer.valueOf(4 * 60 * 60 * 1000));
		call.setMaintainSession(true);
		//设置登录返回的session在soap头 
		header = new SOAPHeaderElement(
				"http://login.webservice.bos.kingdee.com", "SessionId", ctx.getSessionId());
		call.addHeader(header);
		
		//发起调用
		params = new HashMap<String, Object>();
		params.put("asstAccountNumber", asstAccountNumber);//辅助账类型编码
		params.put("isCompress", String.valueOf(isCompress));//是否压缩，如果压缩，结果需要先解压才能用
		jsonParams = JSON.toJSONString(params);
		jsonResult = (String) call.invoke(new Object[]{jsonParams});
		if(isCompress) {
			jsonResult = ZipUtils.gunzip(jsonResult);
		}
		result =JSON.parseObject(jsonResult, Map.class);
		System.out.println("科目1131.01.01的核算项目类型信息：");
		List<Map> asstActTypes = ( List<Map>)result.get("rows");
		if(asstActTypes == null || asstActTypes.size() == 0) {
			return;
		}
		for(Map asstActType : asstActTypes) {
			System.out.println(asstActType);
		}
		
		
		//**************************查询可用的核算项目**************************：
		Map asstActType = asstActTypes.get(0);
		String asstActTypeNumber = (String) asstActType.get("number");
		//清理
		call.clearOperation();			
		//调用业务接口
		call.setOperationName("nGetAsstActs");
		call.setTargetEndpointAddress("http://"+IP+":"+PORT+"/ormrpc/services/WSWSVoucher");
		
		call.addParameter("params", new QName("http://www.w3.org/2001/XMLSchema", "string"), String.class, ParameterMode.IN);
		
		call.setReturnClass(String.class);
		call.setReturnQName(new QName("", "nGetAsstActsReturn"));
		
		call.setTimeout(Integer.valueOf(4 * 60 * 60 * 1000));
		call.setMaintainSession(true);
		//设置登录返回的session在soap头 
		header = new SOAPHeaderElement(
				"http://login.webservice.bos.kingdee.com", "SessionId", ctx.getSessionId());
		call.addHeader(header);
		
		//发起调用
		params = new HashMap<String, Object>();
		params.put("companyNumber", "ZZZ02-01");//组织编码
		params.put("asstActTypeNumber", asstActTypeNumber);//核算项目类型编码
//		params.put("asstActNumber", "1001");//核算项目编码
		params.put("user", "lhh11");//用户
		params.put("isCompress", String.valueOf(isCompress));//是否压缩，如果压缩，结果需要先解压才能用
		jsonParams = JSON.toJSONString(params);
		jsonResult =(String) call.invoke(new Object[]{jsonParams});
		if(isCompress) {
			jsonResult = ZipUtils.gunzip(jsonResult);
		}
		result =JSON.parseObject(jsonResult, Map.class);
		System.out.println("核算项目类型"+asstActTypeNumber+"的可用核算项目：");
		List<Map> asstActs = ( List<Map>)result.get("rows");
		if(asstActs == null || asstActs.size() == 0) {
			return;
		}
		for(Map asstAct : asstActs) {
			System.out.println(asstAct);
		}
	}
	
	public static void main(String[] args) throws Exception {
		new GetBaseDataTest().execute();
	}
	
}
