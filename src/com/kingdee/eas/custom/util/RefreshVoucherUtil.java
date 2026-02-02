package com.kingdee.eas.custom.util;

import java.util.HashSet;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.bot.BOTRelationCollection;
import com.kingdee.bos.metadata.bot.BOTRelationFactory;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.businessbills.ActProVoucherFactory;
import com.kingdee.eas.custom.businessbills.ActProVoucherInfo;
import com.kingdee.eas.custom.businessbills.voucherState;
import com.kingdee.eas.fi.gl.GLWebServiceFacadeFactory;
import com.kingdee.eas.fi.gl.VoucherCollection;
import com.kingdee.eas.fi.gl.VoucherFactory;
import com.kingdee.util.NumericExceptionSubItem;

public class RefreshVoucherUtil {

	/**
	 * 刷新预制证方法
	 * @param hashSet
	 * @param rulerNumber
	 * @param ctx
	 * @throws EASBizException
	 */
	public static void deleteAndCreateVoucher(HashSet<String> hashSet,String rulerNumber,Context ctx) throws EASBizException{
		StringBuffer errorMsg = new StringBuffer();
		try {
			for (String id : hashSet) {
				EntityViewInfo view = new EntityViewInfo();
				FilterInfo filter = new FilterInfo();
				filter.getFilterItems().add(new FilterItemInfo("srcObjectID", id,CompareType.EQUALS)); //租金收入对应的收款核销单据ID
				filter.getFilterItems().add(new FilterItemInfo("destEntityID", "E9E7296C",CompareType.EQUALS)); //预制证单据BOSType
				view.setFilter(filter);
				//通过对应的收款记录找到单据生成的预制证并进行删除
				BOTRelationCollection relationCollection = BOTRelationFactory.getLocalInstance(ctx).getCollection(view);
				//如果找到了对应的预制凭证则通过目标单据（也就是预制证ID）去查找是否有生成凭证
				if(relationCollection.size()>0){
					EntityViewInfo voucherView = new EntityViewInfo();
					FilterInfo voucherFilter = new FilterInfo();
					voucherFilter.getFilterItems().add(new FilterItemInfo("srcObjectID", relationCollection.get(0).getDestObjectID(),CompareType.EQUALS)); //预制证的单据ID
					voucherFilter.getFilterItems().add(new FilterItemInfo("destEntityID", "2652E01E",CompareType.EQUALS)); //凭证证单据BOSType
					voucherView.setFilter(voucherFilter);
					//通过预制证的ID和凭证的bosType查找生成的凭证
					BOTRelationCollection relationVouCollection = BOTRelationFactory.getLocalInstance(ctx).getCollection(voucherView);
					//如果找到对应关系，则说明生成了预制证，通过目标单据ID（也就是凭证ID）将对应数据进行删除
					if(relationVouCollection.size()>0){
						BOTRelationFactory.getLocalInstance(ctx).delete(new ObjectUuidPK(relationVouCollection.get(0).getId()));
						VoucherCollection voucherCollection = VoucherFactory.getLocalInstance(ctx).getVoucherCollection("select *,company.*,period.*,description where id = '"+relationVouCollection.get(0).getDestObjectID()+"'");
						if(voucherCollection.size()>0){
							int result = GLWebServiceFacadeFactory.getLocalInstance(ctx).deleteVoucherByID(voucherCollection.get(0).getCompany().getNumber(), voucherCollection.get(0).getId().toString());
							if(result!=0){
								throw  new EASBizException(new NumericExceptionSubItem("","删除凭证失败，失败编号："+result));
							}else{
								ActProVoucherInfo actProVoucherInfo = ActProVoucherFactory.getLocalInstance(ctx).getActProVoucherInfo("where id = '"+relationVouCollection.get(0).getSrcObjectID()+"'");
							     if(actProVoucherInfo != null){
							      actProVoucherInfo.setVoucherState(voucherState.pro);
							      actProVoucherInfo.setFivouchered(false);
							      //更新操作
							         SelectorItemCollection sc = new SelectorItemCollection();
							         sc.add(new SelectorItemInfo("voucherState"));
							         sc.add( new SelectorItemInfo("fivouchered"));
							         ActProVoucherFactory.getLocalInstance(ctx).updatePartial(actProVoucherInfo, sc);
							     }
							}
						}
						//actionDelVoucher_actionPerformed(e);
					}
					//将对应的预制证进行删除（删除预制证之前应该先将预制证的下游单据凭证进行删除）
					BOTRelationFactory.getLocalInstance(ctx).delete(new ObjectUuidPK(relationCollection.get(0).getId()));
					ActProVoucherFactory.getLocalInstance(ctx).delete(new ObjectUuidPK(relationCollection.get(0).getDestObjectID()));
					String generateVoucherTemp = new GenerateVoucherTempUtil().generateVoucherTemp(id,rulerNumber,ctx);
					if (generateVoucherTemp.length() > 0) {
						errorMsg.append(generateVoucherTemp);
					}
				}
			}
			if(errorMsg!=null&&errorMsg.length()>0){
				throw new EASBizException(new NumericExceptionSubItem("",errorMsg.toString()));
			}
		} catch (Exception e) {
			throw new EASBizException(new NumericExceptionSubItem("",e.getMessage()));
		}
	}
	
	/**
	 * 前台方法刷新预制证方法
	 * @param hashSet
	 * @param rulerNumber
	 * @param ctx
	 * @throws EASBizException
	 */
	public static void deleteAndCreateVoucher(HashSet<String> hashSet,String rulerNumber) throws EASBizException{
		StringBuffer errorMsg = new StringBuffer();
		try {
			for (String id : hashSet) {
				EntityViewInfo view = new EntityViewInfo();
				FilterInfo filter = new FilterInfo();
				filter.getFilterItems().add(new FilterItemInfo("srcObjectID", id,CompareType.EQUALS)); //租金收入对应的收款核销单据ID
				filter.getFilterItems().add(new FilterItemInfo("destEntityID", "E9E7296C",CompareType.EQUALS)); //预制证单据BOSType
				view.setFilter(filter);
				//通过对应的收款记录找到单据生成的预制证并进行删除
				BOTRelationCollection relationCollection = BOTRelationFactory.getRemoteInstance().getCollection(view);
				//如果找到了对应的预制凭证则通过目标单据（也就是预制证ID）去查找是否有生成凭证
				if(relationCollection.size()>0){
					EntityViewInfo voucherView = new EntityViewInfo();
					FilterInfo voucherFilter = new FilterInfo();
					voucherFilter.getFilterItems().add(new FilterItemInfo("srcObjectID", relationCollection.get(0).getDestObjectID(),CompareType.EQUALS)); //预制证的单据ID
					voucherFilter.getFilterItems().add(new FilterItemInfo("destEntityID", "2652E01E",CompareType.EQUALS)); //凭证证单据BOSType
					voucherView.setFilter(voucherFilter);
					//通过预制证的ID和凭证的bosType查找生成的凭证
					BOTRelationCollection relationVouCollection = BOTRelationFactory.getRemoteInstance().getCollection(voucherView);
					//如果找到对应关系，则说明生成了预制证，通过目标单据ID（也就是凭证ID）将对应数据进行删除
					if(relationVouCollection.size()>0){
						BOTRelationFactory.getRemoteInstance().delete(new ObjectUuidPK(relationVouCollection.get(0).getId()));
						VoucherCollection voucherCollection = VoucherFactory.getRemoteInstance().getVoucherCollection("select *,company.*,period.*,description where id = '"+relationVouCollection.get(0).getDestObjectID()+"'");
						if(voucherCollection.size()>0){
							int result = GLWebServiceFacadeFactory.getRemoteInstance().deleteVoucherByID(voucherCollection.get(0).getCompany().getNumber(), voucherCollection.get(0).getId().toString());
							if(result!=0){
								throw  new EASBizException(new NumericExceptionSubItem("","删除凭证失败，失败编号："+result));
							}else{
								ActProVoucherInfo actProVoucherInfo = ActProVoucherFactory.getRemoteInstance().getActProVoucherInfo("where id = '"+relationVouCollection.get(0).getSrcObjectID()+"'");
							     if(actProVoucherInfo != null){
							      actProVoucherInfo.setVoucherState(voucherState.pro);
							      actProVoucherInfo.setFivouchered(false);
							      //更新操作
							         SelectorItemCollection sc = new SelectorItemCollection();
							         sc.add(new SelectorItemInfo("voucherState"));
							         sc.add( new SelectorItemInfo("fivouchered"));
							         ActProVoucherFactory.getRemoteInstance().updatePartial(actProVoucherInfo, sc);
							     }
							}
						}
						//actionDelVoucher_actionPerformed(e);
					}
					//将对应的预制证进行删除（删除预制证之前应该先将预制证的下游单据凭证进行删除）
					BOTRelationFactory.getRemoteInstance().delete(new ObjectUuidPK(relationCollection.get(0).getId()));
					ActProVoucherFactory.getRemoteInstance().delete(new ObjectUuidPK(relationCollection.get(0).getDestObjectID()));
					String generateVoucherTemp = new GenerateVoucherTempUtil().generateVoucherTemp(id,rulerNumber,null);
					if (generateVoucherTemp.length() > 0) {
						errorMsg.append(generateVoucherTemp);
					}
				}
			}
			if(errorMsg!=null&&errorMsg.length()>0){
				throw new EASBizException(new NumericExceptionSubItem("",errorMsg.toString()));
			}
		} catch (Exception e) {
			throw new EASBizException(new NumericExceptionSubItem("",e.getMessage()));
		}
	}
	
	/**
	 * 删除凭证
	 * @param hashSet
	 * @param ctx
	 * @throws BOSException 
	 * @throws EASBizException 
	 */
	public static void deleteVoucher(HashSet<String> hashSet, Context ctx) throws BOSException, EASBizException {
		for (String id : hashSet) {
			EntityViewInfo view = new EntityViewInfo();
			FilterInfo filter = new FilterInfo();
			filter.getFilterItems().add(new FilterItemInfo("srcObjectID", id,CompareType.EQUALS)); //租金收入对应的收款核销单据ID
			filter.getFilterItems().add(new FilterItemInfo("destEntityID", "E9E7296C",CompareType.EQUALS)); //预制证单据BOSType
			view.setFilter(filter);
			//通过对应的收款记录找到单据生成的预制证并进行删除
			BOTRelationCollection relationCollection = BOTRelationFactory.getLocalInstance(ctx).getCollection(view);
			//如果找到了对应的预制凭证则通过目标单据（也就是预制证ID）去查找是否有生成凭证
			if(relationCollection.size()>0){
				EntityViewInfo voucherView = new EntityViewInfo();
				FilterInfo voucherFilter = new FilterInfo();
				voucherFilter.getFilterItems().add(new FilterItemInfo("srcObjectID", relationCollection.get(0).getDestObjectID(),CompareType.EQUALS)); //预制证的单据ID
				voucherFilter.getFilterItems().add(new FilterItemInfo("destEntityID", "2652E01E",CompareType.EQUALS)); //凭证证单据BOSType
				voucherView.setFilter(voucherFilter);
				//通过预制证的ID和凭证的bosType查找生成的凭证
				BOTRelationCollection relationVouCollection = BOTRelationFactory.getLocalInstance(ctx).getCollection(voucherView);
				//如果找到对应关系，则说明生成了预制证，通过目标单据ID（也就是凭证ID）将对应数据进行删除
				if(relationVouCollection.size()>0){
					BOTRelationFactory.getLocalInstance(ctx).delete(new ObjectUuidPK(relationVouCollection.get(0).getId()));
					VoucherCollection voucherCollection = VoucherFactory.getLocalInstance(ctx).getVoucherCollection("select *,company.*,period.*,description where id = '"+relationVouCollection.get(0).getDestObjectID()+"'");
					if(voucherCollection.size()>0){
						int result = GLWebServiceFacadeFactory.getLocalInstance(ctx).deleteVoucherByID(voucherCollection.get(0).getCompany().getNumber(), voucherCollection.get(0).getId().toString());
						if(result!=0){
							throw  new EASBizException(new NumericExceptionSubItem("","删除凭证失败，失败编号："+result));
						}else{
							ActProVoucherInfo actProVoucherInfo = ActProVoucherFactory.getLocalInstance(ctx).getActProVoucherInfo("where id = '"+relationVouCollection.get(0).getSrcObjectID()+"'");
						     if(actProVoucherInfo != null){
						      actProVoucherInfo.setVoucherState(voucherState.pro);
						      actProVoucherInfo.setFivouchered(false);
						      //更新操作
						         SelectorItemCollection sc = new SelectorItemCollection();
						         sc.add(new SelectorItemInfo("voucherState"));
						         sc.add( new SelectorItemInfo("fivouchered"));
						         ActProVoucherFactory.getLocalInstance(ctx).updatePartial(actProVoucherInfo, sc);
						     }
						}
					}
				}
			}
		}
	}
}
