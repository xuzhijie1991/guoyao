package com.kingdee.eas.fi.gl.app;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.businessbills.ActProVoucherFactory;
import com.kingdee.eas.custom.businessbills.ActProVoucherInfo;
import com.kingdee.eas.custom.businessbills.voucherState;
import com.kingdee.eas.fi.gl.VoucherCollection;
import com.kingdee.eas.fi.gl.VoucherFactory;
import com.kingdee.eas.framework.SystemEnum;

/**
 * 标准凭证对应后台扩展
 * @author weishengli
 * @date 2019.11.01
 */
public class VoucherControllerBeanEx extends VoucherControllerBean {

	/**
	 * 序列化串行标记
	 */
	private static final long serialVersionUID = -1844960739828268424L;
	
	//日志对象
	private static final Logger logger = CoreUIObject.getLogger(VoucherControllerBeanEx.class);
	
	
	@Override
	protected void _delete(Context ctx, IObjectPK pk, SystemEnum fromSys)throws BOSException, EASBizException {
		try {
			logger.info("更新对应预制证状态..");
			VoucherCollection voucherCollection = VoucherFactory.getLocalInstance(ctx).getVoucherCollection("where id = '"+pk.toString()+"'");
			super._delete(ctx, pk, fromSys);
			if(voucherCollection.size()>0){
				String sourceBillId = voucherCollection.get(0).getSourceBillId();
				if(sourceBillId != null && !"".equals(sourceBillId)){
					ActProVoucherInfo actProVoucherInfo = ActProVoucherFactory.getLocalInstance(ctx).getActProVoucherInfo("where id = '"+sourceBillId+"'");
					if(actProVoucherInfo != null){
						actProVoucherInfo.setVoucherState(voucherState.pro);
						actProVoucherInfo.setCreatVoucherUserName("");
						//更新操作
					    SelectorItemCollection sc = new SelectorItemCollection();
					    sc.add(new SelectorItemInfo("voucherState"));
					    sc.add(new SelectorItemInfo("creatVoucherUserName"));
					    ActProVoucherFactory.getLocalInstance(ctx).updatePartial(actProVoucherInfo, sc);
					}
				}
			}
		} catch (Exception e) {
			logger.info("未删除成功，不用更新预制证...");
		}
	}
	@Override
	protected IObjectPK _submit(Context ctx, IObjectValue model)
			throws BOSException, EASBizException {
		// TODO Auto-generated method stub
		return super._submit(ctx, model);
	}
}
