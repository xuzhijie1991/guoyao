package com.kingdee.eas.custom.businessbills.voucherutils;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.alibaba.fastjson.JSON;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.query.SQLExecutorFactory;
import com.kingdee.bos.framework.DynamicObjectFactory;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.base.codingrule.CodingRuleInfo;
import com.kingdee.eas.base.codingrule.CodingRuleManagerFactory;
import com.kingdee.eas.base.codingrule.ICodingRuleManager;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.businessbills.ActProVoucherEntryCollection;
import com.kingdee.eas.custom.businessbills.ActProVoucherEntryInfo;
import com.kingdee.eas.custom.businessbills.ActProVoucherFactory;
import com.kingdee.eas.custom.businessbills.ActProVoucherInfo;
import com.kingdee.eas.custom.businessbills.IActProVoucher;
import com.kingdee.eas.custom.businessbills.voucherState;
import com.kingdee.eas.custom.gl.cf.CFModuleFacadeFactory;
import com.kingdee.eas.custom.gl.cf.ICFModuleFacade;
import com.kingdee.eas.fi.gl.VoucherInfo;
import com.kingdee.eas.fi.gl.ZipUtils;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.StringUtils;

public class ActProVoucherUtils {
	private static SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
	private static Map<String, String> objIdAndNumMap = new HashMap<String, String>();
	private static Map<String, String> voucherSourceBillIdMap = new HashMap<String, String>();
	private static Map<String, CompanyOrgUnitInfo> voucherCompanyMap = new HashMap<String, CompanyOrgUnitInfo>();
	 public static List<List<String>> buildDatas(ArrayList<?> selectedIdValues) throws BOSException, EASBizException {
//		 
			EntityViewInfo ev=new EntityViewInfo();
			SelectorItemCollection selectors=new SelectorItemCollection();
			
			selectors.add("company.number");
			selectors.add("company.id");
			selectors.add("voucherDate");
			
			
			selectors.add("event");
			selectors.add("creator.number");
			

			selectors.add("entrys.seq");
			selectors.add("entrys.remark");
			selectors.add("entrys.debit");
			selectors.add("entrys.credit");
			selectors.add("entrys.account.number");
			

			selectors.add("entrys.asstAccount1.number");
			selectors.add("entrys.asstActTypeID1");
			selectors.add("entrys.asstAccount2.number");
			selectors.add("entrys.asstActTypeID2");
			
			
			ev.setSelector(selectors);
			
			List<List<String>> rows = new ArrayList<List<String>>();
			String voucherType = "记";
			String currencyNumber = "BB01";
			String sourceSys = "1024";
			
			//列名
			List<String> rowHead = getRowHead();
			rows.add(rowHead);
			
			
			
			IActProVoucher iapv = ActProVoucherFactory.getRemoteInstance();
			ActProVoucherInfo actProVoucherInfo = null;
			ActProVoucherEntryCollection entrys = null;
			ActProVoucherEntryInfo proVoucherEntryInfo = null;
			ICodingRuleManager icrm = CodingRuleManagerFactory.getRemoteInstance();
			CodingRuleInfo codingRuleInfo = icrm.getCodingRuleByNumber("CR-00000004");
			VoucherInfo temp = new VoucherInfo();
			 Calendar calendar = Calendar.getInstance();
			 String voucherNum = null;
			for (int i = 0; i < selectedIdValues.size(); i++) {
				FilterInfo fi = new FilterInfo();
				fi.getFilterItems().add(new FilterItemInfo("id", selectedIdValues.get(i).toString(), CompareType.EQUALS));
				ev.setFilter(fi);
				
				actProVoucherInfo = iapv.getActProVoucherCollection(ev).get(0);
				entrys = actProVoucherInfo.getEntrys();
		
				if (actProVoucherInfo != null && entrys != null && entrys.size() > 0) {

					//数据行1
					voucherNum = icrm.getNumber(temp, codingRuleInfo);
					temp.setCompany(actProVoucherInfo.getCompany());
					
					voucherSourceBillIdMap.put(voucherNum, actProVoucherInfo.getId().toString());
					voucherCompanyMap.put(voucherNum, actProVoucherInfo.getCompany());
					
					calendar.setTime(actProVoucherInfo.getVoucherDate());
					
					
					for (int j = 0; j < entrys.size(); j++) {
						List<String> row = new ArrayList<String>();
						row.add(actProVoucherInfo.getCompany().getNumber());//companyNumber
						row.add(voucherNum);//voucherNumber
						row.add(String.valueOf(calendar.get(Calendar.YEAR)));//periodYear
						row.add(String.valueOf(calendar.get(Calendar.MONTH) + 1));//periodNumber
						row.add(getDateStr(actProVoucherInfo.getVoucherDate()));//bookedDate
						row.add(getDateStr(actProVoucherInfo.getVoucherDate()));//bizDate
						row.add(voucherType);//voucherType
						row.add(actProVoucherInfo.getEvent().contains("调息") ? "资产变更-调息" : actProVoucherInfo.getEvent());//description
						row.add(actProVoucherInfo.getCreator().getNumber());//creator
						row.add(actProVoucherInfo.getId().toString());//sourceBillId
						row.add(actProVoucherInfo.getId().toString());//importKey
						row.add(sourceSys);//sourceSys
						
						proVoucherEntryInfo = entrys.get(j);
						row.add(String.valueOf(proVoucherEntryInfo.getSeq()));//entrySeq
						
						row.add(actProVoucherInfo.getEvent().contains("保险费支出") ? "保险费支出-银行付款" : proVoucherEntryInfo.getRemark());//voucherAbstract
						row.add(proVoucherEntryInfo.getAccount().getNumber());//accountNumber
						row.add(currencyNumber);//currencyNumber
						row.add(getDCByAmt(proVoucherEntryInfo.getDebit(), proVoucherEntryInfo.getCredit()));//entryDC
						
						row.add(proVoucherEntryInfo.getDebit() != null && proVoucherEntryInfo.getDebit().compareTo(BigDecimal.ZERO) != 0 ? proVoucherEntryInfo.getDebit().toString() : proVoucherEntryInfo.getCredit().toString());//originalAmount
						row.add(proVoucherEntryInfo.getDebit() != null ? proVoucherEntryInfo.getDebit().toString() : "");//debitAmount
						row.add(proVoucherEntryInfo.getCredit() != null ? proVoucherEntryInfo.getCredit().toString() : "");//creditAmount
						
						
						row.add("1");//asstSeq
						row.add(proVoucherEntryInfo.getAsstAccount1() != null ? proVoucherEntryInfo.getAsstAccount1().getNumber() : "");//asstActType1
						row.add(getObjectNumById(proVoucherEntryInfo.getAsstActTypeID1()));//asstActNumber1
						row.add("");//asstActName1
						row.add(proVoucherEntryInfo.getAsstAccount2() != null ? proVoucherEntryInfo.getAsstAccount2().getNumber() : "");//asstActType2
						row.add(getObjectNumById(proVoucherEntryInfo.getAsstActTypeID2()));//asstActNumber2
						row.add("");//asstActName2
						
						
						row.add("0");//itemFlag
						row.add("");//oppAccountSeq
						row.add("");//oppAsstSeq
						row.add("");//primaryItem
						row.add("");//type
						row.add("");//cashflowAmountOriginal
						row.add("");//cashflowAmountLocal
						rows.add(row);
					}
				}
			}
			return rows;
		}

	 public static List<List<String>> buildDatasBySQL(ArrayList<String> selectedIdValues) throws BOSException, EASBizException {
		 List<List<String>> rows = new ArrayList<List<String>>();
			//列名
			List<String> rowHead = getRowHead();
			rows.add(rowHead);
			String subCondition = com.kingdee.eas.custom.gl.pwci.utils.DBUtils.getSubCondition(selectedIdValues);
			String sql = "/*dialect*/select c.fnumber companyNumber, c.fnumber + '-暂存-' + a.fid voucherNumber, \n" +
            "year(a.cfvoucherdate) periodYear, month(a.cfvoucherdate) periodNumber,\n" +
            "CONVERT(VARCHAR, a.cfvoucherdate, 23) bookedDate, \n" +
            "CONVERT(VARCHAR, a.cfvoucherdate, 23) bizDate, '记' voucherType, \n" +
            "CASE \n" +
            "        WHEN a.cfevent LIKE '%调息%' THEN '资产变更-调息' \n" +
            "        ELSE a.cfevent \n" +
            "    END AS description,\n" +
            " d.fnumber creator, a.fid sourceBillId, a.fid importKey, '1024' sourceSys, b.fseq entrySeq,\n" +
            "CASE \n" +
            "        WHEN a.cfevent LIKE '%保险费支出%' THEN '保险费支出-银行付款' \n" +
            "        ELSE b.cfremark \n" +
            "    END AS voucherAbstract, e.fnumber accountNumber, 'BB01' currencyNumber, \n" +
            "CASE\n" +
            "    WHEN cast(b.cfcredit as numeric(18, 2)) <> 0 THEN '0'\n" +
            "    WHEN cast(b.cfdebit as numeric(18, 2)) <> 0 THEN '1'\n" +
            "    ELSE '平'\n" +
            "END as entryDC, \n" +
            "CASE\n" +
            "    WHEN cast(b.cfcredit as numeric(18, 2)) <> 0 THEN b.cfcredit\n" +
            "    WHEN cast(b.cfdebit as numeric(18, 2)) <> 0 THEN b.cfdebit\n" +
            "    ELSE '平'\n" +
            "END as originalAmount, b.cfdebit debitAmount, b.cfcredit creditAmount,\n" +
            "'1' asstSeq, f1.fnumber asstActType1,\n" +
            "CASE \n" +
            "        WHEN f1.FNAME_L2 = '金融机构' THEN b1.fnumber  -- a=a1 时取 B 表的字段\n" +
            "        WHEN f1.FNAME_L2 = '项目' THEN gaat1.fnumber  -- a=a2 时取 C 表的字段\n" +
            "        WHEN f1.FNAME_L2 = '供应商' THEN tbs1.fnumber  -- a=a2 时取 C 表的字段\n" +
            "\t    WHEN f1.FNAME_L2 = '银行账户' THEN tbab1.fnumber  -- a=a2 时取 C 表的字段\n" +
            "    END AS asstActNumber1,\n" +
            "CASE \n" +
            "        WHEN f1.FNAME_L2 = '金融机构' THEN b1.fname_l2  -- a=a1 时取 B 表的字段\n" +
            "        WHEN f1.FNAME_L2 = '项目' THEN gaat1.fname_l2  -- a=a2 时取 C 表的字段\n" +
            "        WHEN f1.FNAME_L2 = '供应商' THEN tbs1.fname_l2  -- a=a2 时取 C 表的字段\n" +
            "\t    WHEN f1.FNAME_L2 = '银行账户' THEN tbab1.fname_l2  -- a=a2 时取 C 表的字段\n" +
            "    END AS asstActName1,\n" +
            "f2.fnumber asstActType2, \n" +
            "CASE \n" +
            "        WHEN f2.FNAME_L2 = '金融机构' THEN b1.fnumber  -- a=a1 时取 B 表的字段\n" +
            "        WHEN f2.FNAME_L2 = '项目' OR f2.FNAME_L2 = '直接融资' OR f2.FNAME_L2 = '间接融资提款编号' THEN gaat2.fnumber  -- a=a2 时取 C 表的字段\n" +
            "        WHEN f2.FNAME_L2 = '供应商'  THEN tbs2.fnumber  -- a=a2 时取 C 表的字段\n" +
            "    END AS asstActNumber2,\n" +
            "CASE \n" +
            "        WHEN f2.FNAME_L2 = '金融机构' THEN b1.fname_l2  -- a=a1 时取 B 表的字段\n" +
            "        WHEN f2.FNAME_L2 = '项目' OR f2.FNAME_L2 = '直接融资' OR f2.FNAME_L2 = '间接融资提款编号' THEN gaat2.fname_l2  -- a=a2 时取 C 表的字段\n" +
            "        WHEN f2.FNAME_L2 = '供应商'  THEN tbs2.fname_l2  -- a=a2 时取 C 表的字段\n" +
            "    END AS asstActName2, '' itemFlag, '' oppAccountSeq, '' oppAsstSeq, '' primaryItem, '' type, '' cashflowAmountOriginal, '' cashflowAmountLocal\n" +
            "from CT_BUS_ActProVoucher a\n" +
            "left join CT_BUS_ActProVoucherEntry b\n" +
            "on a.fid = b.fparentid\n" +
            "left join T_ORG_COMPANY c\n" +
            "on a.cfcompanyid = c.fid\n" +
            "left join t_pm_user d\n" +
            "on d.fid = a.fcreatorid\n" +
            "left join T_BD_AccountView e\n" +
            "on e.fid = b.CFAccountID\n" +
            "left join T_BD_AsstActType f1\n" +
            "on f1.fid = b.CFAsstAccount1ID\n" +
            "left join T_BD_AsstActType f2\n" +
            "on f2.fid = b.CFAsstAccount2ID\n" +
            "LEFT JOIN T_BD_Bank b1 \n" +
            "on b1.fid = B.CFAsstActTypeID1 and f1.FNAME_L2 = '金融机构'\n" +
            "LEFT JOIN T_BD_GeneralAsstActType gaat1 \n" +
            "on gaat1.fid = B.CFAsstActTypeID1 and f1.FNAME_L2 = '项目'\n" +
            "LEFT JOIN T_BD_Supplier tbs1 \n" +
            "on tbs1.fid = B.CFAsstActTypeID1 and f1.FNAME_L2 = '供应商'\n" +
            "LEFT JOIN T_BD_AccountBanks tbab1 \n" +
            "on tbab1.fid = B.CFAsstActTypeID1 and f1.FNAME_L2 = '银行账户'\n" +
            "LEFT JOIN T_BD_Supplier tbs2\n" +
            "on tbs2.fid = B.CFAsstActTypeID2 and f2.FNAME_L2 = '供应商'\n" +
            "LEFT JOIN T_BD_GeneralAsstActType gaat2 \n" +
            "on gaat2.fid = B.CFAsstActTypeID2 and (f2.FNAME_L2 = '项目' or f2.FNAME_L2 = '直接融资' or f2.FNAME_L2 = '间接融资提款编号')\n" +
            "where a.fid in\n" +
            "(\n" +
            subCondition + 
            "\n)\n" +
            "order by companyNumber, voucherNumber, bookedDate" +
            "";
			System.out.println("buildDatasBySQL:" + sql);
			IRowSet rs = SQLExecutorFactory.getRemoteInstance(sql).executeSQL();
			try {
				while(rs.next()){
					List<String> row = new ArrayList<String>();
					for (int i = 1; i <= rowHead.size(); i++) {
						//列
						row.add(rs.getString(i));
					}
					voucherSourceBillIdMap.put(rs.getString(2), rs.getString(10));
					rows.add(row);
				}
			} catch (SQLException e) {
			}
			return rows;
	 }
	 
	public static StringBuffer parseVoucherResultMsg(String msg) throws IOException, EASBizException, BOSException {
		StringBuffer msgReturn = new StringBuffer();
		boolean isCompress = true;
		if(isCompress ) {
			msg = ZipUtils.gunzip(msg);
		}
		System.out.println("response:" + msg);
		Map result =JSON.parseObject(msg, Map.class);
		Map sucs = (Map) result.get("sucs");
		Map errs = (Map) result.get("errs");
    	
		if(sucs.size() > 0) {
			ICFModuleFacade icmf = CFModuleFacadeFactory.getRemoteInstance();
			IActProVoucher iacpv = ActProVoucherFactory.getRemoteInstance();
			String actVoucherId = null;
    		System.out.println("成功信息：");
    		for(Object key : sucs.keySet()) {
    			Map suc = (Map) sucs.get(key);
    			String info = "　　数据起始行" + key;
    			info += ", 组织"+suc.get("companyNumber");
				info += ", 期间"+suc.get("periodNumber");
				info += ", 原凭证号"+suc.get("voucherNumber");
    			info += ", 新凭证号" + suc.get("number");
    			info += ", ID " + suc.get("id");
    			System.out.println(info);
    			//创建botp
    			actVoucherId = voucherSourceBillIdMap.get(suc.get("voucherNumber").toString());
    			icmf.creatBotpRelation(actVoucherId, suc.get("id").toString());
    			
    			ActProVoucherInfo actProVoucherInfo = iacpv.getActProVoucherCollection("where id = '" + actVoucherId + "'").get(0);
    			actProVoucherInfo.setVoucherState(voucherState.vouchered);
    			actProVoucherInfo.setFivouchered(true);
    			actProVoucherInfo.setCreatVoucherUserName(SysContext.getSysContext().getCurrentUserInfo().getName());
    			//修改状态
    			SelectorItemCollection sc = new SelectorItemCollection();
    			sc.add(new SelectorItemInfo("fivouchered"));
    			sc.add(new SelectorItemInfo("voucherState"));
    			sc.add(new SelectorItemInfo("creatVoucherUserName"));
    			
    			iacpv.updatePartial(actProVoucherInfo, sc);
    		}
    	}
    	
		
		if(errs.size() > 0) {
			System.out.println("错误信息：");
//			ICodingRuleManager icrm = CodingRuleManagerFactory.getRemoteInstance();
//			CodingRuleInfo codingRuleInfo = icrm.getCodingRuleByNumber("CR-00000004");
    		for(Object key : errs.keySet()) {
    			Map err = (Map) errs.get(key);
    			if("v".equals(err.get("type"))) {
    				String info = "　　数据起始行" + key;
    				info += ", 组织"+err.get("companyNumber");
    				info += ", 期间"+err.get("periodNumber");
    				info += ", 原凭证号"+err.get("voucherNumber");
        			info += ": " + err.get("msg");
        			System.out.println(info);
        			if(err.containsKey("ex")) {
        				System.out.println((String) err.get("ex"));
        			}
    			}
    			else {
    				String info = "　　数据行" + key;
        			if(err.containsKey("col")) {
        				info += ", 数据列" + err.get("col");
        			}
        			if(err.containsKey("val")) {
        				info += "[" + err.get("val") + "]";
        			}
        			info += ": " + err.get("msg");
        			//重复引入
        			if("description".equals(err.get("col")) || "importKey".equals(err.get("col"))) {
        				if(err.containsKey("row")) {
        					info += ", 相关行" + err.get("row");
        				}
        				else if(err.containsKey("id")) {
        					info += ", 相关凭证, 组织" + err.get("companyNumber") + ",期间" + err.get("periodNumber") + ",编码" + err.get("number") + ",ID[" + err.get("id") +"]";
        				}
        			}
        			System.out.println(info);
        			if(err.containsKey("ex")) {
        				System.out.println((String) err.get("ex"));
        			}
    			}
    			//释放编码
    			VoucherInfo temp = new VoucherInfo();
    			temp.setCompany(voucherCompanyMap.get(err.get("voucherNumber")));
//    			icrm.recycleNumber(new VoucherInfo(), voucherCompanyMap.get(err.get("voucherNumber").toString()).getId().toString(), err.get("voucherNumber").toString());
    		}
    		msgReturn = new StringBuffer("部分数据推送失败，请联系管理员查看客户端日志进行排查与处理");
		}
		return msgReturn;
	}
	
	private static List<String> getRowHead(){
		List<String> cols = new ArrayList<String>();
		cols.add("companyNumber");
		cols.add("voucherNumber");
		cols.add("periodYear");
		cols.add("periodNumber");
		cols.add("bookedDate");
		cols.add("bizDate");
		cols.add("voucherType");
		cols.add("description");
		cols.add("creator");
		cols.add("sourceBillId");
		cols.add("importKey");
		cols.add("sourceSys");
		
		
		cols.add("entrySeq");
		cols.add("voucherAbstract");
		
		cols.add("accountNumber");
		cols.add("currencyNumber");
		cols.add("entryDC");
		
		cols.add("originalAmount");
		cols.add("debitAmount");
		cols.add("creditAmount");
		
		cols.add("asstSeq");
		cols.add("asstActType1");
		cols.add("asstActNumber1");
		cols.add("asstActName1");
		cols.add("asstActType2");
		cols.add("asstActNumber2");
		cols.add("asstActName2");
		
		cols.add("itemFlag");
		cols.add("oppAccountSeq");
		cols.add("oppAsstSeq");
		cols.add("primaryItem");
		cols.add("type");
		cols.add("cashflowAmountOriginal");
		cols.add("cashflowAmountLocal");
		
		return cols;
	}
	private static String getDateStr(Date d){
		return sdf.format(d);
	}
	private static String getObjectNumById(String id) throws BOSException{
		if (!StringUtils.isEmpty(id)) {
			if (StringUtils.isEmpty(objIdAndNumMap.get(id))) {
				 BOSUuid uuid = BOSUuid.read(id);
				 BOSObjectType bosobjecttype = uuid.getType();
				IObjectValue objectValue = DynamicObjectFactory.getRemoteInstance().getCollection(bosobjecttype, "where id = '" + id +"'").getObject(0);
				objIdAndNumMap.put(id, objectValue.getString("number"));
			} 
			return objIdAndNumMap.get(id);
		}
		return "";
	}
	private static String getDCByAmt(BigDecimal amt1, BigDecimal amt2){
		if (amt1 == null && amt2 == null) {
			return null;
		}
		if (amt1 != null && amt1.compareTo(BigDecimal.ZERO) != 0) {
			return "1";
		}
		if (amt2 != null && amt2.compareTo(BigDecimal.ZERO) != 0) {
			return "0";
		}
		return null;
	}
}
