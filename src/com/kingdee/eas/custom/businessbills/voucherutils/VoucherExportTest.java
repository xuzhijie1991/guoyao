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
 * 凭证引出测试类
 * @author zhuliang_li
 * @version 2022-03-22
 */
public class VoucherExportTest extends LoginTest {

	//凭证引出
	protected void process() throws Exception {
		//清理
		call.clearOperation();			
		//调用业务接口
		call.setOperationName("nExportVoucher");
		call.setTargetEndpointAddress("http://"+IP+":"+PORT+"/ormrpc/services/WSWSVoucher");
		
		call.addParameter("params", new QName("http://www.w3.org/2001/XMLSchema", "string"), String.class, ParameterMode.IN);
		
		call.setReturnClass(String.class);
		call.setReturnQName(new QName("", "nExportVoucherReturn"));
		
		call.setTimeout(Integer.valueOf(4 * 60 * 60 * 1000));
		call.setMaintainSession(true);
		//设置登录返回的session在soap头 
		SOAPHeaderElement header = new SOAPHeaderElement(
				"http://login.webservice.bos.kingdee.com", "SessionId", ctx.getSessionId());
		call.addHeader(header);
		
		//过滤条件
		Map<String, Object> params = new HashMap<String, Object>();
		boolean isColumnAlias = false;
		params.put("isColumnAlias", String.valueOf(isColumnAlias));//是否导出列别名
		params.put("isExpCashflow", "true");//是否导出现金流量
		boolean isCompress = true;
		params.put("isCompress", String.valueOf(isCompress));//是否压缩，如果压缩，结果需要先解压才能用
		
		params.put("companyNumber", "ZZZ02-01");//组织编码
//		params.put("voucherType", "");//凭证类型：
		params.put("bizStatus", "0;1;2;3;5");//凭证状态：
//		params.put("voucherId", "");  //凭证ID
//		params.put("importKey", "");  //引入键
		params.put("voucherNumber", "v001");  //凭证编码
//		params.put("fromVoucherNumber", "");  //开始凭证编码
//		params.put("toVoucherNumber", "");  //结束凭证编码
		params.put("fromPeriodNumber", "202203");//开始期间
		params.put("toPeriodNumber", "202203");//结束期间
//		params.put("fromBookedDate", "");//开始记账日期
//		params.put("toBookedDate", "");//结束记账日期
//		params.put("sourceSys", "");//来源系统
//		params.put("sourceType", "");//来源类型
//		params.put("fromBizDate", "");//开始业务日期
//		params.put("toBizDate", "");//结束业务日期
//		
//		params.put("voucherAbstract", "");//凭证摘要
//		params.put("description", "");//参考信息
//		
//		params.put("creator", "");//制单人
//		params.put("auditor", "");//审核人
//		params.put("poster", "");//过账人
//		params.put("cashier", "");//复核人
//		
//		params.put("entryDescription", "");//分录摘要
//		params.put("currency", "");//币别
//		params.put("accountNumber", "");//科目编码
//		params.put("fromAccountNumber", "");  //开始科目编码
//		params.put("toAccountNumber", "");  //结束科目编码
//		params.put("entryAmount", "");//分录金额
//		params.put("entryMinAmount", "");//分录最小金额
//		params.put("entryMaxAmount", "");//分录最大金额
		
		//发起调用
		String jsonParams = JSON.toJSONString(params);
		long start = System.currentTimeMillis();
		String jsonResult =(String) call.invoke(new Object[]{jsonParams});
		long used = System.currentTimeMillis() - start;
		if(isCompress) {
			jsonResult = ZipUtils.gunzip(jsonResult);
		}
		Map result =JSON.parseObject(jsonResult, Map.class);
		List errs = (List) result.get("errs");
		StringBuffer info = new StringBuffer();
    	info.append("本次调用耗时：" + used + "ms");    	
    	info.append(", 后端处理耗时：" + result.get("totalTime") + "ms");
    	info.append(", 网络框架耗时：" + (used - Long.parseLong(result.get("totalTime").toString())) + "ms");
    	System.out.println(info.toString());
    	
    	if(errs != null && errs.size() > 0) {
    		System.out.println("引出错误");
			for(int i = 0; i < errs.size(); i++) {
				System.out.println(errs.get(i).toString() + ((i == errs.size()-1) ? "\n" : ""));
			}
			return;
		}
    	
    	int voucherCount = Integer.parseInt(result.get("voucherCount").toString());
		List<List<String>> rows = ( List<List<String>>)result.get("rows");
		int headSize = isColumnAlias ? 2 : 1;
		System.out.println("共取出 " + voucherCount + " 个凭证，" + (rows.size()-headSize) + " 行数据，耗时：" + (System.currentTimeMillis()-start) + "ms");
		//行数据转换为对象数据：
		List<Map<String, Object>> vouchers = new VoucherConverter().toVouchers(rows, isColumnAlias, false, false);
		for(Map<String, Object> voucher : vouchers) {
			String periodNumber = (String) voucher.get("periodNumber");
			if(periodNumber == null) {
				periodNumber = "00";
			}
			else if(periodNumber.length() == 1) {
				periodNumber = "0"+periodNumber;
			}
			String periodYear = (String) voucher.get("periodYear");
			if(periodYear != null) {
				periodNumber = periodYear+periodNumber;
			}
			System.out.println("组织："+voucher.get("companyNumber")+"，期间："+periodNumber
					+"，凭证号："+voucher.get("voucherNumber")+"， 凭证类型："+voucher.get("voucherType"));
		}
	}
	
	public static void main(String[] args) throws Exception {
		new VoucherExportTest().execute();
	}
	
}
