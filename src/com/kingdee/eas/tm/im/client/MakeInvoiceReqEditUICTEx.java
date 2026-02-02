package com.kingdee.eas.tm.im.client;

import java.awt.event.ActionEvent;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.ormapping.ObjectStringPK;
import com.kingdee.bos.metadata.bot.BOTRelationCollection;
import com.kingdee.bos.metadata.bot.BOTRelationFactory;
import com.kingdee.bos.metadata.bot.BOTRelationInfo;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.bizinterface.BizInterfaceConfigFactory;
import com.kingdee.eas.custom.bizinterface.BizInterfaceConfigInfo;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingInfo;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingMoreInvoiceEntryCollection;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingMoreInvoiceEntryFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingMoreInvoiceEntryInfo;
import com.kingdee.eas.custom.businessbills.InvoiceTypeEnum;
import com.kingdee.eas.custom.gl.dei.util.DeiUtil;
import com.kingdee.eas.tm.im.MakeInvoiceEntryFactory;
import com.kingdee.eas.tm.im.MakeInvoiceEntryInfo;
import com.kingdee.eas.tm.im.MakeInvoiceFactory;
import com.kingdee.eas.tm.im.MakeInvoiceInfo;
import com.kingdee.eas.tm.im.MakeInvoiceReqCollection;
import com.kingdee.eas.tm.im.MakeInvoiceReqFactory;
import com.kingdee.eas.tm.im.TaxSeparationCollection;
import com.kingdee.eas.tm.im.TaxSeparationFactory;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.MsgBox;

/**
 * 开票申请单EditUI扩展
 * @author weishengli
 * @date 2020.10.22
 * @description 标准产品·税务管理·开票申请单EditUI扩展
 */
public class MakeInvoiceReqEditUICTEx extends MakeInvoiceReqEditUI {

	/**
	 * 序列化串行标记
	 */
	private static final long serialVersionUID = -3404499718799858850L;
	//日志对象
	private static final Logger logger = CoreUIObject.getLogger(MakeInvoiceReqEditUICTEx.class);
	/**
	 * UI构造
	 * @throws Exception
	 */
	public MakeInvoiceReqEditUICTEx() throws Exception {
		super();
	}

	
	/**
	 * 开专票-一键开票
	 */
	@Override
	public void actionInvoiceVat_actionPerformed(ActionEvent e)throws Exception {
		
		try {
			DeiUtil.isDei(editData.getId().toString());
		} catch (Exception e4) {
			MsgBox.showInfo(e4.getMessage());
			SysUtil.abort();
		}
		super.actionInvoiceVat_actionPerformed(e);
		try {
			 //2020-04-12线程休眠10s，用于开票申请单生成开票单-限额拆分
	        try {
				Thread.sleep(10000);
			} catch (InterruptedException eT) {
				logger.error("线程休眠失败：原因-"+eT.getMessage());
			}
			//下推开票申请单之后更新税务映射数据
			updateMakeInvoieInMapping(editData.getId());
			//更新相关至开票单
			updateMakeInvoiePincipalAndInterest(editData.getId());
		} catch (Exception e1) {
			logger.error("开票后续操作出错，原因："+e1.getMessage());
			e1.printStackTrace();
		}
	}
	
	/**
	 * 开普票-一键开票
	 */
	@Override
	public void actionInvoiceGen_actionPerformed(ActionEvent e)throws Exception {
		try {
			DeiUtil.isDei(editData.getId().toString());
		} catch (Exception e4) {
			MsgBox.showInfo(e4.getMessage());
			SysUtil.abort();
		}
		super.actionInvoiceGen_actionPerformed(e);
		try {
			//检查选择的单据元素
			 //2020-04-12线程休眠10s，用于开票申请单生成开票单-限额拆分
	        try {
				Thread.sleep(10000);
			} catch (InterruptedException eT) {
				logger.error("线程休眠失败：原因-"+eT.getMessage());
			}
			//下推开票申请单之后更新税务映射数据
			updateMakeInvoieInMapping(editData.getId());
			//更新本利信息至开票单
			updateMakeInvoiePincipalAndInterest(editData.getId());
		} catch (Exception e1) {
			logger.error("开票后续操作出错，原因："+e1.getMessage());
			e1.printStackTrace();
		}
	}
	
	/**
	 * 开电票-一键开票
	 */
	@Override
	public void actionInvoiceElectric_actionPerformed(ActionEvent e)throws Exception {
		try {
			DeiUtil.isDei(editData.getId().toString());
		} catch (Exception e4) {
			MsgBox.showInfo(e4.getMessage());
			SysUtil.abort();
		}
		//super.actionInvoiceElectric_actionPerformed(e);
		try {
			 //2020-04-12线程休眠10s，用于开票申请单生成开票单-限额拆分
	        try {
				Thread.sleep(10000);
			} catch (InterruptedException eT) {
				logger.error("线程休眠失败：原因-"+eT.getMessage());
			}
			//下推开票申请单之后更新税务映射数据
			updateMakeInvoieInMapping(editData.getId());
			//更新本利信息至开票单
			updateMakeInvoiePincipalAndInterest(editData.getId());
		} catch (Exception e1) {
			logger.error("开票后续操作出错，原因："+e1.getMessage());
			e1.printStackTrace();
		}
	}
	
	/**
	 * 开专票-开票申请
	 */
	@Override
	public void actionReqVat_actionPerformed(ActionEvent e) throws Exception {
		try {
			DeiUtil.isDei(editData.getId().toString());
		} catch (Exception e4) {
			MsgBox.showInfo(e4.getMessage());
			SysUtil.abort();
		}
		super.actionReqVat_actionPerformed(e);
		try {
			 //2020-04-12线程休眠10s，用于开票申请单生成开票单-限额拆分
	       try {
				Thread.sleep(10000);
			} catch (InterruptedException eT) {
				logger.error("线程休眠失败：原因-"+eT.getMessage());
			}
			//下推开票申请单之后更新税务映射数据
			updateMakeInvoieInMapping(editData.getId());
			//更新本利信息至开票单
			updateMakeInvoiePincipalAndInterest(editData.getId());
		} catch (Exception e1) {
			logger.error("开票后续操作出错，原因："+e1.getMessage());
			e1.printStackTrace();
		}
	}
	
	/**
	 * 开普票-开票申请
	 */
	@Override
	public void actionReqGen_actionPerformed(ActionEvent e) throws Exception {
		try {
			DeiUtil.isDei(editData.getId().toString());
		} catch (Exception e4) {
			MsgBox.showInfo(e4.getMessage());
			SysUtil.abort();
		}
		super.actionReqGen_actionPerformed(e);
		try {
			//已选则的单据ID集合
			 //2020-04-12线程休眠10s，用于开票申请单生成开票单-限额拆分
	        try {
				Thread.sleep(10000);
			} catch (InterruptedException eT) {
				logger.error("线程休眠失败：原因-"+eT.getMessage());
			}
			//下推开票申请单之后更新税务映射数据
			updateMakeInvoieInMapping(editData.getId());
			//更新本利信息至开票单
			updateMakeInvoiePincipalAndInterest(editData.getId());
		} catch (Exception e1) {
			logger.error("开票后续操作出错，原因："+e1.getMessage());
			e1.printStackTrace();
		}
	}
	/**
	 * 开电票-开票申请
	 */
	@Override
	public void actionReqElectric_actionPerformed(ActionEvent e)throws Exception {
		try {
			DeiUtil.isDei(editData.getId().toString());
		} catch (Exception e4) {
			MsgBox.showInfo(e4.getMessage());
			SysUtil.abort();
		}
		super.actionReqElectric_actionPerformed(e);
		try {
			Thread.sleep(2000);
			//下推开票申请单之后更新税务映射数据
			updateMakeInvoieInMapping(editData.getId());
			//更新本利信息至开票单
			updateMakeInvoiePincipalAndInterest(editData.getId());
		} catch (Exception e1) {
			logger.error("开票后续操作出错，原因："+e1.getMessage());
			e1.printStackTrace();
		}
	}
	
	/**
	 * 更新税务数据映射（增加开票信息）
	 * @param uuid
	 * @throws BOSException 
	 * @throws EASBizException 
	 */
	private void updateMakeInvoieInMapping(BOSUuid uuid) throws BOSException, EASBizException {
		//中间映射数据（分录）
		InvoiceMappingMoreInvoiceEntryCollection invoiceMappingCollection  = InvoiceMappingMoreInvoiceEntryFactory.getRemoteInstance().getInvoiceMappingMoreInvoiceEntryCollection("select *,parent.* where InvoiceReqID = '"+uuid.toString()+"'");
		//过滤条件
		EntityViewInfo entityViewInfo = new EntityViewInfo();
		//过滤器
		FilterInfo filterInfo = new FilterInfo();
		//源对象ID
		FilterItemInfo srcObjId = new FilterItemInfo("srcObjectID",uuid.toString());
		//对象添加
		filterInfo.getFilterItems().add(srcObjId);
		entityViewInfo.setFilter(filterInfo);
		//查询到的上下有关系集合
		BOTRelationCollection botpCollection = BOTRelationFactory.getRemoteInstance().getCollection(entityViewInfo);
		if(botpCollection.size() > 0){
			//属性对照：基本映射&父对象
			InvoiceMappingMoreInvoiceEntryInfo tempInfo = invoiceMappingCollection.get(0);
			InvoiceMappingInfo parent = tempInfo.getParent();
			//清空分录
			InvoiceMappingMoreInvoiceEntryCollection immiec = new InvoiceMappingMoreInvoiceEntryCollection();
			//创建分录
			for (int i = 0; i < botpCollection.size(); i++) {
				InvoiceMappingMoreInvoiceEntryInfo tempEntryInfo = new InvoiceMappingMoreInvoiceEntryInfo();
				//开票申请单ID
				tempEntryInfo.setInvoiceReqID(tempInfo.getInvoiceReqID());
				//开票申请单创建时间
				tempEntryInfo.setInvoiceReqCreatTime(tempInfo.getInvoiceReqCreatTime());
				//开票单ID
				tempEntryInfo.setInvoiceID(botpCollection.get(i).getDestObjectID());
				//开票单创建时间
				tempEntryInfo.setInvoiceCreatTime(new Date());
				//添加到分录
				immiec.add(tempEntryInfo);
			}
			parent.getMoreInvoiceEntry().addCollection(immiec);
			//设置当前状态
			parent.setCurrentStatus(InvoiceTypeEnum.CREAT_INVOICE);//当前状态·已生成开票单
			InvoiceMappingFactory.getRemoteInstance().update(new ObjectStringPK(parent.getId().toString()),parent);
		}
	}

	/**
	 * 更新开票单中的本利信息-添加合同信息（2020-05-29）
	 * @param uuid 所选ID
	 * @throws BOSException 
	 * @throws EASBizException 
	 */
	private void updateMakeInvoiePincipalAndInterest(BOSUuid uuid) throws EASBizException, BOSException {
		//加载接口配置信息（编码唯一）
		BizInterfaceConfigInfo bizInterfaceConfigInfo = BizInterfaceConfigFactory.getRemoteInstance().getBizInterfaceConfigInfo("where interfaceNumber = 'BIZ_INTER_KP'");
		//判断EAS系统中接口是否已做配置-区分新旧版本开票接口
		if (bizInterfaceConfigInfo != null) {
			if(bizInterfaceConfigInfo.isIsNewInvoice()){
				newUpdateMakeInvoice(uuid);
			}else{
				oldUpdateMakeInvoice(uuid);
			}
		}
	}


	/**
	 * 新版本更新开票单相关信息
	 * @param uuid
	 * @throws BOSException 
	 * @throws BOSException
	 * @throws EASBizException 
	 * @throws EASBizException
	 */
	private void newUpdateMakeInvoice(BOSUuid uuid) throws BOSException, EASBizException {
		/*
		 * 查询开票申请单对应的所有开票单
		 */
		//过滤条件
		EntityViewInfo entityViewInfo = new EntityViewInfo();
		//过滤器
		FilterInfo filterInfo = new FilterInfo();
		//源对象ID
		FilterItemInfo srcObjId = new FilterItemInfo("srcObjectID",uuid.toString());
		//对象添加
		filterInfo.getFilterItems().add(srcObjId);
		entityViewInfo.setFilter(filterInfo);
		//查询到的上下有关系集合
		BOTRelationCollection botpCollection = BOTRelationFactory.getRemoteInstance().getCollection(entityViewInfo);
		//开票申请单信息
		MakeInvoiceReqCollection makeInvoiceReqCollection = MakeInvoiceReqFactory.getRemoteInstance().getMakeInvoiceReqCollection("where id = '"+uuid.toString()+"'");
		//合同信息2020-05-29
		String contractNumber = "";
		String bizType = "";
		String costType = "";
		String periodNumber = "";
		//开票任务ID
		String eleasingInvoiceId = "";
		String eleasingInvoiceType = "";
		//价税合计金额、本金金额、利息金额、资金计划对应ID
		BigDecimal priceIncludingTax =  new BigDecimal("0");
		BigDecimal principal =  new BigDecimal("0");
		BigDecimal interest =  new BigDecimal("0");
		String planId = "";
		if(makeInvoiceReqCollection.size() > 0){
			priceIncludingTax = makeInvoiceReqCollection.get(0).getEntries().get(0).getPriceIncludingTax();
			//分录中的本金和利息
			principal = makeInvoiceReqCollection.get(0).getEntries().get(0).getBigDecimal("principal");
			interest = makeInvoiceReqCollection.get(0).getEntries().get(0).getBigDecimal("interest");
			planId =  makeInvoiceReqCollection.get(0).getEntries().get(0).getString("planId");
			//合同信息2020-05-29
			contractNumber = makeInvoiceReqCollection.get(0).getEntries().get(0).getString("contractNumber");
			bizType = makeInvoiceReqCollection.get(0).getEntries().get(0).getString("bizType");
			costType = makeInvoiceReqCollection.get(0).getEntries().get(0).getString("costType");
			periodNumber = makeInvoiceReqCollection.get(0).getEntries().get(0).getString("periodNumber");
			//开票任务ID
			eleasingInvoiceId = makeInvoiceReqCollection.get(0).getString("oldEleasingInvoiceId");
			eleasingInvoiceType= makeInvoiceReqCollection.get(0).getString("oldEleasingInvoiceType");
		}
		/*
		 * 遍历开票单信息
		 */
		//已拆分本利的金额
		BigDecimal alreadPrincipal = new BigDecimal("0");
		BigDecimal alreadInterest = new BigDecimal("0");
		for (int j = 0; j < botpCollection.size(); j++) {
			//开票单
			MakeInvoiceInfo makeInvoiceInfo = MakeInvoiceFactory.getRemoteInstance().getMakeInvoiceInfo("where id = '"+botpCollection.get(j).getDestObjectID()+"' and (isDelete <> 1 or isDelete is null)");
			if(makeInvoiceInfo != null){
				//判断是否为最后一条，用来调整差异
				if(j == botpCollection.size() -1){//最后一条的时候，本金和利息金额由总本利减去已拆分的金额
					//计算拆分后的本金和利息（开票单分录）
					MakeInvoiceEntryInfo makeInvoiceEntryInfo = makeInvoiceInfo.getEntries().get(0);
					makeInvoiceEntryInfo.setBigDecimal("principal", principal.subtract(alreadPrincipal));
					makeInvoiceEntryInfo.setBigDecimal("interest", interest.subtract(alreadInterest));
					makeInvoiceEntryInfo.setString("planId", planId);
					//设置合同新2020-05-29
					makeInvoiceEntryInfo.setString("costType", costType);
					makeInvoiceEntryInfo.setString("contractNumber", contractNumber);
					makeInvoiceEntryInfo.setString("periodNumber", periodNumber);
					makeInvoiceEntryInfo.setString("bizType", bizType);
					//直接更新分录
					SelectorItemCollection sc = new SelectorItemCollection();
					sc.add(new SelectorItemInfo("principal"));
					sc.add(new SelectorItemInfo("interest"));
					sc.add(new SelectorItemInfo("planId"));
					//更新合同新2020-05-29
					sc.add(new SelectorItemInfo("costType"));
					sc.add(new SelectorItemInfo("contractNumber"));
					sc.add(new SelectorItemInfo("periodNumber"));
					sc.add(new SelectorItemInfo("bizType"));
					MakeInvoiceEntryFactory.getRemoteInstance().updatePartial(makeInvoiceEntryInfo, sc);
				}else{//不是最后一条，则按照比例进行拆分
					//价税合计
					BigDecimal priceTaxTotal = makeInvoiceInfo.getPriceTaxTotal();
					//判断价税合计与开票申请单之间的比例（保留两位，四舍五入）
					BigDecimal proportion = new BigDecimal("1");
					if(priceIncludingTax != null){
						proportion = priceTaxTotal.divide(priceIncludingTax,2,RoundingMode.HALF_UP);
					}
					//计算拆分后的本金和利息（开票单分录）
					MakeInvoiceEntryInfo makeInvoiceEntryInfo = makeInvoiceInfo.getEntries().get(0);
					makeInvoiceEntryInfo.setBigDecimal("principal", principal.multiply(proportion));
					makeInvoiceEntryInfo.setBigDecimal("interest", interest.multiply(proportion));
					makeInvoiceEntryInfo.setString("planId", planId);
					//设置合同新2020-05-29
					makeInvoiceEntryInfo.setString("costType", costType);
					makeInvoiceEntryInfo.setString("contractNumber", contractNumber);
					makeInvoiceEntryInfo.setString("periodNumber", periodNumber);
					makeInvoiceEntryInfo.setString("bizType", bizType);
					//设置更新分录
					SelectorItemCollection sc = new SelectorItemCollection();
					sc.add(new SelectorItemInfo("principal"));
					sc.add(new SelectorItemInfo("interest"));
					sc.add(new SelectorItemInfo("planId"));
					//更新合同新2020-05-29
					sc.add(new SelectorItemInfo("costType"));
					sc.add(new SelectorItemInfo("contractNumber"));
					sc.add(new SelectorItemInfo("periodNumber"));
					sc.add(new SelectorItemInfo("bizType"));
					MakeInvoiceEntryFactory.getRemoteInstance().updatePartial(makeInvoiceEntryInfo, sc);
					//已拆分金额相加
					alreadPrincipal.add(principal.multiply(proportion));
					alreadInterest.add(interest.multiply(proportion));
				}
				//设置开票任务
				makeInvoiceInfo.setString("oldEleasingInvoiceId", eleasingInvoiceId);
				makeInvoiceInfo.setString("oldEleasingInvoiceType", eleasingInvoiceType);
				SelectorItemCollection scHead = new SelectorItemCollection();
				//更新开票任务
				scHead.add(new SelectorItemInfo("oldEleasingInvoiceId"));
				scHead.add(new SelectorItemInfo("oldEleasingInvoiceType"));
				MakeInvoiceFactory.getRemoteInstance().updatePartial(makeInvoiceInfo, scHead);
			}
		}
	}

	/**
	 * 旧版本更新开票单相关信息
	 * @param uuid
	 * @throws BOSException
	 * @throws EASBizException
	 */
	private void oldUpdateMakeInvoice(BOSUuid uuid)throws BOSException, EASBizException {
		/*
		 * 查询开票申请单对应的所有开票单
		 */
		//过滤条件
		EntityViewInfo entityViewInfo = new EntityViewInfo();
		//过滤器
		FilterInfo filterInfo = new FilterInfo();
		//源对象ID
		FilterItemInfo srcObjId = new FilterItemInfo("srcObjectID",uuid.toString());
		//对象添加
		filterInfo.getFilterItems().add(srcObjId);
		entityViewInfo.setFilter(filterInfo);
		//查询到的上下有关系集合
		BOTRelationCollection botpCollection = BOTRelationFactory.getRemoteInstance().getCollection(entityViewInfo);
		//开票申请单信息
		TaxSeparationCollection taxSeparationCollection = TaxSeparationFactory.getRemoteInstance().getTaxSeparationCollection("where id = '"+uuid.toString()+"'");
		//合同信息2020-05-29
		String contractNumber = "";
		String bizType = "";
		String costType = "";
		String periodNumber = "";
		//价税合计金额、本金金额、利息金额、资金计划对应ID
		BigDecimal priceIncludingTax =  new BigDecimal("0");
		BigDecimal principal =  new BigDecimal("0");
		BigDecimal interest =  new BigDecimal("0");
		String planId = "";
		if(taxSeparationCollection.size() > 0){
			priceIncludingTax = taxSeparationCollection.get(0).getEntries().get(0).getPriceIncludingTax();
			//分录中的本金和利息
			principal = taxSeparationCollection.get(0).getEntries().get(0).getBigDecimal("principal");
			interest = taxSeparationCollection.get(0).getEntries().get(0).getBigDecimal("interest");
			planId =  taxSeparationCollection.get(0).getEntries().get(0).getString("planId");
			//合同信息2020-05-29
			contractNumber = taxSeparationCollection.get(0).getEntries().get(0).getString("contractNumber");
			bizType = taxSeparationCollection.get(0).getEntries().get(0).getString("bizType");
			costType = taxSeparationCollection.get(0).getEntries().get(0).getString("costType");
			periodNumber = taxSeparationCollection.get(0).getEntries().get(0).getString("periodNumber");
		}
		/*
		 * 遍历开票单信息
		 */
		//已拆分本利的金额
		BigDecimal alreadPrincipal = new BigDecimal("0");
		BigDecimal alreadInterest = new BigDecimal("0");
		for (int j = 0; j < botpCollection.size(); j++) {
			//开票单
			MakeInvoiceInfo makeInvoiceInfo = MakeInvoiceFactory.getRemoteInstance().getMakeInvoiceInfo("where id = '"+botpCollection.get(j).getDestObjectID()+"' and (isDelete <> 1 or isDelete is null)");
			if(makeInvoiceInfo != null){
				//判断是否为最后一条，用来调整差异
				if(j == botpCollection.size() -1){//最后一条的时候，本金和利息金额由总本利减去已拆分的金额
					//计算拆分后的本金和利息（开票单分录）
					MakeInvoiceEntryInfo makeInvoiceEntryInfo = makeInvoiceInfo.getEntries().get(0);
					makeInvoiceEntryInfo.setBigDecimal("principal", principal.subtract(alreadPrincipal));
					makeInvoiceEntryInfo.setBigDecimal("interest", interest.subtract(alreadInterest));
					makeInvoiceEntryInfo.setString("planId", planId);
					//更新合同新2020-05-29
					makeInvoiceEntryInfo.setString("costType", costType);
					makeInvoiceEntryInfo.setString("contractNumber", contractNumber);
					//makeInvoiceEntryInfo.setString("periodNumber", periodNumber);
					makeInvoiceEntryInfo.setString("bizType", bizType);
					//直接更新分录
					SelectorItemCollection sc = new SelectorItemCollection();
					sc.add(new SelectorItemInfo("principal"));
					sc.add(new SelectorItemInfo("interest"));
					sc.add(new SelectorItemInfo("planId"));
					//更新合同新2020-05-29
					sc.add(new SelectorItemInfo("costType"));
					sc.add(new SelectorItemInfo("contractNumber"));
					sc.add(new SelectorItemInfo("periodNumber"));
					sc.add(new SelectorItemInfo("bizType"));
					MakeInvoiceEntryFactory.getRemoteInstance().updatePartial(makeInvoiceEntryInfo, sc);
				}else{//不是最后一条，则按照比例进行拆分
					//价税合计
					BigDecimal priceTaxTotal = makeInvoiceInfo.getPriceTaxTotal();
					//判断价税合计与开票申请单直接的比例（保留两位，四舍五入）
					BigDecimal proportion = new BigDecimal("1");
					if(priceIncludingTax != null){
						proportion = priceTaxTotal.divide(priceIncludingTax,2,RoundingMode.HALF_UP);
					}
					//计算拆分后的本金和利息（开票单分录）
					MakeInvoiceEntryInfo makeInvoiceEntryInfo = makeInvoiceInfo.getEntries().get(0);
					makeInvoiceEntryInfo.setBigDecimal("principal", principal.multiply(proportion));
					makeInvoiceEntryInfo.setBigDecimal("interest", interest.multiply(proportion));
					makeInvoiceEntryInfo.setString("planId", planId);
					//更新合同新2020-05-29
					makeInvoiceEntryInfo.setString("costType", costType);
					makeInvoiceEntryInfo.setString("contractNumber", contractNumber);
					makeInvoiceEntryInfo.setString("periodNumber", periodNumber);
					makeInvoiceEntryInfo.setString("bizType", bizType);
					//直接更新分录
					SelectorItemCollection sc = new SelectorItemCollection();
					sc.add(new SelectorItemInfo("principal"));
					sc.add(new SelectorItemInfo("interest"));
					sc.add(new SelectorItemInfo("planId"));
					//更新合同新2020-05-29
					sc.add(new SelectorItemInfo("costType"));
					sc.add(new SelectorItemInfo("contractNumber"));
					sc.add(new SelectorItemInfo("periodNumber"));
					sc.add(new SelectorItemInfo("bizType"));
					MakeInvoiceEntryFactory.getRemoteInstance().updatePartial(makeInvoiceEntryInfo, sc);
					//已拆分金额相加
					alreadPrincipal.add(principal.multiply(proportion));
					alreadInterest.add(interest.multiply(proportion));
				}
			}
		}
	}
}
