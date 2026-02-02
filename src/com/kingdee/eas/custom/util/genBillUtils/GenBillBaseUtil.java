package com.kingdee.eas.custom.util.genBillUtils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.kingdee.bos.Context;
import com.kingdee.eas.basedata.org.CtrlUnitInfo;
import com.kingdee.eas.custom.util.EleasingFacadeParm;
import com.kingdee.eas.custom.util.EleasingFacadeUtil;
import com.kingdee.eas.custom.util.EleasingFacadeUtil.BaseDataNoFoundException;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.jdbc.rowset.IRowSet;

public class GenBillBaseUtil {
	//格式化字段
	protected static String format(Context ctx, Map _map, String _key, int _type,boolean _isRequire, String _defaultValue) throws Exception {
		return EleasingFacadeUtil.format(ctx, _map, _key, _type, _isRequire, _defaultValue);
	}
	// 重载，默认必填文本类，无传入默认值
	protected static String format(Context ctx, Map _map, String _key) throws Exception {
		return EleasingFacadeUtil.format(ctx, _map, _key, 0, true, null);
	}
	
    public static void genBill(Context ctx,EleasingFacadeParm p,String key,List<Map<String, String>> list,HashMap<String,String> errorLineMap)throws BaseDataNoFoundException,Exception{
		
	}
    
	protected  static CtrlUnitInfo checkCU(Context ctx,String companyNumber)throws Exception {
		return EleasingFacadeUtil.checkCU(ctx, companyNumber);
	}

	
	
	protected static String getNowPeriod(Context ctx, String companyNumber) {
		String result = new SimpleDateFormat("yyyyMM").format(new Date());
		// 默认当前
		// 取最后的关账期间的下一个期间
		if (companyNumber == null || companyNumber.equals("")) {
			// 如果没有财务组织编码，则视为当前期间
		} else {
			// 否则查询收款单中该财务组织下最近一次关账期间，取其下个期间
			String sql = "select max(a.cfcloPeriod) period from CT_BIL_ReceiptManagementEntry a left join CT_BUS_TenantContract b on a.cfbiznumberid=b.fid left join t_org_company c on b.cfcompanyid=c.fid  where c.FNUMBER ='"
				+ companyNumber + "'";
			try {
				IRowSet rs = DbUtil.executeQuery(ctx, sql);
				if (rs.next()) {
					String lastClosePeriod = rs.getString("period");
					if (lastClosePeriod == null
							|| lastClosePeriod.trim().equals("")) {
						throw new Exception("没有历史最新关账期间，初始化为当前自然会计期间");
					} else {
						int periodInt = Integer
						.parseInt(lastClosePeriod.trim());
						int year = periodInt / 100;
						int month = periodInt % 100;
						if (month >= 12) {
							year++;
							month -= 11;
						} else {
							month++;
						}
						int newPeriodInt = year * 100 + month;
						result = Integer.toString(newPeriodInt);
					}
				}
			} catch (Exception e) {
				System.out.print("查询最近关账期间出错：" + e.getMessage());
			}
		}
		return result;
	}
}
