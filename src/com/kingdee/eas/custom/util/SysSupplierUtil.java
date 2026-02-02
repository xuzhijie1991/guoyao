package com.kingdee.eas.custom.util;

import java.util.HashSet;
import org.apache.log4j.Logger;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.base.codingrule.CodingRuleCollection;
import com.kingdee.eas.base.codingrule.CodingRuleFactory;
import com.kingdee.eas.base.codingrule.CodingRuleManagerFactory;
import com.kingdee.eas.basedata.assistant.CurrencyCollection;
import com.kingdee.eas.basedata.assistant.CurrencyFactory;
import com.kingdee.eas.basedata.master.cssp.CSSPGroupCollection;
import com.kingdee.eas.basedata.master.cssp.CSSPGroupFactory;
import com.kingdee.eas.basedata.master.cssp.CSSPGroupInfo;
import com.kingdee.eas.basedata.master.cssp.CSSPGroupStandardCollection;
import com.kingdee.eas.basedata.master.cssp.CSSPGroupStandardFactory;
import com.kingdee.eas.basedata.master.cssp.CSSPGroupStandardInfo;
import com.kingdee.eas.basedata.master.cssp.ISupplier;
import com.kingdee.eas.basedata.master.cssp.SupplierCollection;
import com.kingdee.eas.basedata.master.cssp.SupplierCompanyData;
import com.kingdee.eas.basedata.master.cssp.SupplierCompanyInfoCollection;
import com.kingdee.eas.basedata.master.cssp.SupplierCompanyInfoFactory;
import com.kingdee.eas.basedata.master.cssp.SupplierCompanyInfoInfo;
import com.kingdee.eas.basedata.master.cssp.SupplierFactory;
import com.kingdee.eas.basedata.master.cssp.SupplierGroupDetailInfo;
import com.kingdee.eas.basedata.master.cssp.SupplierInfo;
import com.kingdee.eas.basedata.master.cssp.UsedStatusEnum;
import com.kingdee.eas.basedata.org.CompanyOrgUnitCollection;
import com.kingdee.eas.basedata.org.CompanyOrgUnitFactory;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.basedata.org.CtrlUnitInfo;
import com.kingdee.eas.basedata.org.OrgSwitchFacadeFactory;
import com.kingdee.eas.framework.EffectedStatusEnum;
import com.kingdee.eas.util.app.DbUtil;

/**
 * 同步供应商工具类
 * @author weishengli
 * @date 2019.12.04
 * @description 同步供应商信息，包括基本信息，财务资料
 */
public class SysSupplierUtil {
	//日志对象
	private static Logger logger =Logger.getLogger("com.kingdee.eas.custom.util.SysSupplierUtil");
	private String groupStandard = "supplierGroupStandard";

	/**
	 * 供应商信息处理
	 * @param ctx  上下文对象
	 * @param number  供应商编码
	 * @param name  供应商名称
	 * @param type  供应商分类编码
	 * @param currency  币别编码
	 * @param company  管理单元编码
	 * @param isGrant  是否分配给其他管理单元
	 * @param dealFlag  0-新增 1-修改
	 * @return
	 */
	public SupplierInfo dealWithSupplier(Context ctx, String number, String name,String type, String currency, String company, int isGrant,int dealFlag,String _judgeOql,String _logId){
		logger.info("[----------供应商信息新增------开始----]");
		 SupplierInfo supplierInfo = null;
		try {
			/*
			 * 处理传递的供应商信息
			 * @author weishengli
			 * @date 2019.12.03
			 */
			 supplierInfo = handleSupplier(ctx, number, name, type, currency, company, dealFlag, isGrant,_judgeOql);
		} catch (Exception e) {
			e.printStackTrace();
			logger.info("[----------供应商信息新增失败（"+name+"），原因："+e.getMessage()+"----]");
		}
		/*
		 * 是否分配给其他管理单元
		 * @author weishengli
		 * @date 2019.12.03
		 */
		if(isGrant == 1){
			//客户组织不同时，分配的组织关系变更
			try {
				KGUtil.batchAssign(ctx, new ObjectUuidPK(supplierInfo.getId()), company, SupplierFactory.getLocalInstance(ctx), SupplierCompanyData.getInstance().getSupplierAssitDataEnum(),_logId);
			} catch (Exception e) {
				e.printStackTrace();
				logger.info("[----------供应商信息分配至其他组织失败（"+name+"），原因："+e.getMessage()+"----]");
			}
		}
		logger.info("[----------供应商信息新增------结束（"+name+"：新增成功）----]");
		return supplierInfo;
	}

	/**
	 * 处理供应商信息
	 * @param ctx
	 * @param number
	 * @param name
	 * @param type
	 * @param currency
	 * @param company
	 * @param handleFlag
	 * @param isGrant
	 * @return
	 * @throws BOSException
	 */
	protected SupplierInfo handleSupplier(Context ctx, String number, String name,String type, String currency, String company, int handleFlag,int isGrant,String _judgeOql)throws BOSException {
		try {
			SupplierInfo supplierInfo;
			//校验供应商相关信息非空
			VerifyUtil.KGVerify(number, name, type, currency, company);
			ISupplier supplierInstance = SupplierFactory.getLocalInstance(ctx);
			CompanyOrgUnitCollection companyOrgUnitCollection = CompanyOrgUnitFactory.getLocalInstance(ctx).getCompanyOrgUnitCollection("where number = '"+company+"'");
			if (companyOrgUnitCollection.size() == 0) {
				throw new BOSException("公司编码不存在");
			}
			CompanyOrgUnitInfo companyOrgUnitInfo = companyOrgUnitCollection.get(0);
			//			CtrlUnitCollection ctrlUnitCollection = CtrlUnitFactory.getLocalInstance(ctx).getCtrlUnitCollection("where number = '"+company+"'");
			//			if (ctrlUnitCollection.size() == 0) {
			//				//管理单元编码不存在
			//				throw new BOSException("管理单元编码不存在");
			//			}
			CSSPGroupStandardCollection groupStandardCollection = CSSPGroupStandardFactory.getLocalInstance(ctx).getCSSPGroupStandardCollection("where number = '"+groupStandard+"' ");
			if (groupStandardCollection.size() == 0) {
				//供应商分类标准未维护
				throw new BOSException("供应商分类标准未维护");
			}
			CSSPGroupCollection groupCollection = CSSPGroupFactory.getLocalInstance(ctx).getCSSPGroupCollection("where number = '"+type+"' and groupStandard.number = '"+groupStandard+"' ");
			if (groupCollection.size() == 0) {
				//供应商分类编码不存在
				throw new BOSException("供应商分类编码不存在");
			}
			SupplierCollection supplierCollection = supplierInstance.getSupplierCollection(_judgeOql);
			IObjectPK pk = null;
			if (handleFlag == 1) {
				//修改
				if (supplierCollection.size() == 0 ) {
					throw new BOSException("供应商编码不存在");
				}
				supplierInfo = setSupplierInfo(ctx, supplierCollection.get(0), number, name, groupCollection.get(0), groupStandardCollection.get(0), supplierCollection.get(0).getCU());
				//服务器组织切换
				OrgSwitchFacadeFactory.getLocalInstance(ctx).orgSwitch(supplierInfo.getCU().getId().toString());
				//更新状态为未核准才能修改
				String statusUpdateSQL = "update T_BD_Supplier set fusedstatus=0 where fnumber = '"+number+"'";
				DbUtil.execute(ctx, statusUpdateSQL);
				pk = new ObjectUuidPK(supplierInfo.getId());
				supplierInstance.submit(pk,supplierInfo);
			}else{
				//新增
				if (supplierCollection.size() > 0 ) {
					throw new BOSException("供应商编码已存在");
				}
				supplierInfo = setSupplierInfo(ctx, new SupplierInfo(), number, name, groupCollection.get(0), groupStandardCollection.get(0), companyOrgUnitInfo.getCU());
				//服务器组织切换
				OrgSwitchFacadeFactory.getLocalInstance(ctx).orgSwitch(supplierInfo.getCU().getId().toString());
				pk = supplierInstance.submit(supplierInfo);
				//新增当前控制单元的财务资料
				SupplierCompanyInfoInfo supplierCompanyInfo = setSupplierCompanyInfo(ctx, new SupplierCompanyInfoInfo(), supplierInfo ,currency ,CompanyOrgUnitFactory.getLocalInstance(ctx).getCompanyOrgUnitCollection("where id = '"+supplierInfo.getCU().getId()+"' ").get(0));
				SupplierCompanyInfoFactory.getLocalInstance(ctx).submit(supplierCompanyInfo);
			}
			//检查财务资料是否存在
			SupplierCompanyInfoCollection supplierCompanyInfoCollection = SupplierCompanyInfoFactory.getLocalInstance(ctx).getSupplierCompanyInfoCollection(new EntityViewInfo(" where companyOrgUnit.id = '"+companyOrgUnitInfo.getId()+"' and supplier.id = '"+supplierInfo.getId()+"'"));
			SupplierCompanyInfoInfo supplierCompanyInfo = new SupplierCompanyInfoInfo();
			//修改且存在财务资料时
			if (supplierCompanyInfoCollection.size() > 0 && handleFlag == 1) {
				//修改财务资料
				supplierCompanyInfo = supplierCompanyInfoCollection.get(0);
				supplierCompanyInfo = setSupplierCompanyInfo(ctx, supplierCompanyInfo, supplierInfo ,currency,companyOrgUnitInfo);
				SupplierCompanyInfoFactory.getLocalInstance(ctx).update(new ObjectUuidPK(supplierCompanyInfo.getId()),supplierCompanyInfo);
			}else if (supplierCompanyInfoCollection.size() == 0) {
				//新增财务资料
				HashSet hashSet = new HashSet();
				hashSet.add(SupplierCompanyData.getInstance().getSupplierAssitDataEnum());
				supplierInstance.batchAssignAssist(supplierInfo.getCU().getId().toString(),new String[]{pk.toString()}, new String[]{companyOrgUnitInfo.getId().toString()}, hashSet);
			}
			return supplierInfo;
		} catch (Exception e) {
			e.printStackTrace();
			throw new BOSException(e.getMessage());
		} 
	}


	/**
	 * 供应商主体信息赋值
	 * @param ctx
	 * @param supplierInfo 供应商
	 * @param number 供应商编码
	 * @param name 供应商名称
	 * @param csspGroupInfo 供应商分类
	 * @param groupStandardInfo 供应商分类标准
	 * @param ctrlUnitInfo 管理单元
	 * @return
	 */
	private SupplierInfo setSupplierInfo(Context ctx,SupplierInfo supplierInfo,String number,String name,CSSPGroupInfo csspGroupInfo,CSSPGroupStandardInfo groupStandardInfo,CtrlUnitInfo ctrlUnitInfo){
		//供应商编码
		try{
		if(supplierInfo.getNumber()==null||supplierInfo.getNumber().equals("")){
    		CodingRuleCollection codingCollection = CodingRuleFactory.getLocalInstance(ctx).getCodingRuleCollection("where isEnabled='1' and businessObjectID='"+supplierInfo.getBOSType().toString()+"'");//编码规则id
    		if(codingCollection.size()>0){
    		String newNumber= CodingRuleManagerFactory.getLocalInstance(ctx).getNumber(supplierInfo,codingCollection.get(0));
    		supplierInfo.setNumber(newNumber);
    		}    	
		}
		}catch(Exception e){
				if(number!=null&&!number.equals("")){
					supplierInfo.setNumber(number);
				}	
		}
		//供应商名称
		supplierInfo.setName(name);
		//供应商分类
		supplierInfo.setBrowseGroup(csspGroupInfo);
		//供应商分类标准  -- 固定supplierGroupStandard
		if (supplierInfo.getSupplierGroupDetails().size() > 0) {
			supplierInfo.getSupplierGroupDetails().get(0).setSupplierGroupStandard(groupStandardInfo);
			supplierInfo.getSupplierGroupDetails().get(0).setSupplierGroupFullName(groupStandardInfo.getName());
			supplierInfo.getSupplierGroupDetails().get(0).setSupplierGroup(csspGroupInfo);
		}else{
			SupplierGroupDetailInfo supplierGroupDetailInfo = new SupplierGroupDetailInfo();
			supplierGroupDetailInfo.setSupplierGroupStandard(groupStandardInfo);
			supplierGroupDetailInfo.setSupplierGroupFullName(groupStandardInfo.getName());
			supplierGroupDetailInfo.setSupplierGroup(csspGroupInfo);
			supplierInfo.getSupplierGroupDetails().add(supplierGroupDetailInfo);
		}
		//管理单元
		supplierInfo.setCU(ctrlUnitInfo);
		supplierInfo.setAdminCU(ctrlUnitInfo);
		//核准
		supplierInfo.setUsedStatus(UsedStatusEnum.APPROVED);
		//生效状态
		supplierInfo.setEffectedStatus(EffectedStatusEnum.EFFECTED);
		//修改版本
		supplierInfo.setVersion(supplierInfo.getVersion()+1);
		//是否内部供应商
		supplierInfo.setIsInternalCompany(false);
		return supplierInfo;
	}

	/**
	 * 供应商财务资料赋值
	 * @param ctx
	 * @param supplierCompanyInfo 供应商财务资料
	 * @param supplierInfo 供应商
	 * @param companyNumber 管理单元编码
	 * @return  设置供应商财务资料数据
	 * @throws Exception 
	 */
	private SupplierCompanyInfoInfo setSupplierCompanyInfo(Context ctx,SupplierCompanyInfoInfo supplierCompanyInfo,SupplierInfo supplierInfo,String currency,CompanyOrgUnitInfo companyOrgUnitInfo) throws Exception{
		//公司
		supplierCompanyInfo.setCompanyOrgUnit(companyOrgUnitInfo);
		//生效状态
		supplierCompanyInfo.setEffectedStatus(EffectedStatusEnum.EFFECTED);
		//结算币种
		CurrencyCollection currencyCollection = CurrencyFactory.getLocalInstance(ctx).getCurrencyCollection("where number = '"+currency+"'");
		if (currencyCollection.size() == 0) {
			throw new Exception("币别编码："+currency+"在EAS中不存在");
		}
		supplierCompanyInfo.setSettlementCurrency(currencyCollection.get(0));
		//供应商
		supplierCompanyInfo.setSupplier(supplierInfo);
		return supplierCompanyInfo;
	}
}
