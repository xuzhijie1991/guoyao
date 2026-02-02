package com.kingdee.eas.custom.gl.cf.facade;

import java.sql.SQLException;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.sql.ParserException;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.cf.AccruedInterestFactory;
import com.kingdee.eas.custom.gl.cf.AccruedInterestInfo;
import com.kingdee.eas.custom.gl.cf.basedata.ActProTemplateMappingCompany;
import com.kingdee.eas.custom.gl.cf.basedata.ActProTemplateMappingCompanyCollection;
import com.kingdee.eas.custom.gl.cf.basedata.ActProTemplateMappingCompanyFactory;
import com.kingdee.eas.custom.gl.cf.basedata.ActProTemplateMappingCompanyInfo;
import com.kingdee.eas.custom.gl.cf.utils.FacadeBaseHelper;
import com.kingdee.eas.custom.gl.ebd.basedata.ExpenseTypeAccountMappingCollection;
import com.kingdee.eas.custom.gl.ebd.basedata.ExpenseTypeAccountMappingFactory;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.NumericExceptionSubItem;

public class AccruedInterestFacadeHelper extends FacadeBaseHelper{
	public void accruedInterestFacade(Context ctx) throws EASBizException, BOSException {
		// TODO Auto-generated method stub
		generateVoucherTemp(ctx, "loanKind = '股东借款'");
		generateVoucherTemp(ctx, "loanKind <> '股东借款'");
	}

	
	
	@Override
	public BOSObjectType getBosType() {
		// TODO Auto-generated method stub
		return new AccruedInterestInfo().getBOSType();
	}

	@Override
	public String getSuffix() {
		// TODO Auto-generated method stub
		return "应计会计利息";
	}

	@Override
	public String getTableName() {
		// TODO Auto-generated method stub
		return "T_CF_AccruedInterest";
	}


	public String getDefaultTemplateNum(Context ctx, String billId) {
		
		try {
			AccruedInterestInfo interestInfo = AccruedInterestFactory.getLocalInstance(ctx).getAccruedInterestCollection("select company.id where id = '" + billId +"'").get(0);
			BOSUuid companyId = interestInfo.getCompany().getId();
			String sql = "/*dialect*/select c.fnumber number from T_BAS_ActPTMC a " + 
			"left join T_BAS_ActPTMCE b " + 
			"on a.fid = b.fparentid " + 
			"left join T_BAS_PrefabricatedCertMapping c " + 
			"on a.FTemplateID = c.fid " + 
			"where c.FDESCRIPTION_l2  = '金蝶系统_应计会计利息'  " + 
			"and b.FCompanyID = '" + companyId + "' and b.FDisable = 0";
		IRowSet rowSet = DbUtil.executeQuery(ctx, sql);
			while (rowSet.next()) {
				return rowSet.getString("number");
			}
		} catch (SQLException e1) {
			return "accruedInterest_Exception";
		} catch (BOSException e) {
			return "accruedInterest_Exception";
		}
		return "accruedInterest";
//			String entryFilterString = " EntryWhere company.id = '" + companyId +"' and disable = 0 ON Entry ";
//			EntityViewInfo entityViewInfo = new EntityViewInfo();
//			FilterInfo filter = new FilterInfo();
//			filter.getFilterItems().add(new FilterItemInfo("template.description", "金蝶系统_应计会计利息", CompareType.EQUALS));
//			entityViewInfo.setFilter(filter );
//			//表头过滤+单据类型分录过滤+费用明细分录过滤
//			EntityViewInfo actualEntityViewInfo = new EntityViewInfo("select template.number "+entityViewInfo.toString() + entryFilterString);
//			//获取符合默认值条件的费用分录映射数据
//			ActProTemplateMappingCompanyInfo billInfo = ActProTemplateMappingCompanyFactory.getLocalInstance(ctx).getActProTemplateMappingCompanyCollection(actualEntityViewInfo).get(0);
//			if (billInfo == null || billInfo.getTemplate() == null || billInfo.getEntry() == null || billInfo.getEntry().size() == 0) {
//				return "accruedInterest";
//			} else {
//				return billInfo.getTemplate().getNumber();
//			}
//		} catch (BOSException e) {
//			return "accruedInterest_Exception";
//		} catch (ParserException e) {
//			return "accruedInterest_Exception";
//		}
		
	}
		
}
