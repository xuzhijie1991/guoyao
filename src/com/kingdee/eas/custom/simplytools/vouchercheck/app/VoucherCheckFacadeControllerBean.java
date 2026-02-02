package com.kingdee.eas.custom.simplytools.vouchercheck.app;

import org.apache.log4j.Logger;
import org.apache.poi4cp.hssf.usermodel.HSSFWorkbook;

import javax.ejb.*;
import java.rmi.RemoteException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

import com.alibaba.fastjson.JSONObject;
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

public class VoucherCheckFacadeControllerBean extends AbstractVoucherCheckFacadeControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.simplytools.vouchercheck.app.VoucherCheckFacadeControllerBean");
    protected String _voucherCheck(Context ctx, String jsonStr)throws BOSException
    {
    	HSSFWorkbook workBook = new HSSFWorkbook();
    	
    	
    	return "";
    }
	@Override
	protected String _checkHead(Context ctx, Connection srcConnection,
			Connection destConnection, String json) throws BOSException {
		JSONObject object = JSONObject.parseObject(json);
		String companyNumber = object.getString("company");
		String periodNumber = object.getString("period");
		Statement srcStmt = null, destStmt = null;
		PreparedStatement srcPs = null, srcPs1 = null, destPs = null, destPs1 = null;
		String insertHeadSrc = "INSERT INTO t_gl_voucher_check_head_src (voucherNumber, companyNumber, periodNum, voucherType) VALUES (?, ?, ?, ?)";
		String insertHeadDest = "INSERT INTO t_gl_voucher_check_head_dest (voucherNumber, companyNumber, periodNum, voucherType) VALUES (?, ?, ?, ?)";
//		String insertEntrySrc = "INSERT INTO t_gl_voucher_check_entry_src (voucherKey, entrySeq, accountNumber, entryDC, debitAmount, creditAmount) VALUES (?, ?, ?, ?, ?, ?)";
		String insertEntryDest = "INSERT INTO t_gl_voucher_check_entry_dest (voucherKey, entrySeq, accountNumber, entryDC, debitAmount, creditAmount) VALUES (?, ?, ?, ?, ?, ?)";
		try {
			srcStmt = srcConnection.createStatement();
		} catch (SQLException e) {
			return _formatResponse(ctx, "创建SRC链接失败：" + e.getMessage(), false);
		}
		try {
			destStmt = destConnection.createStatement();
		} catch (SQLException e) {
			return _formatResponse(ctx, "创建DEST链接失败：" + e.getMessage(), false);
		}
        String sql = "SELECT * FROM t_gl_voucher_view_head where companyNumber = '" + companyNumber + "' and periodNum = '" + periodNumber + "'";
        ResultSet srcRs = null, destRs = null;
		try {
			srcPs = destConnection.prepareStatement(insertHeadSrc);
			srcRs = srcStmt.executeQuery(sql);
			// 展开结果集数据库
			int i = 0;
			while(srcRs.next()){
			    // 通过字段检索
				srcPs.setString(0, srcRs.getString("voucherNumber"));
				srcPs.setString(1, srcRs.getString("companyNumber"));
				srcPs.setString(2, srcRs.getString("periodNum"));
				srcPs.setString(3, srcRs.getString("voucherType"));
				
				srcPs.addBatch();
			    if(i%500==0){
                    //2.执行batch
			    	srcPs.executeBatch();
                    //3.清空batch
			    	srcPs.clearBatch();
                }
			    
			}
			 //2.执行batch
			srcPs.executeBatch();
            //3.清空batch
			srcPs.clearBatch();
			
			
			
			destPs = destConnection.prepareStatement(insertHeadDest);
			destRs = destStmt.executeQuery(sql);
			// 展开结果集数据库
			i = 0;
			while(destRs.next()){
			    // 通过字段检索
				destPs.setString(0, destRs.getString("voucherNumber"));
				destPs.setString(1, destRs.getString("companyNumber"));
				destPs.setString(2, destRs.getString("periodNum"));
				destPs.setString(3, destRs.getString("voucherType"));
				destPs.addBatch();
			    if(i%500==0){
                    //2.执行batch
			    	destPs.executeBatch();
                    //3.清空batch
			    	destPs.clearBatch();
                }
			}
			 //2.执行batch
			destPs.executeBatch();
            //3.清空batch
			destPs.clearBatch();
			destConnection.commit();
		} catch (SQLException e) {
			return _formatResponse(ctx, "执行sql失败：" +e.getMessage(), false);
		} finally {
			if (srcRs != null) {
				try {
					srcRs.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if (srcStmt != null) {
				try {
					srcStmt.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if (srcPs != null) {
				try {
					srcPs.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if (destPs != null) {
				try {
					destPs.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if (destRs != null) {
				try {
					destRs.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if (destStmt != null) {
				try {
					destStmt.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
		return _formatResponse(ctx, "初始化成功", true);
	}
	@Override
	protected String _formatResponse(Context ctx, String msg, boolean isSuccess)
			throws BOSException {
		Map<String, String> map = new HashMap<String, String>();
		map.put("msg", msg);
		map.put("isSuccess", String.valueOf(isSuccess));
		return JSONObject.toJSONString(map);
	}
	
	

	
}