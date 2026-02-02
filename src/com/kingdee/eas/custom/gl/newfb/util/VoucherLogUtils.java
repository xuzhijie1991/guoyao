package com.kingdee.eas.custom.gl.newfb.util;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.base.permission.UserInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.newfb.basedata.IVoucherInterfaceLog;
import com.kingdee.eas.custom.gl.newfb.basedata.VoucherInterfaceLogFactory;
import com.kingdee.eas.custom.gl.newfb.basedata.VoucherInterfaceLogInfo;
import com.kingdee.eas.util.app.DbUtil;

public class VoucherLogUtils {

	public static void logRequest(Context ctx, String serNo, List rows,
			Map params) {
		StringBuilder sb = new StringBuilder(
				"insert into T_BAS_VoucherInterfaceLog (FID, FNUMBER, FCreatorID, FCreateTime, FLastUpdateUserID, FLastUpdateTime, FControlUnitID,  FParams, FCallerID, FHost, FBizDate, FRequest) values (newbosid('23143DBB'), ")
				.append("'")
				.append(serNo)
				.append(
						"', '00000000-0000-0000-0000-00000000000013B7DE7F', GETDATE(), '00000000-0000-0000-0000-00000000000013B7DE7F', GETDATE(), '00000000-0000-0000-0000-000000000000CCE7AED4', ?,?,?, GETDATE(),?)");
		VoucherInterfaceLogInfo billInfo = new VoucherInterfaceLogInfo();
		billInfo.setBizDate(new Date());
		billInfo.setNumber(serNo);
		billInfo.setParams(String2file(JSONObject.toJSONString(params)));
		billInfo.setHost(ctx.getClientHostIP());
		billInfo.setRequest(String2file(JSONObject.toJSONString(rows)));
		UserInfo cur = new UserInfo();
		cur.setId(BOSUuid.read(ctx.getCaller().toString()));
		billInfo.setCaller(cur);
		try {
			VoucherInterfaceLogFactory.getLocalInstance(ctx).addnew(billInfo);
		} catch (EASBizException e) {
			System.out.println(e.getMessage());
		} catch (BOSException e) {
			System.out.println(e.getMessage());
		}

//		
//		List<Object> paramsList = new ArrayList<Object>();
//		Object[] valObj = new Object[4];
//		valObj[0] = String2file(JSONObject.toJSONString(params));
//		valObj[1] = ctx.getCaller().toString();
//		valObj[2] = ctx.getClientHostIP();
//		valObj[3] = String2file(JSONObject.toJSONString(rows));
//		paramsList.add(valObj);
//		try {
//			DbUtil.executeBatch(ctx, sb.toString(), paramsList);
//		} catch (BOSException e) {
//			e.printStackTrace();
//		}
	}
	public static void logResponse(Context ctx, String serNo, 
			Map response) {
		try {
			IVoucherInterfaceLog instance = VoucherInterfaceLogFactory.getLocalInstance(ctx);
			VoucherInterfaceLogInfo logInfo = instance.getVoucherInterfaceLogCollection("where number = '" + serNo + "'").get(0);
			if (logInfo != null) {
				logInfo.setResponse(String2file(JSONObject.toJSONString(response)));
				SelectorItemCollection sic = new SelectorItemCollection();
				sic.add(new SelectorItemInfo("response"));
				instance.updatePartial(logInfo, sic );
			}
		} catch (BOSException e1) {
			System.out.println(e1.getMessage());
		} catch (EASBizException e) {
			System.out.println(e.getMessage());
		}
//		StringBuilder sb = new StringBuilder("update T_BAS_VoucherInterfaceLog set FResponse = ? where fnumber = '" + serNo + "'");
//		List<Object> paramsList = new ArrayList<Object>();
//		Object[] valObj = new Object[1];
//		valObj[0] = String2file(JSONObject.toJSONString(response));
////		valObj[0] = JSONObject.toJSONString(response);
//		paramsList.add(valObj);
//		try {
//			DbUtil.executeBatch(ctx, sb.toString(), paramsList);
//		} catch (BOSException e) {
//			e.printStackTrace();
//		}
	}

	public static byte[] String2file(String json) {

		byte[] buffer = null;
		try {

			buffer = json.getBytes("GBK");
		} catch (Exception e) {
		}

		return buffer;

	}

	public static String file2String(byte[] file) {

		String str = null;
		try {
			str = new String(file, "GBK");
		} catch (Exception e) {
		}
		return str;
	}
}
