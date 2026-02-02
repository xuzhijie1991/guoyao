package com.kingdee.eas.custom.dataacquist.utils;

import java.math.BigDecimal;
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
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.basedata.org.CompanyOrgUnitCollection;
import com.kingdee.eas.basedata.org.CompanyOrgUnitFactory;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteEntryFactory;
import com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteEntryInfo;
import com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteFactory;
import com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteInfo;
import com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecute;
import com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecuteEntry;
import com.kingdee.eas.custom.dataacquist.bill.app.ProjectTypeEnum;
import com.kingdee.eas.fi.cas.utils.CASWebHelper;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.ICoreBase;
import com.kingdee.eas.tools.datatask.AbstractDataTransmission;
import com.kingdee.eas.tools.datatask.core.TaskExternalException;
import com.kingdee.eas.tools.datatask.runtime.DataToken;

public class DataAcquitOfAdjustImport extends AbstractDataTransmission {
	private static Logger logger = Logger
			.getLogger(AbstractDataTransmission.class.getName());
	private SimpleDateFormat sdf = new SimpleDateFormat("yyyyMM");
	private SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");

	private Set<String> hasExistSet;
	private Map companyMap;

	@Override
	protected ICoreBase getController(Context ctx) throws TaskExternalException {
		try {
			return BudgetAndExecuteFactory.getLocalInstance(ctx);
		} catch (BOSException e) {
			throw new TaskExternalException(e.getMessage());
		}
	}

	public DataAcquitOfAdjustImport() {
		this.companyMap = new HashMap();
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

//		        data = hsData.get("FProjectType");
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
			genEntrys(hsData, info, ctx);
		}

		return info;
	}

	private CoreBaseInfo parseData(Hashtable hsData, BudgetAndExecuteInfo info,
			Context ctx) throws TaskExternalException {
		

		genEntrys(hsData, info, ctx);

		return info;
	}

	private void genEntrys(Hashtable hsData, BudgetAndExecuteInfo info,
			Context ctx) throws TaskExternalException {
		// TODO Auto-generated method stub
		BudgetAndExecuteEntryInfo entry = new BudgetAndExecuteEntryInfo();
		Object data = null;
		String year = null;
		data = getData(hsData, "FEntrys_budgetYearAdjust");
		if ((data != null) && (data.toString().trim().length() > 0)) {
			year = data.toString().trim();
			entry.setBudgetYearAdjust(year);
		} else {
			throw new TaskExternalException("预算调整年度为必录项，请检查!");
		}
		if (this.hasExistSet.contains(year)) {
			throw new TaskExternalException("本次导入数据中存在多个" + year +"预算年度调整数据，请检查!");
		} else {
			this.hasExistSet.add(year);
		}
		data = getData(hsData, "FEntrys_adjustDiffAmt");
		if ((data != null) && (data.toString().trim().length() > 0)) {
			BigDecimal difAmt = new BigDecimal(data.toString()
					.trim());
			if (difAmt.compareTo(BigDecimal.ZERO) == 0) {
				throw new TaskExternalException("调整预算不能为0，请检查!");
			}
			entry.setAdjustDiffAmt(difAmt);
		} else {
			throw new TaskExternalException("调整预算为必录项，请检查!");
		}
		info.getEntrys().add(entry);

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
				throw new TaskExternalException("未找到"
						+ info.getCompany().getNumber() + "组织"
						+ info.getProjectType().getAlias() + "类的"
						+ info.getProjectNum() + "项目预算情况，请先导入对应的预算！");
			} else {
				// 校验明细，没问题更新明细
				IBudgetAndExecuteEntry instance2 = BudgetAndExecuteEntryFactory
						.getLocalInstance(ctx);
				int count = info2.getEntrys().size();
//				Set<String> hasAdjustSet = new HashSet<String>();
				for (int i = 0; i < info.getEntrys().size(); i++) {
					BudgetAndExecuteEntryInfo tempEntryInfo = info.getEntrys()
							.get(i);
					//调整的预算年度
					String year = tempEntryInfo.getBudgetYearAdjust();
					//调整的预算
					BigDecimal diffAmt = tempEntryInfo.getAdjustDiffAmt();
					BudgetAndExecuteEntryInfo tempEntryInfo1 = instance2
							.getBudgetAndExecuteEntryCollection(
									"where parent.id = '"
											+ info2.getId().toString()
											+ "' and budgetYear = '"
											+ year
											+ "' order by date desc").get(0);
					//检查是否存在该年的预算，根据时间降序取第一个
					if (tempEntryInfo1 == null) {
						throw new TaskExternalException("本次导入数据中，"
								+ info.getCompany().getNumber() + "组织"
								+ info.getProjectType().getAlias() + "类的"
								+ info.getProjectNum() + "项目"
								+ tempEntryInfo.getBudgetYearAdjust()
								+ "年度的未做年初预算，无法调整！");
						
					}
					//新增分录
					//之前预算，如果存在旧的调整值，则取调整值，否则旧的取年度预算
					BigDecimal oldAmt = tempEntryInfo1.getBeginYearBudgetAdjust() == null ? tempEntryInfo1.getBeginYearBudget() : tempEntryInfo1.getBeginYearBudgetAdjust();
					
//					if (oldAmt.compareTo(newAmt) == 0) {
//						throw new Exception("本次导入数据中，"
//								+ info.getCompany().getNumber() + "组织下"
//								+ info.getProjectType().getAlias() + "类别的的"
//								+ info.getProjectNum() + "项目"
//								+ tempEntryInfo.getBudgetYearAdjust()
//								+ "年的调整预算与历史年度预算一致！");
//					}
					
					
					BudgetAndExecuteEntryInfo tempEntryInfo2 = new BudgetAndExecuteEntryInfo();
					tempEntryInfo2.setBudgetYear(year);
					tempEntryInfo2
							.setBeginYearBudget(oldAmt);
//					oldAmt.subtract(newAmt).abs()
					tempEntryInfo2.setBeginYearBudgetAdjust(oldAmt.add(diffAmt));
					tempEntryInfo2.setAdjustDiffAmt(diffAmt);
					tempEntryInfo2.setId(BOSUuid.create("0F5E4467"));
//					tempEntryInfo2.setDate(new Date());
//					tempEntryInfo2.setSeq(count + 1);
					count++;
					
//					hasAdjustSet.add(tempEntryInfo.getBudgetYearAdjust());
					//调整预算行插入到调整年度的行的下面
					info2.getEntrys().insertObject(tempEntryInfo1.getSeq() + i - 1, tempEntryInfo2);

				}
				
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
