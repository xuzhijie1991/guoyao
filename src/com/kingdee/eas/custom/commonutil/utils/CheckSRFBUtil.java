package com.kingdee.eas.custom.commonutil.utils;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.query.SQLExecutorFactory;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryInfo;
import com.kingdee.eas.fm.common.FMIsqlFacadeFactory;
import com.kingdee.jdbc.rowset.IRowSet;

public class CheckSRFBUtil {
	public static void checkSRFB(String fid) throws SQLException, BOSException, EASBizException{
		String groupSQL = "select a.fid, a.fnumber, a.CFCharge, a.CFConsult, a.CFTotalInterestNoTax , " +
		" sum(b.CFNoTaxInterest) sumInt, sum(b.CFNoTaxAccrualBud) sumIntYG," +
		" sum(CFNoTaxHandFee) sumHand, sum(CFNoTaxHandFeeBud) sumHandYG," +
		" sum(CFNoTaxConsultFee) sumConsult, sum(CFNoTaxConsultFeeBud) sumConsultYG" +
		" from CT_BUS_TenantContract a inner join  CT_BUS_TenantCRCE b" +
		" on a.fid = b.fparentid  " +
		" group by a.fid, a.fnumber, a.CFCharge, a.CFConsult , a.CFTotalInterestNoTax" +
		" having a.fid = '" + fid + "'";
		StringBuilder sb1 = new StringBuilder();
		sb1.append(":");
		IRowSet rowSetTemp = SQLExecutorFactory.getRemoteInstance(groupSQL).executeSQL();
		boolean isLog = false;
		Object[] valObj = new Object[5];
		valObj[0] = fid;
		while (rowSetTemp.next()) {
			valObj[1] = rowSetTemp.getString("fnumber");
			sb1.append(rowSetTemp.getString("fnumber")).append(":");
			if (rowSetTemp.getBigDecimal("CFTotalInterestNoTax").compareTo(rowSetTemp.getBigDecimal("sumInt")) == 0
					&& rowSetTemp.getBigDecimal("CFTotalInterestNoTax").compareTo(rowSetTemp.getBigDecimal("sumIntYG")) == 0) {
				sb1.append("利息:正常:");
				valObj[2] = "正常";
			} else {
				sb1.append("利息:异常:");
				isLog = true;
				valObj[2] = "异常";
			}
			if (rowSetTemp.getBigDecimal("sumHand").compareTo(rowSetTemp.getBigDecimal("sumHandYG")) == 0
					&& (rowSetTemp.getBigDecimal("CFCharge").compareTo(BigDecimal.ZERO) == 0 || rowSetTemp.getBigDecimal("sumHand").compareTo(rowSetTemp.getBigDecimal("CFCharge")) < 0)) {
				sb1.append("手续费:正常:");
				valObj[3] = "正常";
			} else {
				sb1.append("手续费:异常:");
				isLog = true;
				valObj[3] = "异常";
			}
			if (rowSetTemp.getBigDecimal("sumConsult").compareTo(rowSetTemp.getBigDecimal("sumConsultYG")) == 0
					&& (rowSetTemp.getBigDecimal("CFConsult").compareTo(BigDecimal.ZERO) == 0 || rowSetTemp.getBigDecimal("sumConsult").compareTo(rowSetTemp.getBigDecimal("CFConsult")) < 0)) {
				sb1.append("咨询费:正常:");
				valObj[4] = "正常";
			} else {
				sb1.append("咨询费:异常:");
				isLog = true;
				valObj[4] = "异常";
			}
			if (isLog) {
				System.out.println(sb1.toString());
			}
			
		}
//		StringBuilder sql = new StringBuilder();
//		List<Object> paramList = new ArrayList<Object>();
//		sql.append(" /*dialect*/ ");
//    	sql.append(" insert into CT_CUS_CHECKSRFB(ctid, ctnum, intResut, handResult, consultResult) values(?,?,?,?,?) ");
//    	paramList.add(valObj);
//		FMIsqlFacadeFactory.getRemoteInstance().executeSql(sql.toString(), paramList.toArray());

	}
}
