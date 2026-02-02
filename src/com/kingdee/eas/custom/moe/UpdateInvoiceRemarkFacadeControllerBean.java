package com.kingdee.eas.custom.moe;

import org.apache.log4j.Logger;
import javax.ejb.*;
import java.rmi.RemoteException;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Map;
import java.util.Map.Entry;

import com.kingdee.bos.*;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.metadata.IMetaDataPK;
import com.kingdee.bos.metadata.rule.RuleExecutor;
import com.kingdee.bos.metadata.MetaDataPK;
//import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.framework.ejb.AbstractEntityControllerBean;
import com.kingdee.bos.framework.ejb.AbstractBizControllerBean;
//import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.IObjectCollection;
import com.kingdee.bos.service.ServiceContext;
import com.kingdee.bos.service.IServiceContext;

import java.lang.String;

public class UpdateInvoiceRemarkFacadeControllerBean extends AbstractUpdateInvoiceRemarkFacadeControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.moe.UpdateInvoiceRemarkFacadeControllerBean");
	@Override
	protected String _UpdateInvoiceRemarkInRpt(Context ctx,
			Map pmss_updateInvoiceRemark,String psParam) throws BOSException {
		//called by ReportRunTimeUI 扩展报表 合同、发票和收据的备注更新
		//avoid update meta
		int vnArrLen=pmss_updateInvoiceRemark.size();
		String[] va3sSQLParam=asParseParam(psParam);
		if (va3sSQLParam==null)
			return "传播参数错误，需要是invoice receipt contract之一";
		String vssql_deleteOld="delete from "+va3sSQLParam[0]+" where "+ va3sSQLParam[2]+"=?";
		String vssql_updateNew="update "+va3sSQLParam[0]+" set "+va3sSQLParam[1]+ "=? where " +va3sSQLParam[2]+"=?";
		String vssql_insertNew="insert into "+va3sSQLParam[0]+" (fKey,fRemark) values (?,?)";
		PreparedStatement vPreparedStatement_deleteOld=null,vPreparedStatement_updateNew=null,vPrepareStatement_insertNew=null;
		long start = System.currentTimeMillis();
		String vsErrMsg="";
		java.sql.Connection conn = this.getConnection(ctx);
		Map<String,String> vmap=(Map<String,String>)pmss_updateInvoiceRemark;
		try {
			conn.setAutoCommit(false);
			vPreparedStatement_deleteOld = conn.prepareStatement(vssql_deleteOld);
			vPreparedStatement_updateNew = conn.prepareStatement(vssql_updateNew);
			vPrepareStatement_insertNew = conn.prepareStatement(vssql_insertNew);
			//Statement stmt = conn.createStatement();
			for (Entry<String, String> wess:vmap.entrySet())
			{
				vsErrMsg="key: "+wess.getKey()+" value:"+wess.getValue();
				if ("contract".equalsIgnoreCase(psParam))
				{
					vPreparedStatement_deleteOld.setString(1,wess.getKey());
					vPreparedStatement_deleteOld.execute();
					vPrepareStatement_insertNew.setString(1,wess.getKey());
					vPrepareStatement_insertNew.setString(2,wess.getValue());
					vPrepareStatement_insertNew.execute();
				}
			}
			conn.commit();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			String cse=vsErrMsg+" "+e.getMessage();
			System.out.println(" error at updating remark of with "+cse);
			return cse;
		}
		return "";
		//discard_updateRemarkOfInvoiceAndReceipt(ctx,pmss_updateInvoiceRemark,pbInvoiceOrReceipt);
	}
	
	public String[] asParseParam(String psParam)
	{
		String[] ras=new String[]{};
		if ("invoice".equalsIgnoreCase(psParam))
			return new String[]{"T_IM_MakeInvoice","CFRemark","fInvoiceNo"};
		else if ("receipt".equalsIgnoreCase(psParam))
			return new String[]{"T_BUS_ReceiptPrintingBill","CFRemark","fnumber"};
		else if ("contract".equalsIgnoreCase(psParam))
			return new String[]{"fContractRemark","fRemark","fKey"};
		return ras;
	}
}