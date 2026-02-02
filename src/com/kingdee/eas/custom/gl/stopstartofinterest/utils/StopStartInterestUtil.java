package com.kingdee.eas.custom.gl.stopstartofinterest.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.bills.AbstractIncomeDistributionInfo;
import com.kingdee.eas.custom.bills.IIncomeDistribution;
import com.kingdee.eas.custom.bills.ITaxRate;
import com.kingdee.eas.custom.bills.IncomeDistributionCollection;
import com.kingdee.eas.custom.bills.IncomeDistributionEntryCollection;
import com.kingdee.eas.custom.bills.IncomeDistributionEntryInfo;
import com.kingdee.eas.custom.bills.IncomeDistributionFactory;
import com.kingdee.eas.custom.bills.IncomeDistributionInfo;
import com.kingdee.eas.custom.bills.TaxRateCollection;
import com.kingdee.eas.custom.bills.TaxRateFactory;
import com.kingdee.eas.custom.bills.TaxRateInfo;
import com.kingdee.eas.custom.businessbills.ITenantContract;
import com.kingdee.eas.custom.businessbills.ITenantContractAssEntry;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.incomeType;
import com.kingdee.eas.custom.gl.stopstartofinterest.basedata.CTStopAndStratCollection;
import com.kingdee.eas.custom.gl.stopstartofinterest.basedata.CTStopAndStratFactory;
import com.kingdee.eas.custom.gl.stopstartofinterest.basedata.CTStopAndStratInfo;
import com.kingdee.eas.custom.gl.stopstartofinterest.basedata.ICTStopAndStrat;
import com.kingdee.eas.custom.gl.stopstartofinterest.basedata.IInterestCalLog;
import com.kingdee.eas.custom.gl.stopstartofinterest.basedata.InterestCalLogFactory;
import com.kingdee.eas.custom.gl.stopstartofinterest.basedata.InterestCalLogInfo;
import com.kingdee.eas.custom.util.MyLogUtil;
import com.kingdee.eas.custom.util.incomeDis.IncomeDisBean;
import com.kingdee.util.StringUtils;

public class StopStartInterestUtil {
	/**
	 * 标准的分布计算之后的结果，要经过停息，起息操作的兼容处理
	 * @param currPeriod 当前期间
	 * @param info 合同对象
	 * @param chaMap 手续费收入
	 * @param conMap 咨询费收入
	 * @param intMap 利息收入
	 * @throws BOSException 
	 */
	public static void compatibleStartInterest(Context ctx, TenantContractInfo info, Map<String, BigDecimal> chaMap, Map<String, BigDecimal> conMap, Map<String, BigDecimal> intMap) throws BOSException{
		ICTStopAndStrat stopAndStrat = null;
		if (ctx == null) {
			stopAndStrat = CTStopAndStratFactory.getRemoteInstance();
		} else {
			stopAndStrat = CTStopAndStratFactory.getLocalInstance(ctx);;
		}
		Map<String, BigDecimal> oldChaMap = new HashMap<String, BigDecimal>(), oldConMap = new HashMap<String, BigDecimal>(), oldIntMap = new HashMap<String, BigDecimal>();
		loadIncomeDetails(ctx, info.getId().toString(), oldChaMap, oldConMap, oldIntMap);
		CTStopAndStratCollection stopAndStratCollection = stopAndStrat.getCTStopAndStratCollection("where ctNum = '" + info.getNumber() + "' and stopMonth <> startMonth order by stopMonth asc");
		MyLogUtil.writeIncomeCalLog("根据合同号查询到对应起息记录有" + stopAndStratCollection.size() + "条",info.getId().toString());
		for (int i = 0; i < stopAndStratCollection.size(); i++) {
			//合同的停息起息记录对象
			CTStopAndStratInfo stopAndStratInfo = stopAndStratCollection.get(i);
			//合同的停息
			int stopMonth = Integer.valueOf(stopAndStratInfo.getStopMonth());
			//合同的起息
			int startMonth = Integer.valueOf(stopAndStratInfo.getStartMonth());
			//起息月份距离当年12月还剩下的月数
			int leftYearEnd = stopAndStratInfo.getLeftYearEnd();
			int stopMonthLeftYearEnd = leftYearEnd;
			MyLogUtil.writeIncomeCalLog("第" + (i + 1) + "条，" + stopMonth +"停息，" + startMonth + "起息。",info.getId().toString());
			//手续费分摊金额
			BigDecimal ftChaAmt = BigDecimal.ZERO, ftChaAmt1 = BigDecimal.ZERO, ftChaAmt2 = BigDecimal.ZERO, ftChaAmt3 = BigDecimal.ZERO, ftChaAmtAll = BigDecimal.ZERO;
			//咨询费分摊金额
			BigDecimal ftConAmt = BigDecimal.ZERO, ftConAmt1 = BigDecimal.ZERO, ftConAmt2 = BigDecimal.ZERO, ftConAmt3 = BigDecimal.ZERO, ftConAmtAll = BigDecimal.ZERO;
			//利息分摊金额
			BigDecimal ftIntAmt = BigDecimal.ZERO, ftIntAmt1 = BigDecimal.ZERO, ftIntAmt2 = BigDecimal.ZERO, ftIntAmt3 = BigDecimal.ZERO, ftIntAmtAll = BigDecimal.ZERO;
			//遍历
			for (Map.Entry<String, BigDecimal> entry : chaMap.entrySet()) {
				ftChaAmtAll = ftChaAmtAll.add(entry.getValue());
				//历史的
				if (Integer.valueOf(entry.getKey()) < stopMonth) {
					ftChaAmt1 = ftChaAmt1.add(oldChaMap.get(entry.getKey()) == null ? BigDecimal.ZERO : oldChaMap.get(entry.getKey()));
					ftChaAmt2 = ftChaAmt2.add(entry.getValue());
					chaMap.put(entry.getKey(), oldChaMap.get(entry.getKey()));
				} else if (Integer.valueOf(entry.getKey()) >= stopMonth && Integer.valueOf(entry.getKey()) < startMonth) {
					//如果是在这个范围内的
					ftChaAmt = ftChaAmt.add(entry.getValue());
					chaMap.put(entry.getKey(), BigDecimal.ZERO);
				} else {
					ftChaAmt3 = ftChaAmt3.add(entry.getValue());
				}
			}
			for (Map.Entry<String, BigDecimal> entry : conMap.entrySet()) {
				ftConAmtAll = ftConAmtAll.add(entry.getValue());
				if (Integer.valueOf(entry.getKey()) < stopMonth) {
					ftConAmt1 = ftConAmt1.add(oldConMap.get(entry.getKey()) == null ? BigDecimal.ZERO : oldConMap.get(entry.getKey()));
					ftConAmt2 = ftConAmt2.add(entry.getValue());
					conMap.put(entry.getKey(), oldConMap.get(entry.getKey()));
				} else if (Integer.valueOf(entry.getKey()) >= stopMonth && Integer.valueOf(entry.getKey()) < startMonth) {
					//如果是在这个范围内的
					ftConAmt = ftConAmt.add(entry.getValue());
					conMap.put(entry.getKey(), BigDecimal.ZERO);
				} else {
					ftConAmt3 = ftConAmt3.add(entry.getValue());
				}
			}
			for (Map.Entry<String, BigDecimal> entry : intMap.entrySet()) {
				ftIntAmtAll = ftIntAmtAll.add(entry.getValue());
				//历史发生的总额
				if (Integer.valueOf(entry.getKey()) < stopMonth) {
					ftIntAmt1 = ftIntAmt1.add(oldIntMap.get(entry.getKey()) == null ? BigDecimal.ZERO : oldIntMap.get(entry.getKey()));
					ftIntAmt2 = ftIntAmt2.add(entry.getValue());
					intMap.put(entry.getKey(), oldIntMap.get(entry.getKey()));
				} else if (Integer.valueOf(entry.getKey()) >= stopMonth && Integer.valueOf(entry.getKey()) < startMonth) {
					//如果是在这个范围内的
					ftIntAmt = ftIntAmt.add(entry.getValue());
					//只需要在利息计算更新即可
					stopMonthLeftYearEnd++;
					//不包含本年内的收入
					intMap.put(entry.getKey(), BigDecimal.ZERO);
				} else {
					ftIntAmt3 = ftIntAmt3.add(entry.getValue());
				}
			}
//			if (ftChaAmt.compareTo(BigDecimal.ZERO) > 0) {
//				if (ftChaAmt1.subtract(ftChaAmt2).compareTo(BigDecimal.ZERO) > 0) {
//					//如果旧的历史金额比最新测算的历史金额大
//					ftChaAmt = ftChaAmtAll.subtract(ftChaAmt3).subtract(ftChaAmt1);
//				} else if (ftChaAmt1.subtract(ftConAmt2).compareTo(BigDecimal.ZERO) < 0) {
//					//
//					ftChaAmt = ftChaAmtAll.subtract(ftChaAmt3).subtract(ftChaAmt2);
//				}  
//				MyLogUtil.writeIncomeCalLog("第" + (i + 1) + "条，停息期间手续费总共累加金额：" + ftChaAmt,info.getId().toString());
//				//如果分摊金额大于0
//				List<BigDecimal> splitAmount = splitAmount(ftChaAmt, leftYearEnd);
//				printSplitAmt(splitAmount);
//				for (int j = 0; j < splitAmount.size(); j++) {
//					String newMonth = getMonthAfterM(startMonth, j);
//					chaMap.put(newMonth, splitAmount.get(j).add(chaMap.get(newMonth)));
//				}
//			}
//			
//			if (ftConAmt.compareTo(BigDecimal.ZERO) > 0) {
//				//
////				if (ftConAmt1.subtract(ftConAmt2).compareTo(BigDecimal.ZERO) > 0) {
////					//如果旧的历史金额比最新测算的历史金额大
////					ftConAmt = ftConAmtAll.subtract(ftConAmt3).subtract(ftConAmt1).subtract(ftConAmt);
////				} else if (ftConAmt1.subtract(ftConAmt2).compareTo(BigDecimal.ZERO) < 0) {
////					//
////					ftConAmt = ftConAmtAll.subtract(ftConAmt3).subtract(ftConAmt2).subtract(ftConAmt);
////				}  
//				ftConAmt = ftConAmtAll.subtract(ftConAmt1).subtract(ftConAmt3);
//				MyLogUtil.writeIncomeCalLog("第" + (i + 1) + "条，停息期间咨询费总共累加金额：" + ftConAmt,info.getId().toString());
//				//如果分摊金额大于0
//				List<BigDecimal> splitAmount = splitAmount(ftConAmt, leftYearEnd);
//				printSplitAmt(splitAmount);
//				for (int j = 0; j < splitAmount.size(); j++) {
//					String newMonth = getMonthAfterM(startMonth, j);
//					conMap.put(newMonth, splitAmount.get(j).add(conMap.get(newMonth)));
//				}
//			}
//			
//			if (ftIntAmt.compareTo(BigDecimal.ZERO) > 0) {
////				if (ftIntAmt1.subtract(ftIntAmt2).compareTo(BigDecimal.ZERO) > 0) {
////					//如果旧的历史金额比最新测算的历史金额大
////					ftIntAmt = ftIntAmtAll.subtract(ftIntAmt3).subtract(ftIntAmt1);
////				} else if (ftIntAmt1.subtract(ftIntAmt2).compareTo(BigDecimal.ZERO) < 0) {
////					//
////					ftIntAmt = ftIntAmtAll.subtract(ftIntAmt3).subtract(ftIntAmt2);
////				}  
//				ftIntAmt = ftIntAmtAll.subtract(ftIntAmt1).subtract(ftIntAmt3);
//				//分摊金额
//				MyLogUtil.writeIncomeCalLog("第" + (i + 1) + "条，停息期间利息总共累加金额：" + ftIntAmt,info.getId().toString());
//				//如果分摊金额大于0
//				List<BigDecimal> splitAmount = splitAmount(ftIntAmt, leftYearEnd);
//				printSplitAmt(splitAmount);
//				for (int j = 0; j < splitAmount.size(); j++) {
//					String newMonth = getMonthAfterM(startMonth, j);
//					intMap.put(newMonth, splitAmount.get(j).add(intMap.get(newMonth)));
//				}
//			}
			
			splitFun((ftChaAmt1.subtract(ftChaAmt2).negate()).add(ftChaAmt), leftYearEnd, chaMap, startMonth);
			splitFun((ftConAmt1.subtract(ftConAmt2).negate()).add(ftConAmt), leftYearEnd, conMap, startMonth);
			splitFun((ftIntAmt1.subtract(ftIntAmt2).negate()).add(ftIntAmt), leftYearEnd, intMap, startMonth);
			
			BigDecimal allAmt = BigDecimal.ZERO;
			for (Map.Entry<String, BigDecimal> entry : intMap.entrySet()) {
				allAmt = allAmt.add(entry.getValue());
			}
			BigDecimal subtract = allAmt.subtract(ftIntAmtAll);
			BigDecimal tempAmt = intMap.get("202502").add(subtract);
			//
		}
	}
	private static void splitFun(BigDecimal ftAmt, int ftTimes, Map<String, BigDecimal> map, int startMonth){
		System.out.println("分摊金额：" + ftAmt + "\t" + "分摊次数：" + ftTimes);
		
		if (ftAmt.compareTo(BigDecimal.ZERO) != 0) {
			System.out.println("<----------------------------分摊前---------------------------->");
			for (String key : map.keySet()) {
			    System.out.println(key + ": " + map.get(key));
			}
			List<BigDecimal> splitAmount = splitAmount(ftAmt, ftTimes);
//			printSplitAmt(splitAmount);
			for (int j = 0; j < splitAmount.size(); j++) {
				String newMonth = getMonthAfterM(startMonth, j);
				map.put(newMonth, splitAmount.get(j).add(map.get(newMonth)));
			}
			System.out.println("<----------------------------分摊后---------------------------->");
			for (String key : map.keySet()) {
			    System.out.println(key + ": " + map.get(key));
			}
		}
	}
	private static void loadIncomeDetails(Context ctx, String ctId, Map<String, BigDecimal> oldChaMap, Map<String, BigDecimal> oldConMap, Map<String, BigDecimal> oldIntMap)throws BOSException{
		IIncomeDistribution iid;
		ITenantContract itca;
		if (ctx == null) {
			iid = IncomeDistributionFactory.getRemoteInstance();
			itca = TenantContractFactory.getRemoteInstance();
		} else {
			iid = IncomeDistributionFactory.getLocalInstance(ctx);
			itca = TenantContractFactory.getLocalInstance(ctx);
		}
		EntityViewInfo ev=new EntityViewInfo();
		SelectorItemCollection selectors=new SelectorItemCollection();
		selectors.add("*");
		selectors.add("bizNumber.*");
		selectors.add("entrys.*");

		ev.setSelector(selectors);
		FilterInfo fi=new FilterInfo();
		fi.getFilterItems().add(new FilterItemInfo("bizNumber.id",ctId,CompareType.EQUALS));
		ev.setFilter(fi);
		
		TenantContractInfo ctInfo = itca.getTenantContractCollection("select totalInterestNoTax, totalInterest, tenBizType.id, assEntrys.costType.number, assEntrys.taxRateStr where id = '" + ctId + "' and isLast = 1").get(0);
		BigDecimal totalInterestNoTax = ctInfo.getTotalInterestNoTax();
		BigDecimal totalInterest = ctInfo.getTotalInterest();
//		TaxRateCollection rateCollection = itr.getTaxRateCollection("select tax, costType.name where costType.name in ('咨询费', '手续费') and bizType.id = '" + ctInfo.getTenBizType().getId().toString() + "'");
		Map<String, BigDecimal> taxMap = new HashMap<String, BigDecimal>();
		taxMap.put("咨询费", BigDecimal.ZERO);
		   taxMap.put("利息", totalInterest.divide(totalInterestNoTax,2,BigDecimal.ROUND_HALF_EVEN).subtract(BigDecimal.ONE));
		   taxMap.put("手续费", BigDecimal.ZERO);
//		   for (int i = 0; i < rateCollection.size(); i++) {
//			   TaxRateInfo rateInfo = rateCollection.get(i);
//			   if ("咨询费".equals(rateInfo.getCostType().getName())) {
//				   taxMap.put("咨询费", rateInfo.getTax().divide(new BigDecimal(100))); 
//			   }
//			   if ("手续费".equals(rateInfo.getCostType().getName())) {
//				   taxMap.put("手续费", rateInfo.getTax().divide(new BigDecimal(100))); 
//			   }
//		   }
		   TenantContractAssEntryCollection asc = ctInfo.getAssEntrys();
		for (int i = 0; i < asc.size(); i++) {
			TenantContractAssEntryInfo assEntryInfo = asc.get(i);
			if(assEntryInfo.getCostType().getNumber().equals("KXLX_9")){
				//咨询费，利息
				if (assEntryInfo.getTaxRateStr() != null) {
					taxMap.put("咨询费", assEntryInfo.getTaxRateStr().divide(new BigDecimal(100)));
				}
			   }
			if(assEntryInfo.getCostType().getNumber().equals("KXLX_3")){
				//手续费
				   if (assEntryInfo.getTaxRateStr() != null) {
						   taxMap.put("手续费", assEntryInfo.getTaxRateStr().divide(new BigDecimal(100)));
					}
			   }
		}
    	 
// 		noTaxAmount = taxAmount.divide(BigDecimal.ONE.add(taxRate),2,BigDecimal.ROUND_HALF_EVEN);
		IncomeDistributionCollection incomeDisCol=new IncomeDistributionCollection();
		try{
			incomeDisCol=iid.getIncomeDistributionCollection(ev);
		}catch(Exception e){}
		AbstractIncomeDistributionInfo oneIncomeDis = incomeDisCol.get(0);
		for(int j=0;j<oneIncomeDis .getEntrys().size();j++)
		{
			IncomeDistributionEntryInfo idei = oneIncomeDis.getEntrys().get(j);
			if(idei.getIncomeType().equals(incomeType.CONSULTINGFEES)){ //咨询费
				oldConMap.put(idei.getPeriod(), (idei.getDistributionSum()==null?BigDecimal.ZERO:idei.getDistributionSum()).multiply(taxMap.get("咨询费").add(BigDecimal.ONE))); 
	   	     }else if(idei.getIncomeType().equals(incomeType.POUNDAGE)){   //手续费
	   	    	oldChaMap.put(idei.getPeriod(), (idei.getDistributionSum()==null?BigDecimal.ZERO:idei.getDistributionSum()).multiply(taxMap.get("手续费").add(BigDecimal.ONE))); 
	   	     }else if(idei.getIncomeType().equals(incomeType.INTERESTINCOME)){   //利息
	   	    	oldIntMap.put(idei.getPeriod(), (idei.getDistributionSum()==null?BigDecimal.ZERO:idei.getDistributionSum()).multiply(taxMap.get("利息").add(BigDecimal.ONE))); 
	   	     } 	
		}

	}
	public static String getMonthAfterM(int y, int n){
		String yearMonth = String.valueOf(y);
		 // 输入校验
        if (yearMonth == null || yearMonth.length() != 6) {
            throw new IllegalArgumentException("输入格式必须为6位数字（如：202502）");
        }
        
        try {
            // 解析年份和月份
            int year = Integer.parseInt(yearMonth.substring(0, 4));
            int month = Integer.parseInt(yearMonth.substring(4, 6));
            
            // 校验月份有效性
            if (month < 1 || month > 12) {
                throw new IllegalArgumentException("月份必须在01-12之间");
            }
            
            // 计算总月数并进行加减
            long totalMonths = (long) year * 12 + (month - 1);
            totalMonths += n;
            
            // 计算新的年月
            int newYear = (int) (totalMonths / 12);
            int newMonth = (int) (totalMonths % 12) + 1;
            
            // 格式化为字符串
            return String.format("%04d%02d", newYear, newMonth);
            
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("输入必须为纯数字", e);
        }
	}
	/**
	 * 将金额平均分摊每一份，先整除，后取余数
	 * @param amt 金额
	 * @param n 分摊份数
	 * @return 每一份的金额数字
	 */
	public static List<BigDecimal> splitAmount(BigDecimal amt, int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("份数必须大于0");
        }
//        if (amt.compareTo(BigDecimal.ZERO) < 0) {
//            throw new IllegalArgumentException("金额不能为负数");
//        }

        // 使用字符串转换确保精度
        // 转换为分处理
        BigDecimal cents = amt.multiply(BigDecimal.valueOf(100));
        int totalCents = cents.setScale(0, RoundingMode.HALF_UP).intValueExact();

        int averageCents = totalCents / n;
        int remainderCents = totalCents % n;

        List<BigDecimal> result = new ArrayList<BigDecimal>();
        for (int i = 0; i < n - 1; i++) {
//            result.add(new BigDecimal(averageCents / 100.0));
            result.add(new BigDecimal(averageCents / 100.0).setScale(2, RoundingMode.HALF_UP));
        }
        // 最后一份加上余数
        result.add(new BigDecimal((averageCents + remainderCents) / 100.0).setScale(2, RoundingMode.HALF_UP));
        return result;
    }
	private static void printSplitAmt(List<BigDecimal> result){
		System.out.println("分摊金额");
		if (result == null || result.size() == 0) {
			System.out.println("分摊内容为空");
			return;
		}
		System.out.println("分摊" + result.size() + "份");
		for (int i =0; i < result.size(); i++) {
			System.out.println((i + 1) + "：" + result.get(i));
		}
		
	}
	public static int getLeftMonth4CurrentYear12(String yearMonth, String otherMonth){
		 // 输入校验
       if (yearMonth == null || yearMonth.length() != 6) {
           throw new IllegalArgumentException("输入格式必须为6位数字（如：202502）");
       }
       if (otherMonth == null || otherMonth.length() != 6) {
           throw new IllegalArgumentException("输入格式必须为6位数字（如：202502）");
       }
       if (Integer.valueOf(yearMonth) > Integer.valueOf(otherMonth)) {
    	   throw new IllegalArgumentException("比较月份大于被比较月份");
       }
       try {
           // 解析年份和月份
           int year = Integer.parseInt(yearMonth.substring(0, 4));
           int month = Integer.parseInt(yearMonth.substring(4, 6));
           
           // 校验月份有效性
           if (month < 1 || month > 12) {
               throw new IllegalArgumentException("月份必须在01-12之间");
           }
           
           int yearOther = Integer.parseInt(otherMonth.substring(0, 4));
           int monthOther = Integer.parseInt(otherMonth.substring(4, 6));
           
           if (year == yearOther) {
        	   //如果两个不相等
        	   return monthOther - month + 1;
           } else {
        	   return 13 - month;
           }
       } catch (NumberFormatException e) {
           throw new IllegalArgumentException("输入必须为纯数字", e);
       }
	}
	
	public static void addizStartInterest(Context ctx, String startMon, String endMon, String bizNumber) throws BOSException, EASBizException {
		// TODO Auto-generated method stub
		if (StringUtils.isEmpty(startMon) || StringUtils.isEmpty(endMon) || StringUtils.isEmpty(bizNumber)) {
			System.out.println("停息月，起息月，业务合同号为空");
			return;
		}
		ICTStopAndStrat remoteInstance = null;
		if (ctx == null) {
			remoteInstance = CTStopAndStratFactory.getRemoteInstance();
		} else {
			remoteInstance = CTStopAndStratFactory.getLocalInstance(ctx);
		}
		CTStopAndStratInfo info = new CTStopAndStratInfo();
		info.setCtNum(bizNumber);
		info.setStopMonth(endMon);
		info.setStartMonth(startMon);
		remoteInstance.addnew(info);
	}
	
	public static void addLog(Context ctx, InterestCalLogInfo billInfo){
		try {
			IInterestCalLog instance;
			if (ctx == null) {
				instance = InterestCalLogFactory.getRemoteInstance();
			} else {
				instance = InterestCalLogFactory.getLocalInstance(ctx);
			}
			instance.addnew(billInfo);
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (EASBizException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
