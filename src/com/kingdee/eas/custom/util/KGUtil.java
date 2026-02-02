package com.kingdee.eas.custom.util;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.basedata.framework.IDataBaseD;
import com.kingdee.eas.basedata.master.cssp.SupplierFactory;
import com.kingdee.eas.basedata.org.CompanyOrgUnitCollection;
import com.kingdee.eas.basedata.org.CompanyOrgUnitFactory;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.basedata.org.CtrlUnitCollection;
import com.kingdee.eas.basedata.org.CtrlUnitFactory;
import com.kingdee.eas.basedata.org.CtrlUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.util.app.ContextUtil;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.jdbc.rowset.IRowSet;

public class KGUtil {

	/**
	 * @param ctx
	 * @param cuid
	 * @param LongNumber 
	 * @return 获取该组织下级实体财务组织
	 * @throws BOSException
	 */
	public static String[] getCompanyUnits(Context ctx, String cuid, String LongNumber) throws BOSException {
		String sql = "select fid from T_ORG_Company where fid <> '"+cuid+"' and flongnumber like '"+LongNumber+"%' ";
		IRowSet rs = DbUtil.executeQuery(ctx, sql);
		List<String> list = new ArrayList<String>();
		try {
			while(rs.next()){
				list.add(rs.getString("fid"));
			}
			String[] companyUnits = list.toArray(new String[list.size()]);
			return companyUnits;
		} catch (SQLException e) {
			e.printStackTrace();
			return new String[]{};
		}
	}


	/**
	 * @param ctx
	 * @param cuid
	 * @return 获取其他管理单元
	 * @throws BOSException
	 */
	public static String[] getOtherCuid(Context ctx,String cuid,String LongNumber) throws BOSException {
		String sql = "select fid from T_ORG_CtrlUnit where fid <> '"+cuid+"' and flongnumber like '"+LongNumber+"%' ";
		IRowSet rs = DbUtil.executeQuery(ctx, sql);
		List<String> list = new ArrayList<String>();
		try {
			while(rs.next()){
				list.add(rs.getString("fid"));
			}
			//添加自己
			list.add(cuid);
			//转为Array
			String[] CtrlUnitS = list.toArray(new String[list.size()]);
			return CtrlUnitS;
		} catch (SQLException e) {
			e.printStackTrace();
			return new String[]{};
		}
	}



	/**
	 * @param ctx
	 * @param pk 客户/供应商ID
	 * @param companyNumber 财务组织编码
	 * @param IBaseData 客户/供应商接口 
	 * @param assitDataEnum 公司枚举
	 * @throws Exception 分配其他管理单元和下级组织
	 */
	public static void batchAssign(Context ctx,IObjectPK pk, String companyNumber,IDataBaseD IBaseData,Object assitDataEnum,String _logId) throws Exception{
		if (pk == null) {
			return;
		}
		//传入公司编码
		CompanyOrgUnitInfo companyOrgUnitInfo = CompanyOrgUnitFactory.getLocalInstance(ctx).getCompanyOrgUnitCollection("where number = '"+companyNumber+"'").get(0);
		//传入管理单元
		String cuid = companyOrgUnitInfo.getCU().getId().toString();
		//当前基础资料所在管理单元
		String currentCUid = ContextUtil.getCurrentCtrlUnit(ctx).getId().toString();
		//需分配的基础资料ID
		String[] ids = new String[]{pk.toString()};
		//参数类型
		Class[] parameterTypes = { 
				String.class, 
				String[].class,
				String[].class,
				HashSet.class
		};
		//需分配的管理单元
		String[] otherCuid = getOtherCuid(ctx,cuid,companyOrgUnitInfo.getLongNumber());
		//需分配的财务组织单元
		String[] companyUnits = getCompanyUnits(ctx,companyOrgUnitInfo.getId().toString(),companyOrgUnitInfo.getLongNumber());
	
        MyLogUtil.write("开始分配",_logId);
		//分配到管理单元
		for(int j=0;j<ids.length;j++){
			
			try {
				for (int i = 0; i < otherCuid.length; i++) {
					SupplierFactory.getLocalInstance(ctx).assign(
							new ObjectUuidPK(BOSUuid.read(cuid)),
							new ObjectUuidPK(BOSUuid.read(ids[j])),
							new ObjectUuidPK(BOSUuid.read(otherCuid[i])));
				}
			} catch (Exception e) {
				throw new Exception("分配新增供应商至管理单元失败");
			}
			
	    }
		//分配到财务组织
		for(int j=0;j<ids.length;j++){
		
		try {
			for (int i = 0; i < companyUnits.length; i++) {
				SupplierFactory.getLocalInstance(ctx).assign(
						new ObjectUuidPK(BOSUuid.read(cuid)),
						new ObjectUuidPK(BOSUuid.read(ids[j])),
						new ObjectUuidPK(BOSUuid.read(companyUnits[i])));
			}
		} catch (Exception e) {
			throw new Exception("分配新增供应商至财务组织失败");
		}
		
		}
		MyLogUtil.write("分配结束",_logId);
		/*
		if ( !cuid.equals(currentCUid) ) {
			Method batchAssign2 = IBaseData.getClass().getMethod("batchAssign2", parameterTypes);
			batchAssign2.invoke(IBaseData, new Object[] { currentCUid, ids,otherCuid,new HashSet() });
		}
		*/
		
		/*
		//分配
		HashSet hashSet = new HashSet();
		hashSet.add(assitDataEnum);
    	if (companyUnits.length > 0) {
			Method batchAssignAssist = IBaseData.getClass().getMethod("batchAssignAssist", parameterTypes);
			batchAssignAssist.invoke(IBaseData, new Object[] { currentCUid, ids,companyUnits,hashSet });
		}
		*/
		

		
		
	}
}
