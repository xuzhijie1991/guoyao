package com.kingdee.eas.custom.gl.cf.impl;

import java.util.HashMap;
import java.util.Map;

import net.sf.json.JSONObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectCollection;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.basedata.assistant.BankFactory;
import com.kingdee.eas.basedata.assistant.BankInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.cf.utils.WebServiceBaseHelper;
import com.kingdee.util.NumericExceptionSubItem;

/**
 * 金融机构的接口处理类
 * 
 * @author Jer
 * 
 */
public class InterfaceHelper4SysBank extends WebServiceBaseHelper {

	public String sysBank(Context ctx, String eleasingCode, String jsonStr) {
		String msg = null;
		try {
			sysBankEas(ctx, eleasingCode, jsonStr);
		} catch (Exception e) {
			msg = e.getMessage();
			e.printStackTrace();
		}
		return msg;
	}

	private void sysBankEas(Context ctx, String eleasingCode, String jsonStr)
			throws EASBizException, BOSException {
		// 初始化json报文
		JSONObject jsonObj = initJsonStr(ctx, eleasingCode, jsonStr);

		// 落库
		BankInfo bankInfo = genBill(ctx, jsonObj);
		IObjectPK pk = BankFactory.getLocalInstance(ctx).addnew(bankInfo);
		bindEleasingCodeAndBizPk(ctx, eleasingCode, pk);
	}

	private BankInfo genBill(Context ctx, JSONObject jsonObj) throws EASBizException, BOSException {
		BankInfo bankInfo = new BankInfo();
		String nameStr = jsonObj.getString("name");
		IObjectCollection colTemp = null;
		colTemp = getCollectionByName(ctx, nameStr, bankInfo
				.getBOSType());
		if (colTemp != null && colTemp.size() >= 1) {
			throw new EASBizException(new NumericExceptionSubItem("", "财务系统中已存在名称[" + nameStr + "]的金融机构，请联系管理员处理"));
		}
		bankInfo.setName(nameStr);
		
		String numStr = jsonObj.getString("number");
		colTemp = getCollectionByNumber(ctx, numStr, bankInfo
				.getBOSType());
		if (colTemp != null && colTemp.size() >= 1) {
			throw new EASBizException(new NumericExceptionSubItem("", "财务系统中已存在编码[" + numStr + "]的金融机构，请联系管理员处理"));
		}
		bankInfo.setNumber(numStr);
		
		return bankInfo;
	}

	@Override
	public Map<String, String> getRequiredFieldMap() {
		// TODO Auto-generated method stub
		Map<String, String> requiredFieldMap = new HashMap<String, String>();
		requiredFieldMap.put("name", "名称");
		requiredFieldMap.put("number", "编码");
		return requiredFieldMap;
	}
}
