package com.kingdee.eas.custom.dataacquist.bill.app;

import org.apache.log4j.Logger;
import javax.ejb.*;
import java.rmi.RemoteException;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import com.kingdee.bos.*;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.metadata.IMetaDataPK;
import com.kingdee.bos.metadata.rule.RuleExecutor;
import com.kingdee.bos.metadata.MetaDataPK; //import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.framework.ejb.AbstractEntityControllerBean;
import com.kingdee.bos.framework.ejb.AbstractBizControllerBean; //import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.IObjectCollection;
import com.kingdee.bos.service.ServiceContext;
import com.kingdee.bos.service.IServiceContext;

import com.kingdee.eas.framework.app.CoreBillBaseControllerBean;
import com.kingdee.eas.framework.SystemEnum;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.framework.ObjectBaseCollection;
import java.lang.String;
import java.math.BigDecimal;

import com.kingdee.eas.framework.CoreBillBaseCollection;
import com.kingdee.eas.base.codingrule.CodingRuleManagerFactory;
import com.kingdee.eas.base.codingrule.ICodingRuleManager;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteEntryCollection;
import com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteEntryInfo;
import com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteExcuteEntryCollection;
import com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteExcuteEntryInfo;
import com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteFactory;
import com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteInfo;
import com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecute;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.tools.datatask.core.TaskExternalException;
import com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteCollection;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.util.StringUtils;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class BudgetAndExecuteControllerBean extends
		AbstractBudgetAndExecuteControllerBean {
	private static Logger logger = Logger
			.getLogger("com.kingdee.eas.custom.dataacquist.bill.app.BudgetAndExecuteControllerBean");

	@Override
	protected IObjectPK _addnew(Context ctx, IObjectValue model)
			throws BOSException, EASBizException {
		// TODO Auto-generated method stub
		BudgetAndExecuteInfo billInfo = (BudgetAndExecuteInfo) model;
		checkBaseData(billInfo, ctx);
		billInfo.setBizDate(new Date());
		BudgetAndExecuteEntryCollection entrys = billInfo.getEntrys();
		for (int i = 0; i < entrys.size(); i++) {
			BudgetAndExecuteEntryInfo entryInfo = entrys.get(i);
			if (entryInfo.getDate() == null) {
				entryInfo.setDate(new Date());
			}
		}
		return super._addnew(ctx, model);
	}

	@Override
	protected IObjectPK _save(Context ctx, IObjectValue model)
			throws BOSException, EASBizException {
		BudgetAndExecuteInfo billInfo = (BudgetAndExecuteInfo) model;
		checkBaseData(billInfo, ctx);
		initDataAfterSaveOrSubmit(billInfo, ctx);

		return super._save(ctx, model);
	}

	@Override
	protected IObjectPK _submit(Context ctx, IObjectValue model)
			throws BOSException, EASBizException {
		// TODO Auto-generated method stub
		BudgetAndExecuteInfo billInfo = (BudgetAndExecuteInfo) model;
		checkBaseData(billInfo, ctx);
		initDataAfterSaveOrSubmit(billInfo, ctx);
		return super._submit(ctx, model);
	}

	private void initDataAfterSaveOrSubmit(BudgetAndExecuteInfo billInfo,
			Context ctx) throws BOSException {
		if (billInfo.getId() == null) {
			//直接新增
			return;
		}
		IBudgetAndExecute localInstance = BudgetAndExecuteFactory
				.getLocalInstance(ctx);
		BudgetAndExecuteInfo executeInfo = localInstance
				.getBudgetAndExecuteCollection(
						"select entrys.id where id = '"
								+ billInfo.getId().toString() + "'").get(0);

		if (executeInfo != null) {
			BudgetAndExecuteEntryCollection entrys2 = executeInfo.getEntrys();
			Set<String> hashExist = new HashSet<String>();
			for (int i = 0; i < entrys2.size(); i++) {
				hashExist.add(entrys2.get(i).getId().toString());
			}
			BudgetAndExecuteEntryCollection entrys = billInfo.getEntrys();
			for (int i = 0; i < entrys.size(); i++) {
				BudgetAndExecuteEntryInfo entryInfo = entrys.get(i);
				if (entryInfo.getId() == null
						|| !hashExist.contains(entryInfo.getId().toString())) {
					// 新增的明细行
					if (entryInfo.getDate() == null) {
						entryInfo.setDate(new Date());
					}
				}
			}
		}
	}

	private void checkBaseData(BudgetAndExecuteInfo billInfo, Context ctx)
			throws EASBizException, BOSException {
		CompanyOrgUnitInfo company = billInfo.getCompany();
		String number = billInfo.getNumber();
		if (company == null) {
			throw new EASBizException(new NumericExceptionSubItem("", "医院为必填项"));
		}
		String companyId = company.getId().toString();
		if (StringUtils.isEmpty(number)) {
			ICodingRuleManager iCodingRuleManager = CodingRuleManagerFactory
					.getLocalInstance(ctx);
			if (iCodingRuleManager.isExist(billInfo, companyId)) {
				billInfo.setNumber(iCodingRuleManager.getNumber(billInfo,
						companyId));
			} else {
				throw new EASBizException(new NumericExceptionSubItem("",
						"该单据未配置编码规则，请联系管理员"));
			}
		}
		ProjectTypeEnum projectType = billInfo.getProjectType();
		if (projectType == null) {
			throw new EASBizException(new NumericExceptionSubItem("", "项目类型为必填项"));
		}
		String projectNum = billInfo.getProjectNum();
		if (StringUtils.isEmpty(projectNum)) {
			throw new EASBizException(new NumericExceptionSubItem("", "项目编码为必填项"));
		}
		
		
		String oql = "where company.id = '"
				+ company.getId().toString() + "'"
				+ " and projectType = '" + projectType.getValue()
				+ "'" + " and projectNum = '" + projectNum.trim() + "'";
		if (billInfo.getId() != null) {
			oql += " and id != '" + billInfo.getId().toString() + "'";
		}
		BudgetAndExecuteInfo info2 = BudgetAndExecuteFactory.getLocalInstance(ctx).getBudgetAndExecuteCollection(oql).get(0);
		if (info2 != null) {
			throw new EASBizException(new NumericExceptionSubItem("", company.getNumber() + "公司已经存在" + projectType.getAlias() + "类型项目编码为" + projectNum + "的预算采集"));
		}
		
		BudgetAndExecuteEntryCollection entrys = billInfo.getEntrys();
//		entrys.sort("date");
		for (int i = 0; i < entrys.size(); i++) {
			BudgetAndExecuteEntryInfo budgetEntryInfo = entrys.get(i);
			String budgetYear = budgetEntryInfo.getBudgetYear();
			if (StringUtils.isEmpty(budgetYear)) {
				throw new EASBizException(new NumericExceptionSubItem("", "预算年度为必填项"));
			}
			BigDecimal beginYearBudget = budgetEntryInfo.getBeginYearBudget();
			if (beginYearBudget == null || beginYearBudget.compareTo(BigDecimal.ZERO) == 0) {
				throw new EASBizException(new NumericExceptionSubItem("", "年度预算金额为必填项"));
			}
		}
		
		BudgetAndExecuteExcuteEntryCollection excuteEntrys = billInfo.getExcuteEntrys();
		int finalAccountCount = 0;
		BigDecimal finalAccountTotalAmt = null;
		for (int i = 0; i < excuteEntrys.size(); i++) {
			BudgetAndExecuteExcuteEntryInfo excuteEntryInfo = excuteEntrys.get(i);
			String period = excuteEntryInfo.getPeriod();
			if (StringUtils.isEmpty(period)) {
				throw new EASBizException(new NumericExceptionSubItem("", "填报期间为必填项"));
			}
			boolean isFinalAccount = excuteEntryInfo.isFinalAccount();
			if (isFinalAccount) {
				//如果决算
				BigDecimal finalAccountAmt = excuteEntryInfo.getFinalAccountAmt();
				if (finalAccountAmt == null || finalAccountAmt.compareTo(BigDecimal.ZERO) == 0) {
					throw new EASBizException(new NumericExceptionSubItem("", "决算金额为必填项"));
				}
				Date finalAccountDate = excuteEntryInfo.getFinalAccountDate();
				if (finalAccountDate == null) {
					throw new EASBizException(new NumericExceptionSubItem("", "决算时间为必填项"));
				}
				finalAccountCount++;
			}
		}
		if (finalAccountCount > 1) {
			throw new EASBizException(new NumericExceptionSubItem("", "决算存在" + finalAccountCount + "次"));
		}
	}
}