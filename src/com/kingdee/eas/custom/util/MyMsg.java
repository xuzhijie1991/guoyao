package com.kingdee.eas.custom.util;

public class MyMsg {

	public static final  String beginMark="/*";
	public static final  String endMark="*/";
	public static final String splitBegin="/\\u002A";
	public static final String splitEnd="\\u002A/";
	
	public static final String hideMsg(String str){
		return beginMark+str+endMark;
	}
	
	public static final  String contract_old_change="合同已存在，新合同为合同变更";
	public static final  String contract_old_start="合同已存在，业务类型为起租";
	public static final  String contract_old_update="合同已存在，覆盖新增";
	public static final  String contract_new_start="合同不存在，新合同状态为起租";
	public static final  String contract_new_sign="合同不存在，新合同状态为签约";
	
	
	public static final String CU_find_error(String easMsg){
		return "查询CU失败"+beginMark+easMsg+endMark;
	}

	public static final String illegal_user(String userNumber){
		return "登陆用户数据异常，请检查后重新调用，用户："
		+ userNumber + "，无权调用";
	}
	
	public static final String loginUser_find_error="获取登陆用户数据失败！";
	
	
	//银行账户同步相关
	public static final String bank_company_find_error(String companyNumber){
		return "银行账号同步出错，找不到名称为" +companyNumber + "的公司";
	}
	public static final String bank_simpleName_error(String _revBank,String _revAccount,String _revAccountNumber,String _payFund){
		return "银行账号维护表未维护" + _revBank + "," + _revAccount + ","
		+ _revAccountNumber + "," + _payFund + "对应的eas账户简称";
	}
	public static final String bank_find_error(String _revBank,String _revAccount,String _revAccountNumber){
		return "未维护" + _revBank + "," +_revAccount  + ","+ _revAccountNumber + "对应的银行账号";
	}
	public static final String bank_save_error(String easMsg){
		return "银行账号同步出错" +beginMark+easMsg+endMark; 
	} 
	
	
	
	public static final String money_save_error(String easMsg){
		return "款项对照同步出错" +beginMark+easMsg+endMark; 
	} 
	public static final String bizType_save_error(String easMsg){
		return "业务类型对照同步出错" +beginMark+easMsg+endMark; 
	} 
	public static final String payFund_save_error(String easMsg){
		return "付款类型对照同步出错" +beginMark+easMsg+endMark; 
	} 
	
	public static final String bak_log_error(String easMsg)
	{
		return "保存备份日志出错"+beginMark+easMsg+endMark;
	}

	
	
	public static final String unExcutedJson="报文未执行";
	
	public static final String unEffectInterface_save="接收成功，EAS已暂存";
	public static final String unEffectInterface="接口未执行";
	public static final String mappingNotFound="对照信息未维护";
	
	
	public static final String payWay_find_error(String payWay){
		return "无法识别的收付方向" + payWay;
	}
	
}
