package com.kingdee.eas.custom.gl.bizupdate.utils;

import java.util.HashMap;
import java.util.Map;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.eas.base.dap.DAPAssistant;
import com.kingdee.eas.basedata.master.account.AccountViewFactory;
import com.kingdee.eas.basedata.master.account.AccountViewInfo;
import com.kingdee.eas.basedata.master.auxacct.AssistantHGInfo;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.fm.common.FMIsqlFacadeFactory;
import com.kingdee.eas.tm.im.MakeInvoiceEntryCollection;
import com.kingdee.eas.tm.im.MakeInvoiceEntryFactory;
import com.kingdee.eas.tm.im.MakeInvoiceEntryInfo;
import com.kingdee.jdbc.rowset.IRowSet;

public class DebitMappingUtil {

	//	public static Map<String,Object[]> map = new HashMap<String,Object[]>();

	public static void init(){
		accountmap.clear();
		assistantmap.clear();
	}

	public static Map<String,AccountViewInfo> accountmap = new HashMap<String,AccountViewInfo>();
	public static Map<String,JSONArray> assistantmap = new HashMap<String,JSONArray>();
	//预加载借方科目数据至开票单分录
	public static void saveMapping(Context ctx, IObjectValue model ,Boolean needUpdate){
		try {
			MakeInvoiceEntryCollection entries = (MakeInvoiceEntryCollection)model.get("entries");
			if(entries != null){
				MakeInvoiceEntryInfo entry = entries.get(0);
				String isOutTable = (String)entry.get("isOutTable");
				String costType = (String)entry.get("costType") != null ? (String)entry.get("costType") : "空";
				String bizType = (String)entry.get("bizType") != null ? (String)entry.get("bizType") : "空";
				CompanyOrgUnitInfo company = (CompanyOrgUnitInfo)model.get("company");
				//映射关系匹配
				String mappingKey = company.getId()+"-"+isOutTable+"-"+costType+"-"+bizType;
				if (!accountmap.containsKey(mappingKey)) {
					String sql = "/*dialect*/ select FaccountNum,FassistantProject from T_BAS_DebitAccountMapping where FisOutTable = ? and (FcostType = ? or FcostType is null) and FControlUnitID = ? and (FbizType like '%"+ bizType +"%' or FbizType is null)";
					if("委贷".equals(bizType) || "保理".equals(bizType)){
						//保理委贷FIsContainFactor = 1 
						sql = "/*dialect*/ select FaccountNum,FassistantProject from T_BAS_DebitAccountMapping where FIsContainFactor = 1 and FisOutTable = ? and (FcostType = ? or FcostType is null) and FControlUnitID = ? and (FbizType like '%"+ bizType +"%' or FbizType is null)";
					}
					//查映射表  先查本公司  本公司没有该规则再查国控租赁下面的规则
					IRowSet rs = FMIsqlFacadeFactory.getLocalInstance(ctx).executeQuery(sql, new String[]{isOutTable,costType,company.getId().toString()});
					if(rs == null || rs.size() == 0){
						rs = FMIsqlFacadeFactory.getLocalInstance(ctx).executeQuery(sql, new String[]{isOutTable,costType,"00000000-0000-0000-0000-000000000000CCE7AED4"});
					}
					if(rs.next()){
						String accountviewNum = rs.getString("FaccountNum");
						AccountViewInfo debitaccount = AccountViewFactory.getLocalInstance(ctx).getAccountViewInfo("where number = '" + accountviewNum + "'and CU = '" + company.getId().toString() + "'");
						String assistantProjectStr = rs.getString("FassistantProject");
						JSONArray assistantArray = JSONObject.parseArray(assistantProjectStr);
						//存储mappingkey，会计科目+辅助核算组合
						Object[] value =  new Object[]{debitaccount,assistantArray};
						accountmap.put(mappingKey, debitaccount);
						assistantmap.put(mappingKey, assistantArray);

					}
				}
				//如果查询到映射关系，进行数据更新
				if(accountmap.containsKey(mappingKey)){
					AccountViewInfo debitaccount = accountmap.get(mappingKey);			
					entry.put("debitaccount", debitaccount);
					JSONArray assistantArray = assistantmap.get(mappingKey);
					if(assistantArray != null && assistantArray.size() > 0){
						//只需要塞id和核算类型
						HashMap<String, GeneralAsstActTypeInfo> asstHGAttributeMap = new HashMap();
						for(int i = 0; i < assistantArray.size(); i++){
							JSONObject jsonObj = assistantArray.getJSONObject(i);
							String fieldKey = jsonObj.getString("fieldKey");
							String defaultId = jsonObj.getString("defaultId");
							String type = jsonObj.getString("type");
							if(fieldKey != null && !"".equals(fieldKey)){
								GeneralAsstActTypeInfo assistantInfo = (GeneralAsstActTypeInfo)entry.get(fieldKey);
								if(assistantInfo != null){
									defaultId = assistantInfo.getId().toString();
								}
							}
							GeneralAsstActTypeInfo generalAsstActTypeInfo = new GeneralAsstActTypeInfo();
							generalAsstActTypeInfo.put("id",  defaultId);
							asstHGAttributeMap.put(type,generalAsstActTypeInfo);

						}

						DAPAssistant assistant = new DAPAssistant();
						AssistantHGInfo assistHg = assistant.getAssistantHG(ctx, debitaccount, asstHGAttributeMap);
						entry.put("assisHGid", assistHg.get("id").toString());
					}
					//如果需要直接执行更新
					if(needUpdate){
						SelectorItemCollection sc = new SelectorItemCollection();
						sc.add(new SelectorItemInfo("debitaccount"));
						sc.add(new SelectorItemInfo("assisHGid"));
						MakeInvoiceEntryFactory.getLocalInstance(ctx).updatePartial(entry, sc);
					}
				}

			}
		} catch (Exception e) {
			System.out.println("更新开票单借方科目映射关系错误");
			e.printStackTrace();
		}
	}

}
