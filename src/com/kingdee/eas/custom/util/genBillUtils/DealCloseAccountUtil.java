package com.kingdee.eas.custom.util.genBillUtils;

import java.util.Map;

import com.kingdee.bos.Context;
import com.kingdee.eas.util.app.DbUtil;

public class DealCloseAccountUtil extends GenBillBaseUtil {
	//关账逻辑处理
	public static  void closeAccount(Context ctx,Map<String, String> map)throws Exception{
		
		String companyId = format(ctx, map, "companyId");
		String period = format(ctx, map, "period");
		String isClose = format(ctx, map, "isClose");
		if (isClose.equals("0")) { // 反关账
			String sql = "/*dialect*/ update a set a.cfcloPeriod=null from CT_BIL_ReceiptManagementEntry a,CT_BUS_TenantContract b,t_org_company c where a.cfbiznumberid=b.fid and b.cfcompanyid=c.fid and c.fnumber='"
				+ companyId + "' and a.cfcloPeriod='" + period + "'";
			DbUtil.execute(ctx, sql);
		} else if (isClose.equals("1")) { // 关账
			String sql = "/*dialect*/ update a set a.cfcloPeriod='"
				+ period
				+ "' from CT_BIL_ReceiptManagementEntry a,CT_BUS_TenantContract b,t_org_company c where a.cfbiznumberid=b.fid and b.cfcompanyid=c.fid and c.fnumber='"
				+ companyId + "' and a.cfverPeriod='" + period + "'";
			DbUtil.execute(ctx, sql);
		} else {
			throw new Exception("无法识别的关账标识：" + isClose);
		}		
	}
}
