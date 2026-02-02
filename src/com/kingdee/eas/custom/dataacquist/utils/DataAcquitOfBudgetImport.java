package com.kingdee.eas.custom.dataacquist.utils;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Map;
import java.util.Set;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.eas.basedata.assistant.PeriodCollection;
import com.kingdee.eas.basedata.assistant.PeriodFactory;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitCollection;
import com.kingdee.eas.basedata.org.CompanyOrgUnitFactory;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteEntryCollection;
import com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteEntryInfo;
import com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteExcuteEntryCollection;
import com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteExcuteEntryInfo;
import com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteFactory;
import com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteInfo;
import com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecute;
import com.kingdee.eas.custom.dataacquist.bill.app.ProjectTypeEnum;
import com.kingdee.eas.fi.cas.utils.CASWebHelper;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.ICoreBase;
import com.kingdee.eas.tools.datatask.AbstractDataTransmission;
import com.kingdee.eas.tools.datatask.core.TaskExternalException;
import com.kingdee.eas.tools.datatask.runtime.DataToken;
import com.kingdee.util.TypeConversionUtils;

public class DataAcquitOfBudgetImport extends AbstractDataTransmission {
	private static Logger logger = Logger
			.getLogger(AbstractDataTransmission.class.getName());
	private SimpleDateFormat sdf = new SimpleDateFormat("yyyyMM");
	private SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
	private Set<String> hasExistSet = null;
	private Map companyMap;
	private Map periodMap;
	

	@Override
	protected ICoreBase getController(Context ctx) throws TaskExternalException {
		try {
			return BudgetAndExecuteFactory.getLocalInstance(ctx);
		} catch (BOSException e) {
			throw new TaskExternalException(e.getMessage());
		}
	}

	public DataAcquitOfBudgetImport() {
		this.companyMap = new HashMap();
		this.periodMap = new HashMap();
	}


	@Override
	public CoreBaseInfo transmit(Hashtable hsDataList, Context ctx)
			throws TaskExternalException {
		BudgetAndExecuteInfo info = new BudgetAndExecuteInfo();
		hasExistSet = new HashSet<String>();
		for (int t = 0; t < hsDataList.size(); ++t) {
			
			
			Hashtable hsData = (Hashtable) hsDataList.get(new Integer(t));

			if (t == 0) {
				Object data = null;
				data = getData(hsData, "FCompany_number");
				// String companyNumber = data.toString().trim();
				String companyId = null;
				if ((data != null) && (data.toString().trim().length() > 0)) {
					if (this.companyMap.containsKey(data.toString().trim())) {
						info.setCompany((CompanyOrgUnitInfo) this.companyMap.get(data
								.toString().trim()));
					} else {
						EntityViewInfo view = new EntityViewInfo();
						FilterInfo filter = new FilterInfo();
						filter.getFilterItems().add(
								new FilterItemInfo("number", data.toString().trim()));
						view.setFilter(filter);
						CompanyOrgUnitCollection companyCol = null;
						try {
							companyCol = CompanyOrgUnitFactory.getLocalInstance(ctx)
									.getCompanyOrgUnitCollection(view);
						} catch (BOSException e) {
							logger.error(e.getMessage(), e);
						}
						if ((companyCol == null) || (companyCol.size() < 1)) {
							throw new TaskExternalException("该公司编码:" + data
									+ "不存在，请检查。");
						}
						this.companyMap.put(data.toString().trim(), companyCol.get(0));
						info.setCompany(companyCol.get(0));
						companyId = companyCol.get(0).getId().toString();
					}

				} else {
					throw new TaskExternalException("公司编码为必录项，请检查!");
				}
				 try
			        {
			          boolean isPermission = CASWebHelper.hasFunctionPermission(ctx, ctx.getCaller(), new ObjectUuidPK(companyId), "budgetExcute_import");

			          if (!(isPermission))
			          {
			            throw new TaskExternalException(data + "没有项目预算执行情况表单导入权限！");
			          }
			        }
			        catch (EASBizException e) {
			          e.printStackTrace();
			        }
			        catch (BOSException e) {
			          e.printStackTrace();
			        }
//				data = hsData.get("FProjectType");
			        data = getData(hsData, "FProjectType");
				if ((data != null) && (data.toString().trim().length() > 0)) {
					ProjectTypeEnum projectType = DataAcquitUtils
							.parseProjectTypeByAlias(data.toString().trim());
					if (projectType == null) {
						throw new TaskExternalException("项目类型只能填写"
								+ DataAcquitUtils.outStringProjectType());
					}
					info.setProjectType(projectType);
				} else {
					throw new TaskExternalException("项目类型为必录项，请检查!");
				}

				data = getData(hsData, "FProjectNum");
				if ((data != null) && (data.toString().trim().length() > 0)) {
					info.setProjectNum(data.toString().trim());
				} else {
					throw new TaskExternalException("项目编码为必录项，请检查!");
				}

				data = getData(hsData, "FProjectName");
				if ((data != null) && (data.toString().trim().length() > 0)) {
					info.setProjectName(data.toString().trim());
				}
			}
			genBudgetEntrys(hsData, info, ctx);
			genExcuteEntrys(hsData, info, ctx);
			
		}
		return info;
	}

//	private CoreBaseInfo parseData(Hashtable hsData, BudgetAndExecuteInfo info,
//			Context ctx) throws TaskExternalException {
//		
//		
//		return info;
//	}

	private void genBudgetEntrys(Hashtable hsData, BudgetAndExecuteInfo info,
			Context ctx) throws TaskExternalException {
		// TODO Auto-generated method stub
		BudgetAndExecuteEntryInfo entry = new BudgetAndExecuteEntryInfo();
		Object data = null;
		String year = null;
		data = getData(hsData, "FEntrys_budgetYear");
		if ((data != null) && (data.toString().trim().length() > 0)) {
			year = data.toString().trim();
			entry.setBudgetYear(year);
		} else {
			throw new TaskExternalException("预算年度为必录项，请检查!");
		}

		data = getData(hsData, "FEntrys_beginYearBudget");
		if ((data != null) && (data.toString().trim().length() > 0)) {
			entry.setBeginYearBudget(new BigDecimal(data.toString().trim()));
		} else {
			throw new TaskExternalException("年初预算为必录项，请检查!");
		}
		info.getEntrys().add(entry);
	}

	private void genExcuteEntrys(Hashtable hsData, BudgetAndExecuteInfo info,
			Context ctx) throws TaskExternalException {
		// TODO Auto-generated method stub
		BudgetAndExecuteExcuteEntryInfo entry = new BudgetAndExecuteExcuteEntryInfo();
		Object data = null;
		String periodStr = null;
		data = getData(hsData, "FExcuteEntrys_period");
		if ((data != null) && (data.toString().trim().length() > 0)) {
			periodStr = data.toString().trim();
			
			if (this.periodMap.containsKey(periodStr)) {
				entry.setPeriodInfo((PeriodInfo)this.periodMap.get(periodStr));
			} else {
				EntityViewInfo view = new EntityViewInfo();
				FilterInfo filter = new FilterInfo();
				filter.getFilterItems().add(
						new FilterItemInfo("number", periodStr));
				view.setFilter(filter);
				PeriodCollection periodCol = null;
				try {
					periodCol = PeriodFactory.getLocalInstance(ctx)
							.getPeriodCollection(view);
				} catch (BOSException e) {
					logger.error(e.getMessage(), e);
				}
				if ((periodCol == null) || (periodCol.size() < 1)) {
					throw new TaskExternalException("填报期间:" + periodStr
							+ "格式错误（如202501）或者基础数据会计期间未维护，请检查。");
				}
				this.periodMap.put(periodStr, periodCol.get(0));
				entry.setPeriodInfo(periodCol.get(0));
			}
			entry.setPeriod(periodStr);
		} else {
			throw new TaskExternalException("填报期间为必录项，请检查!");
		}
		if (this.hasExistSet.contains(periodStr)) {
			throw new TaskExternalException("本次导入数据中" + periodStr +"填报期间在同一个笔项目预算中存在重复，请检查!");
		} else {
			this.hasExistSet.add(periodStr);
		}
		
		boolean isFinalAccount = false;
		data = getData(hsData, "FExcuteEntrys_finalAccount");
		if ((data != null) && (data.toString().trim().length() > 0)) {
			if (!"是".equals(data.toString().trim())
					&& !"否".equals(data.toString().trim())) {
				throw new TaskExternalException("是否决算填写是/否");
			}
			isFinalAccount = "是".equals(data.toString().trim());
			entry.setFinalAccount(isFinalAccount);
		} else {
			throw new TaskExternalException("是否决算为必录项，请检查!");
		}

		

		 if (isFinalAccount) {
			 data = getData(hsData, "FExcuteEntrys_finalAccountDate");
				if ((data != null) && (data.toString().trim().length() > 0)) {
					try {
						sdf1.parse(data.toString());
					} catch (ParseException e) {
						throw new TaskExternalException("决算时间格式1900-01-01，请检查!");
					}
					entry.setFinalAccountDate(TypeConversionUtils.objToUtilDate(data));
				} else  {
					throw new TaskExternalException("决算时间为必录项，请检查!");
				}
				
				data = getData(hsData, "FExcuteEntrys_finalAccountAmt");
				if ((data != null) && (data.toString().trim().length() > 0)) {
					entry.setFinalAccountAmt(new BigDecimal(data.toString().trim()));
				} else {
					throw new TaskExternalException("决算金额为必录项，请检查!");
				}
		 }

		data = getData(hsData, "FExcuteEntrys_ctAmt");
		if ((data != null) && (data.toString().trim().length() > 0)) {
			entry.setCtAmt(new BigDecimal(data.toString().trim()));
		} else {
			throw new TaskExternalException("合同累计签约金额为必录项，请检查!");
		}

		data = getData(hsData, "FExcuteEntrys_payAmt");
		if ((data != null) && (data.toString().trim().length() > 0)) {
			entry.setPayAmt(new BigDecimal(data.toString().trim()));
		} else {
			throw new TaskExternalException("项目累计支付金额为必录项，请检查!");
		}

		info.getExcuteEntrys().add(entry);
	}

	@Override
	public void submit(CoreBaseInfo billInfo, Context ctx)
			throws TaskExternalException {
		BudgetAndExecuteInfo info = (BudgetAndExecuteInfo) billInfo;

		IBudgetAndExecute instance = (IBudgetAndExecute) getController(ctx);
		String oql = "where company.id = '"
				+ info.getCompany().getId().toString() + "'"
				+ " and projectType = '" + info.getProjectType().getValue()
				+ "'" + " and projectNum = '" + info.getProjectNum() + "'";
		BudgetAndExecuteInfo info2 = null;
		try {
			info2 = instance.getBudgetAndExecuteCollection(oql).get(0);
		} catch (BOSException e) {
			throw new TaskExternalException(e.getMessage());
		}

		try {
			if (info2 == null) {
				instance.addnew(info);
			} else {
				// 预算明细
				int count = info2.getEntrys().size();
				BudgetAndExecuteEntryCollection entrys2 = info2.getEntrys();
				Set<String> hasExistYear = new HashSet<String>();
				Set<String> allYear = new HashSet<String>();
				for (int i = 0; i < count; i++) {
					hasExistYear.add(entrys2.get(i).getBudgetYear());
					allYear.add(entrys2.get(i).getBudgetYear());
				}
				for (int i = 0; i < info.getEntrys().size(); i++) {
					BudgetAndExecuteEntryInfo tempEntryInfo = info.getEntrys()
					.get(i);
					allYear.add(tempEntryInfo.getBudgetYear());
					//如果存在预算年度，则不新增，跳过
					if (hasExistYear.contains(tempEntryInfo.getBudgetYear())) {
//						throw new TaskExternalException("本次导入数据里存在"
//								+ info.getCompany().getNumber() + "组织"
//								+ info.getProjectType().getAlias() + "类的"
//								+ info.getProjectNum() + "项目在"
//								+ tempEntryInfo.getBudgetYear()
//								+ "年的预算！");
						continue;
					} 
					tempEntryInfo.setSeq(count + 1);
					count++;
					info2.getEntrys().add(tempEntryInfo);
				}
//				info2.getEntrys().addCollection(info.getEntrys());

				// 执行情况明细
				BudgetAndExecuteExcuteEntryCollection entrys3 = info2.getExcuteEntrys();
				//填报期间
				Set<String> hasExistPeriod = new HashSet<String>();
				count = info2.getExcuteEntrys().size();
				//决算次数
				int finalAccountCount = 0;
				for (int i = 0; i < count; i++) {
					hasExistPeriod.add(entrys3.get(i).getPeriod());
					if (entrys3.get(i).isFinalAccount()) {
						//历史已经存在的决算次数
						finalAccountCount++;
					}
				}
				for (int i = 0; i < info.getExcuteEntrys().size(); i++) {
					BudgetAndExecuteExcuteEntryInfo tempEntryInfo = info.getExcuteEntrys()
					.get(i);
					if (hasExistPeriod.contains(tempEntryInfo.getPeriod())) {
						throw new TaskExternalException("本次导入数据中，"
								+ info.getCompany().getNumber() + "组织"
								+ info.getProjectType().getAlias() + "类的"
								+ info.getProjectNum() + "项目已经填报了"
								+ tempEntryInfo.getPeriod()
								+ "的执行情况！");
					}
					//判断是否存在该年的预算
					if (!allYear.contains(String.valueOf(tempEntryInfo.getPeriodInfo().getPeriodYear()))) {
						throw new TaskExternalException("本次导入数据中，"
								+ info.getCompany().getNumber() + "组织下，"
								+ info.getProjectType().getAlias() + "类别的的"
								+ info.getProjectNum() + "项目在"
								+ tempEntryInfo.getPeriod()
								+ "填报期间未做" + String.valueOf(tempEntryInfo.getPeriodInfo().getPeriodYear()) +"年度的年初预算！");
					}
					if (tempEntryInfo.isFinalAccount()) {
						//本次导入的决算次数
						finalAccountCount++;
					}
					tempEntryInfo.setSeq(count + 1);
					count++;
				}
				if (finalAccountCount > 1) {
					throw new TaskExternalException(info.getCompany().getNumber() + "组织下，"
							+ info.getProjectType().getAlias() + "类别的的"
							+ info.getProjectNum() + "项目决算存在" + finalAccountCount + "次");
				}
				info2.getExcuteEntrys().addCollection(info.getExcuteEntrys());
				instance.save(info2);
			}
		} catch (Exception e) {
			throw new TaskExternalException(e.getMessage());
		}
	}

	private Object getData(Hashtable hsData, String fieldName) {
		Object data = null;
		if (hsData.get(fieldName) != null)
			data = ((DataToken) hsData.get(fieldName)).data;
//			data = hsData.get(fieldName);
		return data;
	}

	@Override
	public boolean isSameBlock(Hashtable firstTable, Hashtable currentTable) {
		boolean isSame = false;
		if (firstTable != null && currentTable != null) {
			String firstPK = firstTable.get("FCompany_number") + "_"
					+ firstTable.get("FProjectType") + "_"
					+ firstTable.get("FProjectNum");
			String currentPK = currentTable.get("FCompany_number") + "_"
					+ currentTable.get("FProjectType") + "_"
					+ currentTable.get("FProjectNum");
			if ((firstPK.isEmpty()) && (currentPK.isEmpty()))
				isSame = false;
			else if (firstPK.equals(currentPK)) {
				isSame = true;
			}
		}
		return isSame;
	}

	@Override
	public boolean isSameBlock(Map firstData, Map currentData) {
		// TODO Auto-generated method stub
		boolean rs = isSameBlock(convertMap(firstData), convertMap(currentData));
		return rs;
	}
	
	@Override
	public int getSubmitType() {
		// TODO Auto-generated method stub
		return 1;
	}

}
