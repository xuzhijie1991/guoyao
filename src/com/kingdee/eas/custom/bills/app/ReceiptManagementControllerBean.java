package com.kingdee.eas.custom.bills.app;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.base.permission.ContextUtils;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.basedata.BankAccountInfo;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.bills.AdvanceManagementEntryCollection;
import com.kingdee.eas.custom.bills.AdvanceManagementEntryFactory;
import com.kingdee.eas.custom.bills.AdvanceManagementEntryInfo;
import com.kingdee.eas.custom.bills.AdvanceManagementFactory;
import com.kingdee.eas.custom.bills.AdvanceManagementInfo;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryCollection;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryFactory;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryInfo;
import com.kingdee.eas.custom.bills.ReceiptManagementInfo;
import com.kingdee.eas.custom.businessbills.FactoringUtil;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.tenantStatus;
import com.kingdee.eas.custom.util.CheckValue;
import com.kingdee.util.NumericExceptionSubItem;

public class ReceiptManagementControllerBean extends AbstractReceiptManagementControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.bills.app.ReceiptManagementControllerBean");

    @Override
    protected IObjectPK _save(Context ctx, IObjectValue model)
    throws BOSException, EASBizException {
    	ReceiptManagementInfo info  = (ReceiptManagementInfo)model;
    	int row = info.getEntrys().size();
    	for (int i = 0; i < row; i++) {
			ReceiptManagementEntryInfo entryInfo = info.getEntrys().get(i);
    	    if(entryInfo.getReceDate()==null){
    	    	entryInfo.setReceDate(new Date());
    	    }
    	}
    	
    	Map<String ,BigDecimal>checkMap=new HashMap<String, BigDecimal>();

    	//非首次投放或保证金抵扣的单据不反写合同实收
    	if(!info.containsKey("putPayment")||!info.containsKey("MarginDeduction")){

    		saveToContract(ctx, info, row);


    		boolean isSys = false;
    		//循环判断 来源系统是否存
    		for (int i = 0; i < row; i++) {
    			ReceiptManagementEntryInfo entryInfo = info.getEntrys().get(i);
    			//如果来源系统 有一次不是空
    			
    			if(entryInfo.getSourceSys()==null){
    				entryInfo.setSourceSys("手工新增");
    			}
    			if(!"手工新增".equals(entryInfo.getSourceSys())){
    				isSys =true;
    			}
    			
    			//款项类型为预收或退款、结算方式为红冲时，新增预收单数据
    			if("预收".equals(entryInfo.getCostType().getName())||"退款".equals(entryInfo.getCostType().getName())|| "JSFS_6".equals(entryInfo.getPayFund().getNumber())){
    				AdvanceManagementEntryInfo adentry  = new AdvanceManagementEntryInfo();
    				AdvanceManagementInfo adinfo;
					AdvanceManagementEntryCollection advc = AdvanceManagementEntryFactory.getLocalInstance(ctx).getAdvanceManagementEntryCollection("select * , parent where eBankNumber = '"+entryInfo.getEBankNumber()+"'");
					if(advc.size()>0){
						BOSUuid id = advc.get(0).getParent().getId();
						adinfo = AdvanceManagementFactory.getLocalInstance(ctx).getAdvanceManagementInfo(new ObjectUuidPK(id));
						adentry.setSupplier(entryInfo.getRevObject());
						//结算方式为红冲，预收单金额为：收款单金额*-1
						if("JSFS_6".equals(entryInfo.getPayFund().getNumber())){
							adentry.setAmount(entryInfo.getClaimAmount().multiply(new BigDecimal(-1)));
						}else{
							adentry.setAmount(entryInfo.getClaimAmount());
						}
						adentry.setEBankNumber(entryInfo.getEBankNumber());
						adentry.setBankDate(entryInfo.getBankDate());
						adentry.setCashAmount(entryInfo.getReceiptAmount());
						adentry.setBankAccountName(entryInfo.getBankAccountName());
						adentry.setNoToVoucher(true);
						adentry.setReceDate(entryInfo.getReceDate());
						adinfo.getEntrys().add(adentry);
						IObjectPK oldid  = AdvanceManagementFactory.getLocalInstance(ctx).save(adinfo);
						entryInfo.setAdvId(oldid.toString());
						entryInfo.setIsVerification(true);
					}else{
						AdvanceManagementInfo advinfo = new AdvanceManagementInfo();
						AdvanceManagementEntryInfo adventry = new AdvanceManagementEntryInfo();
						adventry.setSupplier(entryInfo.getRevObject());
						
						if("JSFS_6".equals(entryInfo.getPayFund().getNumber())){
							adventry.setAmount(entryInfo.getClaimAmount().multiply(new BigDecimal(-1)));
						}else{
							adventry.setAmount(entryInfo.getClaimAmount());
						}
						
						
						adventry.setEBankNumber(entryInfo.getEBankNumber());
						adventry.setBankDate(entryInfo.getBankDate());
						adventry.setCashAmount(entryInfo.getReceiptAmount());
						adventry.setBankAccountName(entryInfo.getBankAccountName());
						adventry.setReceDate(entryInfo.getReceDate());
						adventry.setNoToVoucher(true);
						if(info.getCU()!=null){
							advinfo.setCU(info.getCU());
						}
						advinfo.getEntrys().add(adventry);
						IObjectPK id  = AdvanceManagementFactory.getLocalInstance(ctx).addnew(advinfo);
						entryInfo.setAdvId(id.toString());
						entryInfo.setIsVerification(true);
					}
    			}

    			//检查同网银编码收款金额是否一致
    			BigDecimal rs=BigDecimal.ZERO;
    			BigDecimal newRs=BigDecimal.ZERO;
    			String key=entryInfo.getEBankNumber();
    			if(!key.equals("")){//网银编码为空的不校验
    				if(checkMap.containsKey(key))
    				{

    					rs=checkMap.get(key);
    					newRs=entryInfo.getReceiptAmount()==null?BigDecimal.ZERO:entryInfo.getReceiptAmount();
    					if(rs.compareTo(newRs)==0)
    					{

    					}
    					else{
    						throw new EASBizException(new NumericExceptionSubItem("","第"+(i+1)+"行租金收款，网银编码下的收款金额不一致，网银编码:"+key+" 旧:"+rs+" 新:"+newRs));
    					}
    				}
    				else{
    					ReceiptManagementEntryCollection rc=	ReceiptManagementEntryFactory.getLocalInstance(ctx).getReceiptManagementEntryCollection("where eBankNumber='"+key+"'");
    					if(rc.size()==0)
    					{
    						checkMap.put(key, entryInfo.getReceiptAmount()==null?BigDecimal.ZERO:entryInfo.getReceiptAmount());
    					}
    					else{
    						rs=rc.get(0).getReceiptAmount()==null?BigDecimal.ZERO:rc.get(0).getReceiptAmount();
    						newRs=entryInfo.getReceiptAmount()==null?BigDecimal.ZERO:entryInfo.getReceiptAmount();
    						if(rs.compareTo(newRs)==0)
    						{

    						}
    						else{
    							throw new EASBizException(new NumericExceptionSubItem("","第"+(i+1)+"行租金收款，网银编码下的收款金额不一致，网银编码:"+key+" 旧:"+rs+" 新:"+newRs));
    						}

    					}
    				}
    			}
    			//检查结束

    		}

    		setNoClaimBySrcSys(info, row, isSys);
    	}
    	IObjectPK pk = super._save(ctx, model);
    	//
    	try {
    		ReceiptManagementInfo dbinfo = this.getReceiptManagementInfo(ctx, pk);
    		BigDecimal enoClaimAmount = FactoringUtil.caculateENoClaimAmount(
    				ctx, dbinfo.getEntrys().get(0).getEBankNumber());
    		SelectorItemCollection sc = new SelectorItemCollection();
			sc.add("eNoClaimAmount");
			for(int i = 0; i < dbinfo.getEntrys().size(); i++) {
				ReceiptManagementEntryInfo entry = dbinfo.getEntrys().get(i);
				entry.setENoClaimAmount(enoClaimAmount);
				ReceiptManagementEntryFactory.getLocalInstance(ctx).updatePartial(entry, sc);
			}
    	} catch (Exception ex) {
    		ex.printStackTrace();
    	}
    	//
    	return pk;
    }

    /**
     * 根据来源系统判断，网银未认领金额是否计算
     * @param info
     * @param row
     * @param isSys
     * @throws EASBizException 
     */
	private void setNoClaimBySrcSys(ReceiptManagementInfo info, int row,
			boolean isSys) throws EASBizException {
		BigDecimal a = BigDecimal.ZERO;
    	BigDecimal b = BigDecimal.ZERO;
    	for (int i = 0; i < row; i++) {
    		ReceiptManagementEntryInfo entryInfo = info.getEntrys().get(i);
    		if(entryInfo.getEBankNumber()==null){
    			continue;
    		}
    		BigDecimal claimAmount = entryInfo.getClaimAmount();//认领金额

    		//如果这行为红冲，认领金额为0
    		if("JSFS_6".equals(entryInfo.getPayFund().getNumber())){
//    			if(entryInfo.isIsRed()==true){
    			claimAmount = BigDecimal.ZERO;
    		}
    		//合计认领金额
    		a = a.add(claimAmount);
    		//网银未认领金额 = 收款金额 - 认领金额
    		b = entryInfo.getReceiptAmount().subtract(a);
    		if(b.compareTo(BigDecimal.ZERO)==-1){
    			throw new EASBizException(new NumericExceptionSubItem("","认领金额大于收款金额"));
    		}
		}
    	if(isSys){
    		//赋值网银未认领金额
    		for (int i = 0; i < row; i++) {
    			ReceiptManagementEntryInfo entryInfo = info.getEntrys().get(i);
    			entryInfo.setENoClaimAmount(b);
    		}
    	}
	}

    /**
     * 保存反写数据到合同
     * @param ctx
     * @param info
     * @param row
     * @throws BOSException
     * @throws EASBizException
     */
	private void saveToContract(Context ctx, ReceiptManagementInfo info, int row)
	throws BOSException, EASBizException {
		for (int i = 0; i < row; i++) {
			ReceiptManagementEntryInfo entryInfo = info.getEntrys().get(i);
			BOSUuid id ;
			String number = "";
			String issue;
			String eBankNumber;
			Date startDate = null;
			Date bankDate ;
			CostTypeInfo costType;
			TenantContractInfo contractNo;
			BankAccountInfo accountInfo ;
			BigDecimal rowClaimAmount ;
			String rentPlanId = entryInfo.getRentPlanId();//租金计划ID
			String planId = entryInfo.getPlanId();//资金计划ID
			Date exportDate = null ;
			tenantStatus status = null;
			//初始化业务合同集合
			TenantContractEntryCollection tenantContractEntryCollection = null;
			//初始化收付计划集合
			TenantContractAssEntryCollection assEntryCollection = null;
			if(CheckValue.getValueIsNull(entryInfo.getEBankNumber())){
				throw new EASBizException(new NumericExceptionSubItem("","网银编码为空"));	
			}else{
				eBankNumber = entryInfo.getEBankNumber();
			}
			if(CheckValue.getValueIsNull(entryInfo.getCostType())){
				throw new EASBizException(new NumericExceptionSubItem("","款项类型为空"));	
			}else{
				costType = entryInfo.getCostType();
			}
			if(CheckValue.getValueIsNull(entryInfo.getBankDate())){
				throw new EASBizException(new NumericExceptionSubItem("","银行日期为空"));	
			}else{
				bankDate = entryInfo.getBankDate();
			}
			if(CheckValue.getValueIsNull(entryInfo.getBankAccountName())){
				throw new EASBizException(new NumericExceptionSubItem("","银行账户为空"));	
			}else{
				accountInfo = entryInfo.getBankAccountName();
			}
			if(CheckValue.getValueIsNull(entryInfo.getClaimAmount())){
				throw new EASBizException(new NumericExceptionSubItem("","认领金额为空"));	
			}else{
				rowClaimAmount = entryInfo.getClaimAmount();
			}
			if(CheckValue.getValueIsNull(entryInfo.getPayFund())){
				throw new EASBizException(new NumericExceptionSubItem("","结算方式为空"));	
			}
			if(CheckValue.getValueIsNull(entryInfo.getRevObject())&&"预收".equals(costType.getName())){
				throw new EASBizException(new NumericExceptionSubItem("","款项类型为预收，供应商不能为空"));	
			}
			//2020-02-19 或有租金不反写 //清除和租金序列的关联关系
			if("或有租金".equals(costType.getName())){
				entryInfo.setAppId(null);
				entryInfo.setRentAppId(null);
				entryInfo.setRentPlanId(null);
				entryInfo.setPlanId(null);
				continue;
			}
			
			
			//如果业务合同号不为空
			if(!CheckValue.getValueIsNull(entryInfo.getBizNumber())){
				//业务合同信息
				contractNo = entryInfo.getBizNumber();
				number = contractNo.getNumber();//合同编码
				startDate = contractNo.getStartDate();//起租日
				exportDate = contractNo.getExportDate();//出表日
				status = contractNo.getStatus();//业务合同状态
				id = contractNo.getId();
				//标记合同已执行
				TenantContractInfo contractNoInfo = TenantContractFactory.getLocalInstance(ctx).getTenantContractInfo(new ObjectUuidPK(id));
				contractNoInfo.setIsDone(true);
				//20241227 修改更新逻辑：直接更新合同对应字段，不走update逻辑
//				TenantContractFactory.getLocalInstance(ctx).update(new ObjectUuidPK(id), contractNoInfo);
				SelectorItemCollection selectionCollection = new SelectorItemCollection();
				selectionCollection.add(new SelectorItemInfo("isDone"));
				selectionCollection.add(new SelectorItemInfo("lastUpdateTime"));
				contractNoInfo.setLastUpdateTime(new Timestamp(new Date().getTime()));
				TenantContractFactory.getLocalInstance(ctx).updatePartial(contractNoInfo, selectionCollection);
			}
			//如果该行记录未核销
			if(!entryInfo.isIsVerification()){
				//款项类型为租金并且eas租金ID不为空（手动新增数据）
				if("租金".equals(costType.getName()) && entryInfo.getRentAppId()!=null){

					//根据收款单 租金对应的easID匹配
					tenantContractEntryCollection = TenantContractEntryFactory.getLocalInstance(ctx).getTenantContractEntryCollection("where id ='"+entryInfo.getRentAppId()+"' and parent.isLast = 1");
					//期次
					if(CheckValue.getValueIsNull(entryInfo.getIssue())){
						throw new EASBizException(new NumericExceptionSubItem("","租金序列期次不能为空"));
					}else{
						issue = entryInfo.getIssue();
					}
					setTenConRentData(ctx, issue, rowClaimAmount, bankDate,
							tenantContractEntryCollection, number,eBankNumber,entryInfo,startDate,accountInfo,exportDate,status);

					//款项类型为租金和预收并且计划ID不存在（租金核销接口过来数据）
				}else if("租金".equals(costType.getName()) && rentPlanId != null){

					//根据计划ID编号找到合同中对应租金序列
					tenantContractEntryCollection = TenantContractEntryFactory.getLocalInstance(ctx).getTenantContractEntryCollection("where eleasingId = '"+rentPlanId+"' and parent.isLast = 1");
					if(CheckValue.getValueIsNull(entryInfo.getIssue())){
						throw new EASBizException(new NumericExceptionSubItem("","租金序列期次不能为空"));
					}else{
						issue = entryInfo.getIssue();
					}
					setTenConRentData(ctx, issue, rowClaimAmount, bankDate,
							tenantContractEntryCollection, number,eBankNumber,entryInfo,startDate,accountInfo, exportDate, status);
					//款项类型为罚息并且eas租金ID不为空（手动新增数据）
				}else if("罚息".equals(costType.getName()) && entryInfo.getRentAppId()!=null){

					//根据收款单 租金对应的easID匹配
					tenantContractEntryCollection = TenantContractEntryFactory.getLocalInstance(ctx).getTenantContractEntryCollection("where id ='"+entryInfo.getRentAppId()+"' and parent.isLast = 1");
					if(CheckValue.getValueIsNull(entryInfo.getIssue())){
						throw new EASBizException(new NumericExceptionSubItem("","租金序列期次不能为空"));
					}else{
						issue = entryInfo.getIssue();
					}
					setRevPuish(ctx, entryInfo, issue, rowClaimAmount, eBankNumber,
							number,startDate,accountInfo,tenantContractEntryCollection,exportDate,status);

					//款项类型为罚息和预收并且计划ID不存在（租金核销接口过来数据）
				}else if("罚息".equals(costType.getName()) && rentPlanId != null){

					//根据计划ID编号找到合同中对应租金序列
					tenantContractEntryCollection = TenantContractEntryFactory.getLocalInstance(ctx).getTenantContractEntryCollection("where eleasingId = '"+rentPlanId+"' and parent.isLast = 1");
					if(CheckValue.getValueIsNull(entryInfo.getIssue())){
						throw new EASBizException(new NumericExceptionSubItem("","租金序列期次不能为空"));
					}else{
						issue = entryInfo.getIssue();
					}
					setRevPuish(ctx, entryInfo, issue, rowClaimAmount, eBankNumber,
							number,startDate,accountInfo,tenantContractEntryCollection,exportDate,status);

					//款项类型不是租金和预收且资金计划ID不为空（接口新增数据）
				}else if(!"租金".equals(costType.getName()) && planId != null && !"预收".equals(costType.getName())&&!"退款".equals(costType.getName())&&!"罚息".equals(costType.getName())){
					assEntryCollection = TenantContractAssEntryFactory.getLocalInstance(ctx).getTenantContractAssEntryCollection("where eleasingId ='"+planId+"' and parent.isLast = 1");
					setAssEntryData(ctx, entryInfo, assEntryCollection, number,startDate,accountInfo,exportDate,status);


					//款项类型不是租金和预收且eas资金ID不为空（手动新增数据）
				}else if(!"租金".equals(costType.getName())  && entryInfo.getAppId()!= null && !"预收".equals(costType.getName())&&!"退款".equals(costType.getName())&&!"罚息".equals(costType.getName())){
					assEntryCollection = TenantContractAssEntryFactory.getLocalInstance(ctx).getTenantContractAssEntryCollection("where id='"+entryInfo.getAppId()+"' and parent.isLast = 1");
					setAssEntryData(ctx, entryInfo, assEntryCollection, number,startDate,accountInfo,exportDate,status);


					//款项类型为预收。结算方式等于红冲
				}else if("预收".equals(costType.getName()) &&  "JSFS_6".equals(entryInfo.getPayFund().getNumber())){
					if(entryInfo.getRentAppId()!=null){
						//根据收款单 租金对应的easID匹配
						tenantContractEntryCollection = TenantContractEntryFactory.getLocalInstance(ctx).getTenantContractEntryCollection("where id ='"+entryInfo.getRentAppId()+"' and parent.isLast = 1");
						//期次
						if(CheckValue.getValueIsNull(entryInfo.getIssue())){
							throw new EASBizException(new NumericExceptionSubItem("","租金序列期次不能为空"));
						}else{
							issue = entryInfo.getIssue();
						}
						setTenConRentData(ctx, issue, rowClaimAmount, bankDate,
								tenantContractEntryCollection, number,eBankNumber,entryInfo,startDate,accountInfo,exportDate,status);

					}else if(rentPlanId != null){
						//根据计划ID编号找到合同中对应租金序列
						tenantContractEntryCollection = TenantContractEntryFactory.getLocalInstance(ctx).getTenantContractEntryCollection("where eleasingId = '"+rentPlanId+"' and parent.isLast = 1");
						if(CheckValue.getValueIsNull(entryInfo.getIssue())){
							throw new EASBizException(new NumericExceptionSubItem("","租金序列期次不能为空"));
						}else{
							issue = entryInfo.getIssue();
						}
						setTenConRentData(ctx, issue, rowClaimAmount, bankDate,
								tenantContractEntryCollection, number,eBankNumber,entryInfo,startDate,accountInfo, exportDate, status);

					}else if(planId != null){
						assEntryCollection = TenantContractAssEntryFactory.getLocalInstance(ctx).getTenantContractAssEntryCollection("where eleasingId ='"+planId+"' and parent.isLast = 1");
						setAssEntryData(ctx, entryInfo, assEntryCollection, number,startDate,accountInfo,exportDate,status);

					}else if(entryInfo.getAppId()!= null){
						setAssEntryData(ctx, entryInfo, assEntryCollection, number,startDate,accountInfo,exportDate,status);

					}
				}
//				else{
//					//其他情况
//					throw new EASBizException(new NumericExceptionSubItem("","非租金、罚息、资金、预收等收款类型，请检查数据"));
//				}
			}
		}
	}

	/**
	 * 反写合同租金序列 罚息金额
	 * @param ctx
	 * @param entryInfo
	 * @param issue
	 * @param revPunish
	 * @param eBankNumber
	 * @param number
	 * @param startDate 
	 * @param accountInfo 
	 * @param status 
	 * @param exportDate 
	 * @param tenantContractEntryCollection2 
	 * @throws BOSException
	 * @throws EASBizException
	 */
	private void setRevPuish(Context ctx, ReceiptManagementEntryInfo entryInfo,
			String issue, BigDecimal revPunish, String eBankNumber,
			String number, Date startDate, BankAccountInfo accountInfo, TenantContractEntryCollection tenantContractEntryCollection, Date exportDate, tenantStatus status) throws BOSException, EASBizException {

		//初始化业务合同
		TenantContractEntryInfo tenantContractEntryInfo = null;
		if(tenantContractEntryCollection.size()<= 0){
			tenantContractEntryCollection = TenantContractEntryFactory.getLocalInstance(ctx).getTenantContractEntryCollection("where issue = '"+issue+"' and parent.isLast = 1 and parent.number = '"+number+"'");
			if(tenantContractEntryCollection.size()<= 0){
//				throw new EASBizException(new NumericExceptionSubItem("","没有找到合同编码："+number+"的数据"));
				//标记改行金额已核销(找不到罚息对应租金，直接跳过，不做处理)
				entryInfo.setIsVerification(true);
				entryInfo.setStartDate(startDate);
				entryInfo.setCompany(accountInfo.getCompany());
				entryInfo.setExportDate(exportDate);
				entryInfo.setStatus(status);
				return ;
			}else{
				tenantContractEntryInfo = tenantContractEntryCollection.get(0);
			}
		}else{
			tenantContractEntryInfo = tenantContractEntryCollection.get(0);
		}
		if(eBankNumber==null){
			tenantContractEntryInfo.setEBankNumber(eBankNumber);
		}else{
			tenantContractEntryInfo.setEBankNumber(tenantContractEntryInfo.getEBankNumber()+","+eBankNumber);
		}
		//合同租金序列分录 --- 实收罚息
		BigDecimal tenRevPunish = tenantContractEntryInfo.getRevPunish() ;
		//如果实收罚息等于空，并且等于0
		if(tenRevPunish != null && tenRevPunish.compareTo(BigDecimal.ZERO)!= 0){
			revPunish =	tenRevPunish.add(revPunish);
		}
		//实收罚息
		tenantContractEntryInfo.setRevPunish(revPunish);
		//标记改行金额已核销
		entryInfo.setIsVerification(true);
		entryInfo.setStartDate(startDate);
		entryInfo.setCompany(accountInfo.getCompany());
		entryInfo.setExportDate(exportDate);
		entryInfo.setStatus(status);
		SelectorItemCollection sic = new SelectorItemCollection();
		sic.add(new SelectorItemInfo("eBankNumber"));
		sic.add(new SelectorItemInfo("revPunish"));
		//反写至合同
//		TenantContractEntryFactory.getLocalInstance(ctx).update(new ObjectUuidPK(tenantContractEntryInfo.getId()),tenantContractEntryInfo);
		TenantContractEntryFactory.getLocalInstance(ctx).updatePartial(tenantContractEntryInfo, sic);
	}

    /**
     * 反写收付计划 相关金额
     * @param ctx
     * @param entryInfo
     * @param assEntryCollection
     * @param accountInfo 
     * @param startDate 
     * @param status 
     * @param exportDate 
     * @throws BOSException
     * @throws EASBizException
     */
	private void setAssEntryData(Context ctx,
			ReceiptManagementEntryInfo entryInfo,
			TenantContractAssEntryCollection assEntryCollection,String number, Date startDate, BankAccountInfo accountInfo, Date exportDate, tenantStatus status)
	throws BOSException, EASBizException {
		TenantContractAssEntryInfo assEntryInfo;
		if(assEntryCollection.size()<=0){
			throw new EASBizException(new NumericExceptionSubItem("","没有找到业务合同编号:"+number+"对应的收付情况"));
		}else{
			assEntryInfo = assEntryCollection.get(0);
		}
		
		//(收付计划)	含税金额
		BigDecimal planAmount = assEntryInfo.getTaxAmount();
		if(planAmount==null){
			throw new EASBizException(new NumericExceptionSubItem("","业务合同编号:"+number+"对应收付情况含税金额为空"));
		}
		//(收付计划)	核销金额
		BigDecimal cancelAmount = assEntryInfo.getCancelAmount();
		//(收付计划)	未核销金额
		BigDecimal noCancelAmount = assEntryInfo.getNotCancelAmount();
		//(收款管理)	认领金额
		BigDecimal claimAmount = entryInfo.getClaimAmount()== null ? BigDecimal.ZERO :entryInfo.getClaimAmount();
		BigDecimal notCancelAmount = BigDecimal.ZERO;
		
		//如果核销金额和未核销金额为空（第一次赋值）
		if(cancelAmount==null && noCancelAmount==planAmount){
			//核销金额  = 认领金额
			assEntryInfo.setCancelAmount(claimAmount);
			//未核销金额 = 含税金额（计划金额） - 认领金额
			notCancelAmount = planAmount.subtract(claimAmount);
			assEntryInfo.setNotCancelAmount(notCancelAmount);//未核销金额
			//如果未核销金额 不为空并且不等于0  或则认领金额为负数（红冲）
		}else if((noCancelAmount!=null &&( noCancelAmount.compareTo(BigDecimal.ZERO)!= 0))||claimAmount.compareTo(BigDecimal.ZERO)==-1){
//				if(noCancelAmount!=null &&!( noCancelAmount.compareTo(BigDecimal.ZERO)== 0)){
				//核销金额 = （收付情况）核销金额 + （收款管理） 认领金额
				cancelAmount = cancelAmount.add(claimAmount);
				//未核销金额 = 含税金额（计划金额） - 核销金额
				notCancelAmount = planAmount.subtract(cancelAmount);
				if(notCancelAmount.compareTo(BigDecimal.ZERO)==-1){
					throw new EASBizException(new NumericExceptionSubItem("","核销金额大于计划金额，请检查收款单数据"));
				}else{
					assEntryInfo.setNotCancelAmount(notCancelAmount);//未核销金额
					assEntryInfo.setCancelAmount(cancelAmount);
				}
		}
		
		//赋值
		assEntryInfo.setActualDate(entryInfo.getBankDate());//实际收款日期 = 银行日期
//		if(entryInfo.getRevObject()!=null){
//			assEntryInfo.setRevObject(entryInfo.getRevObject());//收付对象
//		}
		
		//网银编号
		if(assEntryInfo.getEbankNumber()==null){
			assEntryInfo.setEbankNumber(entryInfo.getEBankNumber());
		}else{
			assEntryInfo.setEbankNumber(assEntryInfo.getEbankNumber()+","+entryInfo.getEBankNumber());
		}
		//标记改行金额已核销
		entryInfo.setIsVerification(true);
		entryInfo.setStartDate(startDate);
		entryInfo.setCompany(accountInfo.getCompany());
		entryInfo.setExportDate(exportDate);
		entryInfo.setStatus(status);
		SelectorItemCollection sic = new SelectorItemCollection();
		sic.add(new SelectorItemInfo("cancelAmount"));
		sic.add(new SelectorItemInfo("notCancelAmount"));
		sic.add(new SelectorItemInfo("actualDate"));
		sic.add(new SelectorItemInfo("ebankNumber"));
		
		//反写至合同
		TenantContractAssEntryFactory.getLocalInstance(ctx).updatePartial(assEntryInfo, sic);
//		TenantContractAssEntryFactory.getLocalInstance(ctx).update(new ObjectUuidPK(assEntryInfo.getId()),assEntryInfo);
	}

    /**
     * 反写合同租金序列实收金额
     * @param ctx
     * @param issue				期次
     * @param rowClaimAmount	认领金额
     * @param bankDate			银行日期
     * @param tenantContractEntryCollection
     * @param number			合同编号
     * @param startDate 
     * @param accountInfo 
     * @param status 
     * @param exportDate 
     * @param revPunish			实收罚息
     * @throws EASBizException
     * @throws BOSException
     */
	private void setTenConRentData(Context ctx, String issue,
			BigDecimal rowClaimAmount, Date bankDate,
			TenantContractEntryCollection tenantContractEntryCollection, String number ,String eBankNumber,ReceiptManagementEntryInfo entryInfo, Date startDate, BankAccountInfo accountInfo, Date exportDate, tenantStatus status)
			throws EASBizException, BOSException {
		//初始化业务合同
		TenantContractEntryInfo tenantContractEntryInfo = null;
		if(tenantContractEntryCollection.size()<= 0){
			tenantContractEntryCollection = TenantContractEntryFactory.getLocalInstance(ctx).getTenantContractEntryCollection("where issue = '"+issue+"' and parent.isLast = 1 and parent.number = '"+number+"'");
			if(tenantContractEntryCollection.size()<= 0){
				throw new EASBizException(new NumericExceptionSubItem("","没有找到合同编码："+number+"或其第"+issue+"期的租金序列的数据"));
			}else{
				tenantContractEntryInfo = tenantContractEntryCollection.get(0);
			}
		}else{
			tenantContractEntryInfo = tenantContractEntryCollection.get(0);
		}
		//获取 应收租金
		BigDecimal appRent = tenantContractEntryInfo.getAppRent();
		if(appRent == null){
			throw new EASBizException(new NumericExceptionSubItem("","业务合同编码："+number+"期次为："+issue+"的应收金额为空"));
		}else{
			appRent = tenantContractEntryInfo.getAppRent() ;
		}
		//合同租金序列分录 --- 实收租金
		BigDecimal revRent = tenantContractEntryInfo.getRevRent() ;
		//合同租金序列分录 --- 未收租金
		BigDecimal notRent = tenantContractEntryInfo.getNotRent() ;
//		//合同租金序列分录 --- 实收罚息
//		BigDecimal tenRevPunish = tenantContractEntryInfo.getRevPunish() ;
		BigDecimal unRent = BigDecimal.ZERO;
		//如果未收租金和实收租金 都等于空（第一次赋值）
		if(appRent== notRent && revRent == null){
			//实收租金等于认领金额
			tenantContractEntryInfo.setRevRent(rowClaimAmount);
			//未收租金 = 应收租金 - 实收租金
			unRent = appRent.subtract(rowClaimAmount);
			tenantContractEntryInfo.setNotRent(unRent);
			//实收日期
			tenantContractEntryInfo.setRevDate(bankDate);
			//如果未收租金不等于空 并且不等于0 或者 认领金额为负数（红冲）
		}else if((notRent!= null && notRent.compareTo(BigDecimal.ZERO)!=0)||rowClaimAmount.compareTo(BigDecimal.ZERO)==-1){
				//实收租金 = 合同已有实收租金+收款管理认领金额
				revRent = revRent.add(rowClaimAmount);
				tenantContractEntryInfo.setRevRent(revRent);
				//未收租金 = 应收租金 - 实收租金
				unRent = appRent.subtract(revRent);
				tenantContractEntryInfo.setNotRent(unRent);
				if(revRent.compareTo(BigDecimal.ZERO)==0){
					tenantContractEntryInfo.setRevDate(null);
				}else{
					//实收日期
					tenantContractEntryInfo.setRevDate(bankDate);
				}
		}
//		if(CheckValue.getValueIsNull(eBankNumber)){
//			tenantContractEntryInfo.setEBankNumber(eBankNumber);
//		}else{
//			tenantContractEntryInfo.setEBankNumber(tenantContractEntryInfo.getEBankNumber()+","+eBankNumber);
//		}
		//标记改行金额已核销
		entryInfo.setIsVerification(true);
		entryInfo.setStartDate(startDate);
		entryInfo.setCompany(accountInfo.getCompany());
		entryInfo.setExportDate(exportDate);
		entryInfo.setStatus(status);
		entryInfo.setRentAppId(tenantContractEntryInfo.getId().toString());
		
		SelectorItemCollection sic = new SelectorItemCollection();
		sic.add(new SelectorItemInfo("revRent"));
		sic.add(new SelectorItemInfo("notRent"));
		sic.add(new SelectorItemInfo("revDate"));
		
		//反写至合同
		TenantContractEntryFactory.getLocalInstance(ctx).updatePartial(tenantContractEntryInfo, sic);
		//反写至合同
//		TenantContractEntryFactory.getLocalInstance(ctx).update(new ObjectUuidPK(tenantContractEntryInfo.getId()),tenantContractEntryInfo);
	}
}