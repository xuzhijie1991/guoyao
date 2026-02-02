package com.kingdee.eas.custom.businessbills.voucherutils;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.namespace.QName;
import javax.xml.rpc.ParameterMode;

import org.apache.axis.message.SOAPHeaderElement;

import com.alibaba.fastjson.JSON;

/**
 * 凭证操作测试类
 * @author zhuliang_li
 * @version 2023-12-25
 */
public class VoucherOperateTest extends LoginTest {

	//凭证操作
	protected void process() throws Exception {
		//清理
		call.clearOperation();			
		//调用业务接口
		call.setOperationName("nOperateVoucher");
		call.setTargetEndpointAddress("http://"+IP+":"+PORT+"/ormrpc/services/WSWSVoucher");
		
		call.addParameter("params", new QName("http://www.w3.org/2001/XMLSchema", "string"), String.class, ParameterMode.IN);
		
		call.setReturnClass(String.class);
		call.setReturnQName(new QName("", "nOperateVoucherReturn"));
		
		call.setTimeout(Integer.valueOf(4 * 60 * 60 * 1000));
		call.setMaintainSession(true);
		//设置登录返回的session在soap头 
		SOAPHeaderElement header = new SOAPHeaderElement(
				"http://login.webservice.bos.kingdee.com", "SessionId", ctx.getSessionId());
		call.addHeader(header);
		
		//过滤条件
		Map<String, Object> params = new HashMap<String, Object>();		
		params.put("operate", "submit");//操作
		params.put("companyNumber", "ZZZ02-01");//组织编码
		params.put("fromPeriodNumber", "202401");//开始期间
		params.put("toPeriodNumber", "202401");//结束期间
		params.put("voucherNumber", "2024100004");//凭证编码
		params.put("nCreator", "lhh11");//用户编码
		
		//发起调用
		String jsonParams = JSON.toJSONString(params);
		long start = System.currentTimeMillis();
		String jsonResult =(String) call.invoke(new Object[]{jsonParams});
		long used = System.currentTimeMillis() - start;
		Map result =JSON.parseObject(jsonResult, Map.class);
		
		StringBuffer info = new StringBuffer();
    	info.append("本次调用耗时：" + used + "ms");    	
    	info.append(", 后端处理耗时：" + result.get("totalTime") + "ms");
    	info.append(", 网络框架耗时：" + (used - Long.parseLong(result.get("totalTime").toString())) + "ms");
    	System.out.println(info.toString());
    	
    	List errs = (List) result.get("errs");
    	if(errs != null && errs.size() > 0) {
    		System.out.println("操作错误");
			for(int i = 0; i < errs.size(); i++) {
				System.out.println(errs.get(i).toString() + ((i == errs.size()-1) ? "\n" : ""));
			}
			return;
		}
    	Map vchs = (Map) result.get("vchs");
    	if(vchs != null && vchs.size() > 0) {
    		Collection col = vchs.values();
    		for(Map vch : ((Collection<Map>) vchs.values())) {
    			StringBuffer sb = new StringBuffer();
    			if(vch.containsKey("id")) {
    				sb.append("id:").append(vch.get("id")).append("  ");
    			}
    			if(vch.containsKey("importKey")) {
    				sb.append("importKey:").append(vch.get("importKey")).append("  ");
    			}
    			if(vch.containsKey("companyNumber")) {
    				sb.append("companyNumber:").append(vch.get("companyNumber")).append("  ");
    			}
    			if(vch.containsKey("voucherNumber")) {
    				sb.append("voucherNumber:").append(vch.get("voucherNumber")).append("  ");
    			}
    			if(vch.containsKey("err")) {
    				sb.append("失败");
    			}
    			else {
    				sb.append("成功");
    			}
    			System.out.println(sb);
    		}
    	}
	}
	
	public static void main(String[] args) throws Exception {
		new VoucherOperateTest().execute();
	}
	
}
