package com.kingdee.eas.custom.gl.ebd.util;

import java.util.HashMap;
import java.util.Vector;


import org.apache.log4j.Logger;

import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.base.botp.util.BOTObjectCache;
import com.kingdee.eas.base.dap.DAPAssistant;
import com.kingdee.eas.base.dap.app.DAPFIVoucherTransformer;
import com.kingdee.eas.basedata.master.account.AccountViewCollection;
import com.kingdee.eas.basedata.master.account.AccountViewFactory;
import com.kingdee.eas.basedata.master.account.AccountViewInfo;
import com.kingdee.eas.basedata.master.auxacct.AssistantHGFactory;
import com.kingdee.eas.basedata.master.auxacct.AssistantHGInfo;
import com.kingdee.eas.basedata.master.auxacct.AsstAccountFactory;
import com.kingdee.eas.basedata.master.auxacct.AsstActTypeInfo;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeInfo;
import com.kingdee.eas.basedata.master.auxacct.IAssistantHG;
import com.kingdee.eas.basedata.master.auxacct.IAsstAccount;
import com.kingdee.eas.cp.bc.BizAccountBill;
import com.kingdee.eas.cp.bc.BizAccountBillEntryInfo;
import com.kingdee.eas.cp.bc.BizAccountBillInfo;
import com.kingdee.eas.cp.bc.ExpenseTypeSubjectMappingFactory;
import com.kingdee.eas.cp.bc.ExpenseTypeSubjectMappingInfo;
import com.kingdee.eas.custom.gl.ebd.basedata.ExpenseTypeAccountMappingCollection;
import com.kingdee.eas.custom.gl.ebd.basedata.ExpenseTypeAccountMappingEntryCollection;
import com.kingdee.eas.custom.gl.ebd.basedata.ExpenseTypeAccountMappingEntryInfo;
import com.kingdee.eas.custom.gl.ebd.basedata.ExpenseTypeAccountMappingFactory;
import com.kingdee.eas.custom.gl.ebd.basedata.ExpenseTypeAccountMappingInfo;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.util.StringUtils;

public class ExpenseAccountMappingUtil {


	
	//参考代码位置：com.kingdee.eas.base.dap.DAPAssistant
	private static Logger logger = Logger.getLogger(DAPFIVoucherTransformer.class);
	
	private static JSONObject otherAssistParam;
	
	/**
	 * @param jsonString
	 * 初始化固定除费用项目映射外的一些固定值参数，后续可以切换
	 */
	public static void initParam(String jsonString){
		if(!StringUtils.isEmpty(jsonString)){
			otherAssistParam = JSONObject.parseObject(jsonString);
		}else{
			otherAssistParam = new JSONObject();
			//成本中心默认取值字段
			otherAssistParam.put("costOrg", "entries.costcenter");
			//职员默认取值字段
			otherAssistParam.put("person", "applier");
			//供应商默认取值字段
			otherAssistParam.put("provider", "supplier");
		}
	}
	
	/**
	 * @param ctx
	 * @param accountViewInfo
	 * @param map
	 * @return 实现获取核算项组合
	 */
	public static AssistantHGInfo getAssistantHG(Context ctx, BizAccountBillInfo billInfo, BizAccountBillEntryInfo billEntryInfo){
		AssistantHGInfo assistHg = null;
		try {
			//TODO 根据分录费用类型及表头OA单据类型获取辅助核算默认值填充
			//TODO 后续考虑性能问题，考虑静态变量等方式处理
			if (otherAssistParam == null) {
				initParam("");
			}
			//公司编码
			BOSUuid companyId = billInfo.getCompany().getId();
			//表头OA单据类型
			String billType = billInfo.getString("oaFlowName");
			//分录费用类型
			BOSUuid expenseTypeID = billEntryInfo.getExpenseType().getId();
			ExpenseTypeSubjectMappingInfo expenseTypeSubjectMappingInfo = 
				ExpenseTypeSubjectMappingFactory.getLocalInstance(ctx).getExpenseTypeSubjectMappingCollection("select accountId.number where expenseTypeId = '"+expenseTypeID+"'").get(0);
			//费用科目映射借方科目
			String accountViewNumber = null;
			if (expenseTypeSubjectMappingInfo != null){
				accountViewNumber = expenseTypeSubjectMappingInfo.getAccountId().getNumber();
			}
			//单据类型分录过滤
			String billTypeEntryFilterString = " EntryWhere billType = '"+billType+"' ON BillTypeEntry ";
			//test
//			String entryFilterString = " EntryWhere expensetype.number = '06.01.02' and accountView.number = '6602007' ON Entry ";
			//费用明细分录行过滤
			String entryFilterString = " EntryWhere expensetype.id = '"+billEntryInfo.getExpenseType().getId()+"' and accountView.number = '"+accountViewNumber+"' ON Entry ";
			EntityViewInfo entityViewInfo = new EntityViewInfo();
			FilterInfo filter = new FilterInfo();
//			filter.getFilterItems().add(new FilterItemInfo("isEnable",0));
			entityViewInfo.setFilter(filter );
			//表头过滤+单据类型分录过滤+费用明细分录过滤
			EntityViewInfo actualEntityViewInfo = new EntityViewInfo("select *,entry.*,entry.asstType.asstHGAttribute "+entityViewInfo.toString()+billTypeEntryFilterString+entryFilterString);
			//获取符合默认值条件的费用分录映射数据
			ExpenseTypeAccountMappingCollection expenseTypeAccountMappingCollection = ExpenseTypeAccountMappingFactory.getLocalInstance(ctx).getExpenseTypeAccountMappingCollection(actualEntityViewInfo);
			ExpenseTypeAccountMappingInfo expenseTypeAccountMappingInfo = null;
			for (int i = 0; i < expenseTypeAccountMappingCollection.size(); i++) {
				ExpenseTypeAccountMappingInfo billTempInfo = expenseTypeAccountMappingCollection.get(i);
				if (billTempInfo.getEntry() == null || billTempInfo.getEntry().size() == 0
						|| billTempInfo.getBillTypeEntry() == null || billTempInfo.getBillTypeEntry().size() == 0) {
					continue;
				}
				expenseTypeAccountMappingInfo = billTempInfo;
			}
			
			
			ExpenseTypeAccountMappingEntryInfo entryInfo = null;
			HashMap asstHGAttributeMap = new HashMap();
			//获取对应公司的会计科目
			AccountViewInfo accountViewInfo = AccountViewFactory.getLocalInstance(ctx).getAccountViewInfo("where number = '"+accountViewNumber+"' and companyID.id = '"+companyId+"'");
			//遍历需要对当前科目设置的核算项默认值
			if (expenseTypeAccountMappingInfo != null) {
				ExpenseTypeAccountMappingEntryCollection entryCollection = expenseTypeAccountMappingInfo.getEntry();
				for (int i = 0; i < entryCollection.size(); i++) {
					entryInfo = entryCollection.get(i);
					//TODO 后续需要处理其他类型辅助核算项设置需要设置的辅助账ID即可
					GeneralAsstActTypeInfo generalAsstActTypeInfo = new GeneralAsstActTypeInfo();
					generalAsstActTypeInfo.put("id",  entryInfo.getAsstActItemID());
					generalAsstActTypeInfo.put("number", entryInfo.getAsstActItemNumber());
					generalAsstActTypeInfo.put("name", entryInfo.getAsstActItemName());
					asstHGAttributeMap.put(entryInfo.getAsstType().getAsstHGAttribute(),generalAsstActTypeInfo);
				}
			}
			
			//遍历其他相关核算维度默认KEY值
			for(String asstHGAttributeKey:otherAssistParam.keySet()){
				String billKey = (String)otherAssistParam.get(asstHGAttributeKey);
				String[] split = billKey.split("\\.");
				if (split.length == 1) {
					//获取表头数据
					if (billInfo.get(billKey) != null) {
						asstHGAttributeMap.put(asstHGAttributeKey, billInfo.get(billKey));
					}
				} else {
					//表体
					if (billEntryInfo.get(split[1]) != null) {
						asstHGAttributeMap.put(asstHGAttributeKey, billEntryInfo.get(split[1]));
					}
				}
				
			}
			//调用BOTP获取核算项目的工具类，实现辅助账横表数据获取
			 DAPAssistant assistant = new DAPAssistant();
			 assistHg = assistant.getAssistantHG(ctx, accountViewInfo, asstHGAttributeMap);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return assistHg;
	}
	
	
	
	
}
