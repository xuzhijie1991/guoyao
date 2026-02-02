package com.kingdee.eas.custom.bills.app;

import org.apache.log4j.Logger;
import javax.ejb.*;
import java.rmi.RemoteException;
import java.sql.SQLException;
import java.util.HashMap;

import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.*;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.bos.metadata.IMetaDataPK;
import com.kingdee.bos.metadata.rule.RuleExecutor;
import com.kingdee.bos.metadata.MetaDataPK;
import com.kingdee.bos.orm.ORMCoreException;
//import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.framework.ejb.AbstractEntityControllerBean;
import com.kingdee.bos.framework.ejb.AbstractBizControllerBean;
//import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.IObjectCollection;
import com.kingdee.bos.service.ServiceContext;
import com.kingdee.bos.service.IServiceContext;
import com.kingdee.eas.base.dap.DAPAssistant;
import com.kingdee.eas.basedata.master.account.AccountViewInfo;
import com.kingdee.eas.basedata.master.auxacct.AssistantHGInfo;
import com.kingdee.eas.basedata.master.auxacct.AsstActTypeInfo;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.businessbills.ActProVoucherEntryCollection;
import com.kingdee.eas.custom.businessbills.ActProVoucherEntryFactory;
import com.kingdee.eas.custom.businessbills.ActProVoucherEntryInfo;
import com.kingdee.eas.custom.gl.bizupdate.utils.DebitMappingUtil;
import com.kingdee.eas.custom.gl.bizupdate.utils.ProVoucherTransUtil;
import com.kingdee.eas.custom.gl.dei.tool.CommonUtilFacadeFactory;
import com.kingdee.eas.custom.util.RedisUtil;
import com.kingdee.eas.fm.common.FMIsqlFacadeFactory;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.tm.im.MakeInvoiceInfo;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.StringUtils;

import java.lang.String;

public class IncomeConfirmCacheTaskFacadeControllerBean extends AbstractIncomeConfirmCacheTaskFacadeControllerBean
{
	private static Logger logger =
		Logger.getLogger("com.kingdee.eas.custom.bills.app.IncomeConfirmCacheTaskFacadeControllerBean");
	protected String _taskCache(Context ctx)throws BOSException
	{
		String result = "缓存收入确认核算信息成功";
		try {
			//缓存  每个公司收入确认预制凭证 最新那个月的核算组合的数据
			String sql = "/*dialect*/ SELECT fid FROM(" +
			"	SELECT CFCompanyID, MAX(DATEPART(YEAR, CFVoucherDate) * 100 + DATEPART(MONTH, CFVoucherDate)) AS max_month" +
			"	FROM CT_BUS_ActProVoucher" +
			"	WHERE CFEvent LIKE '%收入确认%' "+
			"	GROUP BY CFCompanyID"+
			"	) AS subquery"+
			" JOIN CT_BUS_ActProVoucher t ON subquery.CFCompanyID = t.CFCompanyID" +
			" AND (DATEPART(YEAR, t.CFVoucherDate) * 100 + DATEPART(MONTH, t.CFVoucherDate)) = subquery.max_month" +
			" WHERE CFEvent LIKE '%收入确认%'  "+
			" ORDER BY t.CFCompanyID, t.CFVoucherDate";
			IRowSet rs = FMIsqlFacadeFactory.getLocalInstance(ctx).executeQuery(sql, null);
			//公司数量较少，直接按公司收入确认类型进行缓存
			while(rs.next()){
				String oql = "select asstActTypeID1,asstActTypeID2,account,asstAccount1.*,asstAccount2.* where parent in ('"+ rs.getString("fid") +"')";
				CoreBaseCollection proVoucherEntrycol = ActProVoucherEntryFactory.getLocalInstance(ctx).getCollection(oql);
				for(int i = 0; i < proVoucherEntrycol.size(); i++){
					ActProVoucherEntryInfo info = (ActProVoucherEntryInfo)proVoucherEntrycol.get(i);
					AccountViewInfo accountViewInfo = info.getAccount();
					AsstActTypeInfo asstActTypeInfo1 = info.getAsstAccount1();
					AsstActTypeInfo asstActTypeInfo2 = info.getAsstAccount2();
					String id1 = info.getAsstActTypeID1();
					String id2 = info.getAsstActTypeID2();
					com.kingdee.eas.custom.gl.bizupdate.utils.ProVoucherTransUtil.getAssistantHGProToVoucher(ctx, id1, id2, asstActTypeInfo1, asstActTypeInfo2, accountViewInfo);				    						
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			result  = e.getMessage();
		}
		return result;
	}


	@Override
	protected void _debitMappingCache(Context ctx, IObjectValue model)
	throws BOSException {
		System.out.println("_debitMappingCache:");
		//更新销项对应借方科目及横表
		DebitMappingUtil.saveMapping(ctx, model, true);    	
	}


	/* 
	 * 
	 */
	@Override
	protected String _debitMappingCheck(Context ctx,String offset,boolean isForceUpdate) throws BOSException {
		String result = "销项数据借方科目映射数据检查及修复";
		try {
			if (StringUtils.isEmpty(offset)) {
				offset = "45";
			}
			//缓存  每个公司收入确认预制凭证 最新那个月的核算组合的数据
			String sql = "/*dialect*/ SELECT  M.FID FROM  T_IM_MakeInvoice M INNER JOIN T_IM_MakeInvoiceEntry E ON E.FMAKEINVOICEID  = M.FID  where  M.finvoiceDate  >= getDate()-"+offset+"  AND M.FISVOUCHERED = 0 AND E.CFBizType IS NOT NULL and  E.CFBizType <> '经营性租赁'";
			if (!isForceUpdate) {
				sql+=" AND ( E.CFAssisHGid is null  or CFDebitaccountID is null) ";
			}else{
				DebitMappingUtil.init();
			}
			IRowSet rs = FMIsqlFacadeFactory.getLocalInstance(ctx).executeQuery(sql, null);
			//公司数量较少，直接按公司收入确认类型进行缓存
			while(rs.next()){
				MakeInvoiceInfo makeInvoiceInfo = com.kingdee.eas.tm.im.MakeInvoiceFactory.getLocalInstance(ctx).getMakeInvoiceInfo("select *,entries.* where id = '"+rs.getString("fid")+"'");
				DebitMappingUtil.saveMapping(ctx, makeInvoiceInfo, true);   
			}
		} catch (Exception e) {
			e.printStackTrace();
			result  = e.getMessage();
		}
		return result;
	}
}