package com.kingdee.eas.fi.gl.app;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.alibaba.fastjson.JSON;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.eas.basedata.org.FullOrgUnitFactory;
import com.kingdee.eas.basedata.org.FullOrgUnitInfo;
import com.kingdee.eas.basedata.org.IFullOrgUnit;
import com.kingdee.eas.basedata.person.IPerson;
import com.kingdee.eas.basedata.person.PersonFactory;
import com.kingdee.eas.basedata.person.PersonInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.newfb.util.MulVoucherRequestProcessor;
import com.kingdee.eas.custom.gl.newfb.util.VoucherLogUtils;
import com.kingdee.eas.custom.gl.newfb.util.VoucherResponseProcessor;


public class VoucherImportServiceEx extends VoucherImportService {
	private Map<String, PersonInfo> personMap = null;
	private Map<String, FullOrgUnitInfo> orgMap = null;
	
	private final String ONEID_FIELD = "oneid";
	@Override
	public Map importVoucher(Context ctx, List rows, Map params)
			throws BOSException, EASBizException {
		// TODO Auto-generated method stub
		personMap = new HashMap<String, PersonInfo>();
		orgMap = new HashMap<String, FullOrgUnitInfo>();
		String serNo = "VOU_" + new Date().getTime();
		VoucherLogUtils.logRequest(ctx, serNo, rows, params);
		boolean isColumnAlias = "true".equals((params.get("isColumnAlias") == null) ? "false" : params.get("isColumnAlias").toString());
		boolean isVoucherTypeIdField = "true".equals((params.get("isVoucherTypeIdField") == null) ? "false" : params.get("isVoucherTypeIdField").toString());
		boolean isBizStatusIdField = "true".equals((params.get("isBizStatusIdField") == null) ? "false" : params.get("isBizStatusIdField").toString());
		
		int beginIndex = 1;
	    if (isColumnAlias) {
	      beginIndex = 2;
	    }
	    //处理下dataLine属性
	    List tempList = new ArrayList();
	    tempList.addAll(rows);
	    for (int i = 0; i < tempList.size(); i++) {
	    	if (i < beginIndex) {
	    		((List)tempList.get(i)).add("dataLine");
	    	} else {
	    		((List)tempList.get(i)).add(i);
	    	}
	    }
		try {
			new MulVoucherRequestProcessor(serNo, (List) tempList.get(0), 10000, 10).processAllData(ctx, tempList.subList(beginIndex, tempList.size()));
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		VoucherConverter converterUtil = new VoucherConverter();
		List<Map<String, Object>> vouchers = converterUtil.toVouchers(rows, isColumnAlias, isVoucherTypeIdField, isBizStatusIdField);
		IPerson personIns = PersonFactory.getLocalInstance(ctx);
		IFullOrgUnit orgUnitIns = FullOrgUnitFactory.getLocalInstance(ctx);
		EntityViewInfo evi = new EntityViewInfo(); 
		FilterInfo filter = null;
		for (int i = 0; i < vouchers.size(); i++) {
			Map<String, Object> vou = vouchers.get(i);
			List<Map<String, Object>> entries = (List) vou.get("entries");
			for (int j = 0; j < entries.size(); j++) {
				Map<String, Object> entry = entries.get(j);
				List<Map<String, Object>> records = (List) entry.get("records");
				for (int z = 0; z < records.size(); z++) {
					Map<String, Object> record = records.get(z);
					for(int x = 1; x <= 8; x++) {
						//职员转换
						if ("00005".equals(record.get(VoucherConverter.COL_AsstActType + x))) {
							//获取职员编码，可能是oaId
							Object oaIdObj = record.get(VoucherConverter.COL_AsstActNumber + x);
							if (oaIdObj != null) {
								PersonInfo per = personMap.get(oaIdObj.toString());
								if (per == null) {
									filter = new FilterInfo();
									filter.getFilterItems().add(new FilterItemInfo(ONEID_FIELD, oaIdObj.toString(), CompareType.EQUALS));
									evi.setFilter(filter);
									per = personIns.getPersonCollection(evi).get(0);
									if (per != null) {
										personMap.put(oaIdObj.toString(), per);
										record.put(VoucherConverter.COL_AsstActNumber + x, per.getNumber());
										record.put(VoucherConverter.COL_AsstActName + x, per.getName());
										
									}
								} else {
									record.put(VoucherConverter.COL_AsstActNumber + x, per.getNumber());
									record.put(VoucherConverter.COL_AsstActName + x, per.getName());
								}
							}
						} 
						//成本中心
						if ("00004".equals(record.get(VoucherConverter.COL_AsstActType + x))) {
							//获取成本中心编码，可能是oaId
							Object oaIdObj = record.get(VoucherConverter.COL_AsstActNumber + x);
							if (oaIdObj != null) {
								FullOrgUnitInfo org = orgMap.get(oaIdObj.toString());
								if (org == null) {
									filter = new FilterInfo();
									filter.getFilterItems().add(new FilterItemInfo(ONEID_FIELD, oaIdObj.toString(), CompareType.EQUALS));
									evi.setFilter(filter);
									org = orgUnitIns.getFullOrgUnitCollection(evi).get(0);
									if (org != null) {
										orgMap.put(oaIdObj.toString(), org);
										record.put(VoucherConverter.COL_AsstActNumber + x, org.getNumber());
										record.put(VoucherConverter.COL_AsstActName + x, org.getName());
										
									}
								} else {
									record.put(VoucherConverter.COL_AsstActNumber + x, org.getNumber());
									record.put(VoucherConverter.COL_AsstActName + x, org.getName());
								}
							}
						} 
						
					}
				}
			}
		}
		List<List<String>> rows2 = converterUtil.toRows(vouchers);
		System.out.println("rows:" + JSON.toJSONString(rows2));
		Map importVoucher = super.importVoucher(ctx, rows2, params);
		new VoucherResponseProcessor(serNo, beginIndex).dealResponse(ctx, importVoucher);
		VoucherLogUtils.logResponse(ctx, serNo, importVoucher);
		return importVoucher;
	}

}
