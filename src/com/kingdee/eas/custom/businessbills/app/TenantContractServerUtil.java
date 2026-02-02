package com.kingdee.eas.custom.businessbills.app;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Map.Entry;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.basedata.CostTypeFactory;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.bills.TaxRateCollection;
import com.kingdee.eas.custom.bills.TaxRateFactory;
import com.kingdee.eas.custom.bills.TaxRateInfo;
import com.kingdee.eas.custom.businessbills.FactoringUtil;
import com.kingdee.eas.custom.businessbills.RefFeeTypeUtil;
import com.kingdee.eas.custom.businessbills.RevDirectionEnum;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCashEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.TenantContractOtherEntryInfo;
import com.kingdee.eas.custom.businessbills.beforeOrAfterEnum;
import com.kingdee.eas.custom.util.CheckValue;
import com.kingdee.util.NumericExceptionSubItem;

public class TenantContractServerUtil {
    //设置其他字段
	public static void setExData(Context ctx,TenantContractInfo info)throws EASBizException{
		
		//将最后一行租金序列的计划日记写入到期日
		TreeSet<Date> rent = new TreeSet<Date>();
		for (int i = 0; i < info.getEntrys().size(); i++) {
			rent.add(info.getEntrys().get(i).getAppDate());
		}
		info.setEndDate(rent.last());
		
		//先根据日期排序，然后根据款项类型排序，顺序为：1其他款项 2保险费收入 3保险费支出 4其他收入 5其他支出
		
		info.getAssEntrys().sort("planDate");
		
		if(info.getBizTypeDisplay()==null) 
		{
			info.setBizTypeDisplay(info.getTenBizType());	
		} 
		if(info.getTenBizType()==null) 
		{
			info.setTenBizType(info.getBizTypeDisplay());	
		}
		if(info.getReceDate()==null){
			info.setReceDate(new Date());
		}
		

		
		setAmountSumAndTax(ctx, info);
		
		setRebat2Consual(ctx, info);
		
		setSuppliers(info);

	}
	
	
	/**
	 * 校验设备款金额  
	 * 合计保证金
	 */
	public static void checkEquipmentAndDeposit(TenantContractInfo info) throws EASBizException {
		int assEntryRow = info.getAssEntrys().size();
		BigDecimal equipmentAmount = BigDecimal.ZERO;
		BigDecimal depositAmount = BigDecimal.ZERO;
		for (int i = 0; i < assEntryRow; i++) {
			TenantContractAssEntryInfo entryinfo =  info.getAssEntrys().get(i);
			if(CheckValue.getValueIsNull(entryinfo.getCostType())){
				throw new EASBizException(new NumericExceptionSubItem("","基础资产第"+(i+1)+"行款项类型为空"));
			}
			String costType = entryinfo.getCostType().getNumber();
			//款项类型是设备款
			if("KXLX_4".equals(costType)){
				equipmentAmount = equipmentAmount.add(entryinfo.getTaxAmount());
			}
			//款项类型是保证金 并且 收付方向是收
			if("KXLX_2".equals(costType)&&RevDirectionEnum.PROCEEDS.equals(entryinfo.getPayWay())){
				depositAmount = depositAmount.add(entryinfo.getTaxAmount());
			}
		}
		BigDecimal euipment = info.getEuipment() == null ? BigDecimal.ZERO :info.getEuipment();
		String cuId = "";
		if(info.getCU()!=null){	
			cuId= info.getCU().getId() == null?"":info.getCU().getId().toString();
		}
		if(!(euipment.setScale(2,BigDecimal.ROUND_HALF_EVEN).compareTo(equipmentAmount.setScale(2,BigDecimal.ROUND_HALF_EVEN))==0)&&!cuId.equals("IBUAAAAACHrM567U")){
				throw new EASBizException(new NumericExceptionSubItem("","付款情况的设备款总金额不等于本金总额"));
		}
		//表头保证金赋值
		info.setDeposit(depositAmount);
	}
	
	/**
	 * 租金变更计算--还需要携带前两个页签的实收
	 * @param ctx
	 * @param _info
	 */
	public static void setChangeHisRecordEntry(Context ctx,TenantContractInfo _info)
	{
		if(_info.getSrcId()!=null){
			
			/*
			String changeTypeIds=_info.getChangeType(); //以@分隔的多种变更标识拼接，需要转换成文字 //已经取消
			String[] changeTypes=changeTypeIds.split("@");
			String changeTypeStr="";
			if(changeTypeIds.equals("调息变更")){
				changeTypeStr="调息变更";

			}
			else{
				changeTypeStr="资产变更";

			}*/
			String changeTypeStr=_info.getChangeType(); //以传入变更类型为准
			/*
		    for(int i=0;i<changeTypes.length;i++)
			{
			  String oneTypeCode=changeTypes[i];
			  String oneTypeName="";
			  if(oneTypeCode.equals("2")){	 oneTypeName="承租人变更";   }
			  else if(oneTypeCode.equals("3")){	 oneTypeName="租金日变更"; 		}
			  else if(oneTypeCode.equals("4")){	 oneTypeName="提前结清"; 		}
			  else if(oneTypeCode.equals("5")){	 oneTypeName="展期"; 		}
			  else if(oneTypeCode.equals("6")){	 oneTypeName="租金金额变更"; 		}
			  else if(oneTypeCode.equals("7")){	 oneTypeName="调息变更"; 		}
			  else if(oneTypeCode.equals("8")){	 oneTypeName="税率变更"; 		}
			  else{ oneTypeName="未识别变更类型";};

			  if(changeTypeStr.equals("")){
				  changeTypeStr=oneTypeName;
			  }
			  else{
				changeTypeStr+="、"+oneTypeName;  
			  }
			}*/

			Date bizDate=new Date();
			TenantContractCollection tc=null; 
			try{
				tc=TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("select *, entrys.*,assEntrys.*,assEntrys.costType.*,otherEntrys.* where id='"+_info.getSrcId()+"'");
			}catch(Exception e){}
			if(tc==null||tc.size()!=1)
			{
				//没有找到历史合同

			}
			else{
				//先生成本次变更的分录
				TenantContractInfo oldInfo=tc.get(0);
				TenantContractEntryCollection newEc=_info.getEntrys();
				TenantContractEntryCollection oldEc=oldInfo.getEntrys();

				List<TenantContractOtherEntryInfo> details=new ArrayList<TenantContractOtherEntryInfo>();
				TenantContractOtherEntryInfo sum=new TenantContractOtherEntryInfo();
				//合计值初始化
				BigDecimal rentAfterSum=BigDecimal.ZERO;
				BigDecimal principalAfterSum=BigDecimal.ZERO;
				BigDecimal interestAfterSum=BigDecimal.ZERO;
				BigDecimal rentBeforeSum=BigDecimal.ZERO;
				BigDecimal principalBeforeSum=BigDecimal.ZERO;
				BigDecimal interestBeforeSum=BigDecimal.ZERO;

				List<TenantContractEntryInfo> oldList=new ArrayList<TenantContractEntryInfo>();
				List<TenantContractEntryInfo> newList=new ArrayList<TenantContractEntryInfo>();
				for(int i=0;i<oldEc.size();i++)
				{
					oldList.add(oldEc.get(i));
				}
				for(int i=0;i<newEc.size();i++)
				{
					newList.add(newEc.get(i));
				}
				//先处理旧租金明细
				boolean hasChange=false;
				for(int i=0;i<oldList.size();i++)
				{
					TenantContractOtherEntryInfo toe=new TenantContractOtherEntryInfo();
					TenantContractEntryInfo  oldEntry=oldList.get(i);
					String key=oldEntry.getIssue(); //期次作为严格的匹配依据
					int index=-1;
					for(int j=0;j<newList.size();j++){ //循环匹配
						if(key.equals(newList.get(j).getIssue())){
							index=j;break;
						}
					}
					if(index==-1) //未匹配行，删去的租金明细
					{
						hasChange=true;
						//toe.setChangeType(oldEntry.getChangeType());
						toe.setChangeTypeStr(changeTypeStr);

						toe.setRentBefore(oldList.get(i).getAppRent());

						toe.setPrincipalBefore(oldList.get(i).getAppPrincipal());

						toe.setInterestBefore(oldList.get(i).getAppInterest());

						toe.setIssueBefore(oldList.get(i).getIssue());

						toe.setRentDateBefore(oldList.get(i).getAppDate());
						toe.setChangeDate(bizDate);



						toe.setParent(_info);
						rentBeforeSum=rentBeforeSum.add(toe.getRentBefore()==null?BigDecimal.ZERO:toe.getRentBefore());
						principalBeforeSum=principalBeforeSum.add(toe.getPrincipalBefore()==null?BigDecimal.ZERO:toe.getPrincipalBefore());
						interestBeforeSum=interestBeforeSum.add(toe.getInterestBefore()==null?BigDecimal.ZERO:toe.getInterestBefore());

					}
					else{   //匹配上的租金明细

						//toe.setChangeType(oldEntry.getChangeType());
						toe.setChangeTypeStr(changeTypeStr);

						toe.setRentAfter(newList.get(index).getAppRent());
						toe.setRentBefore(oldList.get(i).getAppRent());

						if(toe.getRentAfter().compareTo(toe.getRentBefore())!=0){
							hasChange=true;
						}

						toe.setPrincipalAfter(newList.get(index).getAppPrincipal());
						toe.setPrincipalBefore(oldList.get(i).getAppPrincipal());

						if(toe.getPrincipalAfter().compareTo(toe.getPrincipalBefore())!=0){
							hasChange=true;
						}

						toe.setInterestAfter(newList.get(index).getAppInterest());
						toe.setInterestBefore(oldList.get(i).getAppInterest());

						if(toe.getInterestAfter().compareTo(toe.getInterestBefore())!=0){
							hasChange=true;
						}

						toe.setIssueAfter(newList.get(index).getIssue());
						toe.setIssueBefore(oldList.get(i).getIssue());



						toe.setRentDateAfter(newList.get(index).getAppDate());
						toe.setRentDateBefore(oldList.get(i).getAppDate());

						if(toe.getRentDateAfter().compareTo(toe.getRentDateBefore())!=0){
							hasChange=true;
						}

						toe.setChangeDate(bizDate);
						toe.setParent(_info);

						//需要携带旧单据实收
						TenantContractEntryInfo newEntry =newList.get(index);
						newEntry.setRevDate(oldList.get(i).getRevDate());
						newEntry.setRevRent(oldList.get(i).getRevRent());
						newEntry.setRevPrincipal(oldList.get(i).getRevPrincipal());
						newEntry.setRevInterest(oldList.get(i).getRevInterest());
						newEntry.setRevPunish(oldList.get(i).getRevPunish());
						newEntry.setNotRent((newEntry.getAppRent()==null?BigDecimal.ZERO:newEntry.getAppRent()).subtract(oldList.get(i).getRevRent()==null?BigDecimal.ZERO:oldList.get(i).getRevRent()));

						newList.remove(index);

						rentBeforeSum=rentBeforeSum.add(toe.getRentBefore()==null?BigDecimal.ZERO:toe.getRentBefore());
						principalBeforeSum=principalBeforeSum.add(toe.getPrincipalBefore()==null?BigDecimal.ZERO:toe.getPrincipalBefore());
						interestBeforeSum=interestBeforeSum.add(toe.getInterestBefore()==null?BigDecimal.ZERO:toe.getInterestBefore());
						rentAfterSum=rentAfterSum.add(toe.getRentAfter()==null?BigDecimal.ZERO:toe.getRentAfter());
						principalAfterSum=principalAfterSum.add(toe.getPrincipalAfter()==null?BigDecimal.ZERO:toe.getPrincipalAfter());
						interestAfterSum=interestAfterSum.add(toe.getInterestAfter()==null?BigDecimal.ZERO:toe.getInterestAfter());
					}


					details.add(toe);
				}
				//如果新租金明细还有未被匹配的，则为新增明细
				if(newList.size()>0){
					hasChange=true;
					for(int i=0;i<newList.size();i++)
					{
						TenantContractOtherEntryInfo toe=new TenantContractOtherEntryInfo();

						//toe.setChangeType();
						toe.setChangeTypeStr(changeTypeStr);
						toe.setRentAfter(newList.get(i).getAppRent());

						toe.setPrincipalAfter(newList.get(i).getAppPrincipal());

						toe.setInterestAfter(newList.get(i).getAppInterest());

						toe.setIssueAfter(newList.get(i).getIssue());
						;
						toe.setRentDateAfter(newList.get(i).getAppDate());

						toe.setChangeDate(bizDate);

						toe.setParent(_info);

						rentAfterSum=rentAfterSum.add(toe.getRentAfter()==null?BigDecimal.ZERO:toe.getRentAfter());
						principalAfterSum=principalAfterSum.add(toe.getPrincipalAfter()==null?BigDecimal.ZERO:toe.getPrincipalAfter());
						interestAfterSum=interestAfterSum.add(toe.getInterestAfter()==null?BigDecimal.ZERO:toe.getInterestAfter());

						details.add(toe);
					}

				}
				//sum.setChangeType(oldEntry.getChangeType());
				sum.setChangeTypeStr(changeTypeStr);

				sum.setRentAfter(rentAfterSum);
				sum.setRentBefore(rentBeforeSum);
				sum.setPrincipalAfter(principalAfterSum);
				sum.setPrincipalBefore(principalBeforeSum);
				sum.setInterestAfter(interestAfterSum);
				sum.setInterestBefore(interestBeforeSum);

				sum.setIssueAfter("合计：");
				sum.setChangeDate(bizDate);
				sum.setParent(_info);


				_info.getOtherEntrys().clear();
				//先添加合计行
				_info.getOtherEntrys().add(sum);
				//循环添加明细行
				for(int i=0;i<details.size();i++)
				{
					_info.getOtherEntrys().add(details.get(i));		
				}
                /*
				if(!hasChange)
				{
			
				}
				*/
				//改成按变更类型判定
				if(!(changeTypeStr.equals("租金变更")||changeTypeStr.equals("调息变更")||changeTypeStr.equals("手动变更"))){
					//如果没有任何租金计划变更	
					//把新生成的分录全部去掉，只留旧的
					_info.getOtherEntrys().clear();	
					
				}

				if(oldInfo.getOtherEntrys()!=null){
					//将历史变更全部带过来
					for(int i=0;i<oldInfo.getOtherEntrys().size();i++)
					{
						TenantContractOtherEntryInfo toe=new TenantContractOtherEntryInfo();
						TenantContractOtherEntryInfo oldEntry=oldInfo.getOtherEntrys().get(i);
						toe.setChangeType(oldEntry.getChangeType());
						toe.setChangeTypeStr(oldEntry.getChangeTypeStr());
						toe.setRentAfter(oldEntry.getRentAfter());
						toe.setRentBefore(oldEntry.getRentBefore());
						toe.setPrincipalAfter(oldEntry.getPrincipalAfter());
						toe.setPrincipalBefore(oldEntry.getPrincipalBefore());
						toe.setInterestAfter(oldEntry.getInterestAfter());
						toe.setInterestBefore(oldEntry.getInterestAfter());
						toe.setIssueAfter(oldEntry.getIssueAfter());
						toe.setIssueBefore(oldEntry.getIssueBefore());
						toe.setRentDateAfter(oldEntry.getRentDateAfter());
						toe.setRentDateBefore(oldEntry.getRentDateBefore());
						toe.setChangeDate(oldEntry.getChangeDate());
						toe.setParent(_info);
						_info.getOtherEntrys().add(toe);
					}
				}

				//不需要处理资金计划分录的收款信息
				/*int k=0;
				if(oldInfo.getAssEntrys()!=null){
					for(int i=0;i<_info.getAssEntrys().size();i++)
					{

						int index=-1;
						if(_info.getAssEntrys().get(i).getCostType()==null){
							continue;
						}
						String key=_info.getAssEntrys().get(i).getCostType().getId().toString();
						if(_info.getAssEntrys().get(i).getCostType().getName().equals("手续费")){

							System.out.println("测试");
						}

						RevDirectionEnum key2=_info.getAssEntrys().get(i).getPayWay();
						for(int j=0;j<oldInfo.getAssEntrys().size();j++)
						{
							if(oldInfo.getAssEntrys().get(j).getCostType()!=null&&oldInfo.getAssEntrys().get(j).getCostType().getId().toString().equals(key)&&oldInfo.getAssEntrys().get(j).getPayWay().equals(key2))
							{
								index=j;break;
							}
						}
						if(index>=0){
							_info.getAssEntrys().get(i).setActualDate(oldInfo.getAssEntrys().get(index).getActualDate());
							_info.getAssEntrys().get(i).setActualAmount(oldInfo.getAssEntrys().get(index).getActualAmount());
							_info.getAssEntrys().get(i).setActualAmount(oldInfo.getAssEntrys().get(index).getActualAmount());
							_info.getAssEntrys().get(i).setTaxInfo(oldInfo.getAssEntrys().get(index).getTaxInfo());
							_info.getAssEntrys().get(i).setCancelAmount(oldInfo.getAssEntrys().get(index).getCancelAmount());
							_info.getAssEntrys().get(i).setNotCancelAmount((_info.getAssEntrys().get(i).getTaxAmount()==null?BigDecimal.ZERO:_info.getAssEntrys().get(i).getTaxAmount()).subtract(oldInfo.getAssEntrys().get(index).getCancelAmount()==null?BigDecimal.ZERO:oldInfo.getAssEntrys().get(index).getCancelAmount()));
						}
					}

				}
*/

				//	try {
				//		ContractChangeFactory.getLocalInstance(ctx).genByContractDiff(oldInfo, _info);
				//	} catch (BOSException e) {
				//		e.printStackTrace();
				//	}
			}

			_info.setSrcId(null);
			_info.setChangeType(null);
		}
	}


	/**
	 * 根据收付情况中的 收付对象用/拼接，并赋值至表头供应商字段
	 * @param info
	 */
	public static void setSuppliers(TenantContractInfo info) {
		if(CheckValue.getValueIsNull(info.getSuppliers())){
		
		int row = info.getAssEntrys().size();
		HashSet<String> Set = new HashSet<String>();
		for (int i = 0; i < row; i++) {
			TenantContractAssEntryInfo entryInfo = info.getAssEntrys().get(i);
			if(!entryInfo.getCostType().getName().equals("设备款"))//只要设备款的
			{
				continue;	
			}
			if(entryInfo.getRevObject()!=null){
				Set.add(entryInfo.getRevObject().getName());
			}
		}
		String a = "";
		for (String supplier : Set) {
			if(a.equals("")){
				a = supplier;
			}else{
				a += "/"+supplier;
			}
		}
		info.setSuppliers(a);
		}
	}

	/**
	 * 根据租金序列中:应收利息、应收租金,汇总至表头字段:租金总额、利息总额
	 * 根据业务类型+款项类型找到对应的税率，并赋值至租金序列分录中税率。再根据税率计算税后利息。
	 * @param ctx
	 * @param info
	 * @param row
	 * @throws EASBizException
	 * @throws BOSException 
	 */
	public static void setAmountSumAndTax(Context ctx, TenantContractInfo info)
	throws EASBizException {
		int entryRow = info.getEntrys().size();
		int assEntryRow = info.getAssEntrys().size();

		//业务类型
		if(CheckValue.getValueIsNull(info.getTenBizType())&&!CheckValue.getValueIsNull(info.getSourceSys())){
			throw new EASBizException(new NumericExceptionSubItem("","合同业务编号为："+info.getNumber()+"的业务类型为空,请维护"));
		}
		BigDecimal appRent =new BigDecimal(0.0000);
		BigDecimal appInterest =new BigDecimal(0.0000);
		TaxRateInfo taxinfo = null;
		TaxRateInfo taxAssinfo = null;
		BigDecimal tax =new BigDecimal(0.0000);
		BigDecimal oneAddTax = BigDecimal.ZERO;
		BigDecimal noTaxInterest = BigDecimal.ZERO;
//		BigDecimal totalNoTaxInterest = BigDecimal.ZERO ;
		BigDecimal sumNoTaxInterest = BigDecimal.ZERO;

		Map <String, Object> map = new TreeMap<String, Object>();

		//根据业务类型和费用类型，给收付计划的税率赋值
		taxAssinfo = setAssEntryTax(ctx, info, assEntryRow, taxAssinfo,map);

		for (int i = 0; i < entryRow; i++) {
			CostTypeInfo costType ;
			Map <String, Object> rentMap = new HashMap<String, Object>();
			TaxRateCollection taxCollect;
			//遍历租金序列分录
			TenantContractEntryInfo rentInfo = info.getEntrys().get(i);
			//如果未收租金等于空
//			if(CheckValue.getValueIsNull(rentInfo.getNotRent())){
//				rentInfo.setNotRent(rentInfo.getAppRent());
//			}else{
				BigDecimal revRent = rentInfo.getRevRent()==null?BigDecimal.ZERO:rentInfo.getRevRent();
				BigDecimal tenNotRent = rentInfo.getAppRent().subtract(revRent);
				rentInfo.setNotRent(tenNotRent);
//			}

			//如果应收租金为空
			if(CheckValue.getValueIsNull(rentInfo.getAppRent())){
				throw new EASBizException(new NumericExceptionSubItem("","合同业务编号为："+info.getNumber()+"的租金序列第"+(i+1)+"行应收租金为空"));
			}
			//如果应收利息为空
			if(CheckValue.getValueIsNull(rentInfo.getAppInterest())){
				throw new EASBizException(new NumericExceptionSubItem("","合同业务编号为："+info.getNumber()+"的租金序列第"+(i+1)+"行应收利息为空"));
			}
			try {
				if(CheckValue.getValueIsNull(rentInfo.getTaxRateStr())){
					taxCollect = TaxRateFactory.getLocalInstance(ctx).getTaxRateCollection("select *,taxRate.* where bizType = '"+info.getTenBizType().getId().toString()+"' and (costType.name = '租金' or costType.name = '罚息') and startUsing = 1");
					if(taxCollect.size()<=0){
						throw new EASBizException(new NumericExceptionSubItem("","找不到业务类型为:"+info.getTenBizType()+"，款项类型为:租金或罚息的税率"));
					}
					taxinfo = taxCollect.get(0);
					rentInfo.setTaxRateStr(taxinfo.getTax());
					// Richard-2023-Start
					if(RefFeeTypeUtil.isEnableRefFeeType(ctx)) {
						// 租金序列不需要处理
					}
					// Richard-2023-End
					tax = taxinfo.getTax().divide(new BigDecimal(100));
				}else{
					rentInfo.setTaxRateStr(rentInfo.getTaxRateStr());
					tax = rentInfo.getTaxRateStr().divide(new BigDecimal(100));
				}
			} catch (Exception e) {
				e.printStackTrace();
				throw new EASBizException(new NumericExceptionSubItem("","找不到业务类型为:"+info.getTenBizType()+"，款项类型为:租金或罚息的税率"));
			}
//			appRent = appRent.add(rentInfo.getAppRent());//累计租金总额
//			appInterest = appInterest.add(rentInfo.getAppInterest());//累计利息总额
//			sumNoTaxInterest = noTaxInterest.add(sumNoTaxInterest) ;//累计税后利息总额
//
//			//1+税率
//			oneAddTax = BigDecimal.ONE.add(tax);
//			//判断是否为最后一行租金序列
//			if(i==(entryRow-1)){
//				//表头税后利息总额
//				totalNoTaxInterest = appInterest.divide(oneAddTax,2,RoundingMode.HALF_EVEN);
//				//税后利息   =  税后利息总额- 累计税后分录利息总额
//				noTaxInterest =  totalNoTaxInterest.subtract(sumNoTaxInterest);
//				info.setTotalRent(appRent);//租金总额
//				info.setTotalInterest(appInterest);//利息总额
//				info.setTotalInterestNoTax(totalNoTaxInterest);//税后利息总额
//			}else{
//				//税后利息 = 应收利息/税率
//				noTaxInterest = rentInfo.getAppInterest().divide(oneAddTax,2,RoundingMode.HALF_EVEN);
//			}
//			rentInfo.setNoTaxInterest(noTaxInterest);

			//1+税率
			oneAddTax = BigDecimal.ONE.add(tax);
			//税后利息 = 应收利息/(1+税率)
			noTaxInterest = rentInfo.getAppInterest().divide(oneAddTax,2,RoundingMode.HALF_EVEN);
			sumNoTaxInterest = noTaxInterest.add(sumNoTaxInterest) ;
			//租金序列行 税后利息
			rentInfo.setNoTaxInterest(noTaxInterest);

			appRent = appRent.add(rentInfo.getAppRent());//累计租金总额
			appInterest = appInterest.add(rentInfo.getAppInterest());//累计利息总额
			
			try {
				costType = CostTypeFactory.getLocalInstance(ctx).getCostTypeInfo("where name ='租金'");
			} catch (Exception e) {
				throw new EASBizException(new NumericExceptionSubItem("","找不到叫租金的款项类型"));
			}
			rentMap.put("计划日期", rentInfo.getAppDate());//应收日期
			rentMap.put("款项类型", costType);
			rentMap.put("金额", rentInfo.getAppRent());//应收租金
			rentMap.put("期次", rentInfo.getIssue());//期次
			rentMap.put("收付", "0");//收付方向  ：收
			if(CheckValue.getValueIsNull(rentInfo.getAppDate())){
				throw new EASBizException(new NumericExceptionSubItem("","租金序列第"+(i+1)+"行，应收日期为空"));
			}
			map.put(rentInfo.getAppDate().toString()+0, rentMap);
		}

		System.out.println(map);

		if(info.getCashEntry().size()>0){
			info.getCashEntry().clear();
		}
		for (Entry<String, Object> entry : map.entrySet()) {
			TenantContractCashEntryInfo CashEntryInfo = new TenantContractCashEntryInfo();
			CashEntryInfo.setId(BOSUuid.create(CashEntryInfo.getBOSType()));
			Map<String, Object> map2 =  (Map<String, Object>) entry.getValue();
			BigDecimal amount =BigDecimal.ZERO;
			if(beforeOrAfterEnum.before.equals(map2.get("期次"))){
				cashOrderByIssue(info, CashEntryInfo, map2, amount);
			}
		}
		for (Entry<String, Object> entry : map.entrySet()) {
			TenantContractCashEntryInfo CashEntryInfo = new TenantContractCashEntryInfo();
			CashEntryInfo.setId(BOSUuid.create(CashEntryInfo.getBOSType()));
			Map<String, Object> map2 =  (Map<String, Object>) entry.getValue();
			BigDecimal amount =BigDecimal.ZERO;
			if(!(beforeOrAfterEnum.before.equals(map2.get("期次"))||beforeOrAfterEnum.after.equals(map2.get("期次")))){
				cashOrderByIssue(info, CashEntryInfo, map2, amount);
			}
		}
		for (Entry<String, Object> entry : map.entrySet()) {
			TenantContractCashEntryInfo CashEntryInfo = new TenantContractCashEntryInfo();
			CashEntryInfo.setId(BOSUuid.create(CashEntryInfo.getBOSType()));
			Map<String, Object> map2 =  (Map<String, Object>) entry.getValue();
			BigDecimal amount =BigDecimal.ZERO;
			if(beforeOrAfterEnum.after.equals(map2.get("期次"))){
				cashOrderByIssue(info, CashEntryInfo, map2, amount);
			}
		}
		//保证金返还，以返回保证金扣减现金流表中的租金，从后向前
		//找到返还的保证金
		//除返还保证金，从后向前循环
		BigDecimal sumAmount = BigDecimal.ZERO;
		BigDecimal balance = BigDecimal.ZERO;
		Set<TenantContractCashEntryInfo> set = new HashSet<TenantContractCashEntryInfo>();
		for (int j = 0; j < info.getCashEntry().size(); j++) {
			TenantContractCashEntryInfo cashEntryInfo = info.getCashEntry().get(info.getCashEntry().size()-1);
			BigDecimal lastAmount = cashEntryInfo.getAmount(); 
			if(lastAmount.compareTo(BigDecimal.ZERO)==-1){
				sumAmount =sumAmount.add(info.getCashEntry().get(info.getCashEntry().size()-(j+2)).getAmount());
				balance = lastAmount.add(sumAmount);
				if(balance.compareTo(BigDecimal.ZERO)!=1){
					//set.add(cashEntryInfo);
					set.add(info.getCashEntry().get(info.getCashEntry().size()-(j+2)));
				}else{
					info.getCashEntry().get(info.getCashEntry().size()-(j+2)).setAmount(balance);
					set.add(cashEntryInfo);
					break;
					//int i = 1/0;
				}
			}
		}
		for (TenantContractCashEntryInfo cashEntryInfo : set) {
			info.getCashEntry().remove(cashEntryInfo);
		}
		info.setTotalRent(appRent);//租金总额合计
		info.setTotalInterest(appInterest);//利息总额合计
		info.setTotalInterestNoTax(sumNoTaxInterest);//税后利息合计
		
		//设备款
		BigDecimal euipment = info.getEuipment() == null ? BigDecimal.ZERO :info.getEuipment();
		//首付款
		BigDecimal initialPayment = info.getInitialPayment() == null ? BigDecimal.ZERO :info.getInitialPayment();
		//租金总额=设备款-首付款+利息总额
		BigDecimal total = euipment.subtract(initialPayment).add(appInterest);
		BigDecimal dif = total.subtract(appRent).setScale(2,BigDecimal.ROUND_HALF_EVEN);
		String cuId = "";
		if(info.getCU()!=null){	
			cuId = info.getCU().getId() == null?"":info.getCU().getId().toString();
		}
		if(dif.compareTo(BigDecimal.ZERO)!=0&&!cuId.equals("IBUAAAAACHrM567U")){
			throw new EASBizException(new NumericExceptionSubItem("","租金总额=设备款-首付款+利息总额,差额为:"+dif.setScale(2,BigDecimal.ROUND_HALF_EVEN)));
		}
	}


	public static void cashOrderByIssue(TenantContractInfo info,
			TenantContractCashEntryInfo CashEntryInfo,
			Map<String, Object> map2, BigDecimal amount) {
		Date planDate = (Date) map2.get("计划日期");
		CostTypeInfo costType = (CostTypeInfo) map2.get("款项类型");
		String issue = (String) map2.get("期次").toString();
		String payWay = (String) map2.get("收付");
		if("1".equals(payWay)){
			amount = (BigDecimal) map2.get("金额");
			amount = amount.multiply(new BigDecimal(-1));
		}else if("0".equals(payWay)){
			amount = (BigDecimal) map2.get("金额");
		}
		CashEntryInfo.setPlanDate(planDate);
		CashEntryInfo.setCostType(costType);
		CashEntryInfo.setAmount(amount);
		CashEntryInfo.setIssue(issue);
		info.getCashEntry().add(CashEntryInfo);
	}
	
	  public static void setRebat2Consual(Context ctx, TenantContractInfo info)throws EASBizException{
			// TODO Auto-generated method stub
		  int assEntryRow = info.getAssEntrys().size();
		  CostTypeInfo costType =null;
		  try{
			  costType = CostTypeFactory.getLocalInstance(ctx).getCostTypeCollection("where number = 'KXLX_9'").get(0);
		  }catch(Exception e){
			  throw new EASBizException(new NumericExceptionSubItem("","找不到编码为KXLX_9的款项类型"));
		  }
		  for (int i = 0; i < assEntryRow; i++) {
			  TenantContractAssEntryInfo entryInfo = info.getAssEntrys().get(i);
			  String number = entryInfo.getCostType().getNumber();
			  if ("KXLX_8".equals(number)) {
				  //如果是返利收入
				  entryInfo.setCostType(costType);
			  }
		  }
		  info.setConsult(info.getConsult().add(info.getRebate()));
		  info.setRebate(BigDecimal.ZERO);
	}
	/**
	 * 根据业务类型和费用类型，给收付计划的税率赋值
	 * @param ctx
	 * @param info
	 * @param assEntryRow
	 * @param taxAssinfo
	 * @param map 
	 * @param list 
	 * @return
	 * @throws EASBizException
	 */
	public static TaxRateInfo setAssEntryTax(Context ctx, TenantContractInfo info,
			int assEntryRow, TaxRateInfo taxAssinfo, Map<String, Object> map) throws EASBizException {
		TaxRateCollection taxCollectAss;
		for (int i = 0; i < assEntryRow; i++) {

			String costType;
			Map <String, Object> assMap = new HashMap<String, Object>();
			TenantContractAssEntryInfo entryInfo = info.getAssEntrys().get(i);
			//如果未核销金额为空，未核销金额等于应收金额
//			if(CheckValue.getValueIsNull(entryInfo.getNotCancelAmount())){
//				entryInfo.setNotCancelAmount(entryInfo.getTaxAmount());
//			}else{
				BigDecimal cancelAmount = entryInfo.getCancelAmount()==null?BigDecimal.ZERO:entryInfo.getCancelAmount();
				BigDecimal assNotCancelAmount = entryInfo.getTaxAmount().subtract(cancelAmount);
				entryInfo.setNotCancelAmount(assNotCancelAmount);
//			}

			if(CheckValue.getValueIsNull(entryInfo.getCostType())){
				throw new EASBizException(new NumericExceptionSubItem("","合同业务编号为："+info.getNumber()+",基础资产第"+(i+1)+"行款项类型为空"));
			}
			costType = entryInfo.getCostType().getId().toString();
			try {
				if(CheckValue.getValueIsNull(entryInfo.getTaxRateStr())){
					taxCollectAss = TaxRateFactory.getLocalInstance(ctx).getTaxRateCollection("where bizType = '"+info.getTenBizType().getId().toString()+"' and costType = '"+costType+"' and startUsing = 1");
					if(taxCollectAss.size()<=0){
						entryInfo.setTaxRateStr(null);
					}else{
						taxAssinfo = taxCollectAss.get(0);
						entryInfo.setTaxRateStr(taxAssinfo.getTax());
						// Richard-2023-Start
						if(RefFeeTypeUtil.isEnableRefFeeType(ctx)) {
							CostTypeInfo ctInfo = RefFeeTypeUtil.getCostTypeInfoById(ctx, costType);
							if(RefFeeTypeUtil.feeTypeNameNeedChangeRate().contains(ctInfo.getName())
									&& info.getRefFeeType() != null) {
								BigDecimal refRate = RefFeeTypeUtil.getRateByFeeTypeName(ctx, info.getRefFeeType());
								entryInfo.setTaxRateStr(refRate);
							}
						}
						// Richard-2023-End
					}
				}else{
					entryInfo.setTaxRateStr(entryInfo.getTaxRateStr());
				}
			} catch (Exception e) {
				e.printStackTrace();
				throw new EASBizException(new NumericExceptionSubItem("","找不到业务类型为:"+info.getTenBizType()+"，款项类型为:"+entryInfo.getCostType().getName()+"的税率"));
			}

			String number = entryInfo.getCostType().getNumber();
			if(number.equals("KXLX_2")||number.equals("KXLX_3")||number.equals("KXLX_4")||number.equals("KXLX_9")||number.equals("KXLX_11")){
			if(entryInfo.getPayWay().equals(RevDirectionEnum.PAYMENT)||entryInfo.getPayWay().equals(RevDirectionEnum.PAYMENT_deduction)){
				assMap.put("收付", "1");//收付方向 ：付
			}else{
				assMap.put("收付", "0");//收付方向： 收
			}
			//如果是小微C合同。计划日期=计划日期(小微字段实体添加字段，需要重新查询)
			TenantContractInfo ainfo = null;
			try{
			if(info.getId()!=null){
				FilterInfo fi=new FilterInfo();
				fi.getFilterItems().add(new FilterItemInfo("id",info.getId().toString(),CompareType.EQUALS));
				if(TenantContractFactory.getLocalInstance(ctx).exists(fi)){
				ainfo = TenantContractFactory.getLocalInstance(ctx).getTenantContractInfo(new ObjectUuidPK(info.getId()));
				}
				else{
				ainfo=info;	
				}
			}
			else{
				ainfo=info;
			}
			}catch(Exception e){
				
			}
			if(ainfo.isIsXW()){
				assMap.put("计划日期", entryInfo.getPlanDate());
			}else {
				//收入分布现金流 为前期或者空
				if(beforeOrAfterEnum.before.equals(entryInfo.getBeginEnd())||CheckValue.getValueIsNull(entryInfo.getBeginEnd())){
					assMap.put("计划日期", info.getStartDate());//手工合同  计划日期为起租日  
				}else{
					assMap.put("计划日期", entryInfo.getPlanDate());//非手工合同
				}
			}
			//收入分布现金流为空  && 计划日期等于起租日
			if(CheckValue.getValueIsNull(entryInfo.getBeginEnd())&&entryInfo.getPlanDate().equals(info.getStartDate())){
				assMap.put("期次", beforeOrAfterEnum.before);//期次 为起租日
			}else{
				assMap.put("期次", entryInfo.getBeginEnd());//期次
			}
			assMap.put("款项类型", entryInfo.getCostType());//款项类型
			assMap.put("金额", entryInfo.getTaxAmount());//金额
			if(CheckValue.getValueIsNull(entryInfo.getPlanDate())){	
				throw new EASBizException(new NumericExceptionSubItem("","基础资产第"+(i+1)+"行，计划日期为空"));
			}
			map.put(entryInfo.getPlanDate().toString()+"abc"+i, assMap);
			}
		}
		return taxAssinfo;
	}
}
