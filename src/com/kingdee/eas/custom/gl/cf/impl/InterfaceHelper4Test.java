package com.kingdee.eas.custom.gl.cf.impl;

import java.util.Map;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.eas.basedata.assistant.AccountBankInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.cf.CapitalBizPostFacadeFactory;
import com.kingdee.eas.custom.gl.cf.utils.WebServiceBaseHelper;

public class InterfaceHelper4Test extends WebServiceBaseHelper{

	@Override
	public Map<String, String> getRequiredFieldMap() {
		// TODO Auto-generated method stub
		return null;
	}
	
	public void test(Context ctx, String arg) throws EASBizException, BOSException{
		String json = "[{'isRedFlush':'false','isSameIndustry':'false','accountRC':'国药控股（中国）融资租赁有限公司','accountNumRI':'236101201070012816','bankRC':'中信银行股份有限公司上海徐家汇支行','sourceBillID':'ff80808188f61b380188f674b99600e6','contractNum':'DTDKHT-2023CMHF00042365000735','RN':'1','actAmountRC':'300','period':'2023-06-26','actAmountRI':'0','isPledge':'false','company':'国药控股（中国）融资租赁有限公司','loanType':'短期借款','bankRI':'天津银行上海分行','payType':'还本','bank':'平安银行上海分行营业部','accountRI':'国药控股（中国）融资租赁有限公司','accountNumRC':'8110201052901481608','isBail':'false'},{'isRedFlush':'false','isSameIndustry':'false','accountRC':'国药控股（中国）融资租赁有限公司','accountNumRI':'236101201070012816','bankRC':'中信银行股份有限公司上海徐家汇支行','sourceBillID':'ff80808188f61b380188f674b99600e6','contractNum':'DTDKHT-2023CMHF00042365000735','RN':'2','actAmountRC':'0','period':'2023-06-26','actAmountRI':'30.32','isPledge':'false','company':'国药控股（中国）融资租赁有限公司','loanType':'短期借款','bankRI':'天津银行上海分行','payType':'付息','bank':'平安银行上海分行营业部','accountRI':'国药控股（中国）融资租赁有限公司','accountNumRC':'8110201052901481608','isBail':'false'}]";
		json = "[{'isRedFlush':'false','isSameIndustry':'true','accountRC':'国药控股（中国）融资租赁有限公司','accountNumRI':'15988018450092','bankRC':'中信银行上海徐家汇支行','sourceBillID':'ff80808188fcd58d018900039d000166','contractNum':'DTDKHT-2023CMHF00042365000732','RN':'1','actAmountRC':'100','period':'2023-06-20','actAmountRI':'0','isPledge':'false','company':'国药控股（中国）融资租赁有限公司','loanType':'长期借款','bankRI':'平安银行上海分行营业部','payType':'还本','bank':'中信银行上海徐家汇支行','accountRI':'国药控股（中国）融资租赁有限公司','accountNumRC':'8110201013300361776','isBail':'false'},{'isRedFlush':'false','isSameIndustry':'true','accountRC':'国药控股（中国）融资租赁有限公司','accountNumRI':'15988018450092','bankRC':'中信银行上海徐家汇支行','sourceBillID':'ff80808188fcd58d018900039d000166','contractNum':'DTDKHT-2023CMHF00042365000732','RN':'2','actAmountRC':'0','period':'2023-06-20','actAmountRI':'1.32','isPledge':'false','company':'国药控股（中国）融资租赁有限公司','loanType':'长期借款','bankRI':'平安银行上海分行营业部','payType':'付息','bank':'平安银行上海分行营业部','accountRI':'国药控股（中国）融资租赁有限公司','accountNumRC':'8110201013300361776','isBail':'false'}]";
		CapitalBizPostFacadeFactory.getLocalInstance(ctx).repayCapitalAndInterestBatch("T0000001", json);
	}
}
