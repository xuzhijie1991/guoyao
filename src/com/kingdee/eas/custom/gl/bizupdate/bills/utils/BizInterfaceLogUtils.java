package com.kingdee.eas.custom.gl.bizupdate.bills.utils;

import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.springframework.beans.BeanUtils;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.commonutil.facade.CommonUtilFacadeFactory;
import com.kingdee.eas.custom.gl.bizupdate.bills.BizInteractLogHelperFacadeFactory;
import com.kingdee.eas.custom.gl.bizupdate.bills.BizInteractLogInfo;
import com.kingdee.eas.custom.gl.bizupdate.bills.IBizInteractLog;
import com.kingdee.eas.custom.gl.bizupdate.bills.IBizInteractLogHelperFacade;
import com.kingdee.eas.custom.gl.bizupdate.bills.app.BizWFStateEnum;
import com.kingdee.eas.custom.gl.bizupdate.bills.app.StateEnum;
import com.kingdee.eas.custom.gl.bizupdate.utils.BizUpdateUtils;
import com.kingdee.eas.custom.util.EleasingFacadeParm;

public class BizInterfaceLogUtils extends BizUpdateUtilsBase{
	private static ExecutorService executor  = Executors.newCachedThreadPool(); 
	
	/**
	 * 新建
	 * 
	 * @param ctx
	 * @param bizSysNo
	 * @param bizMethodNo
	 */
	public void addNewBizLog(Context ctx, String bizSysNo, String bizMethodNo,
			String trancateNo) {
		try {
			IBizInteractLog instance = getInstance(ctx);
			BizInteractLogInfo billInfo = new BizInteractLogInfo();
			billInfo.put("prefix", "BIZLOG");
			billInfo.setNumber(CommonUtilFacadeFactory.getLocalInstance(ctx)
					.getCustomNum(billInfo, 9));
			Date nowDate = new Date();
			billInfo.setStartDate(nowDate);
			billInfo.setBizDate(nowDate);
			billInfo.setBizSys(BizUpdateUtils.getSourceSysByNum(ctx, bizSysNo));
			billInfo.setBizMethod(BizUpdateUtils.getBizMethodByNum(ctx,
					bizMethodNo));
			billInfo.setTransacteNum(trancateNo);
			billInfo.setWfState(BizWFStateEnum.CONSUME);
			instance.addnew(billInfo);
		} catch (BOSException e) {
			e.printStackTrace();
		} catch (EASBizException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * 更新结果，成功、失败
	 * 
	 * @param ctx
	 * @param bizSysNo
	 * @param bizMethodNo
	 * @param tranNo
	 * @param state
	 *            成功、失败
	 */
	public void updateBizLogState(Context ctx, String bizSysNo,
			String bizMethodNo, String tranNo, StateEnum state, String data) {
		try {
			updateBizLogByField(ctx, bizSysNo, bizMethodNo, tranNo,
					new String[] { "state", "endDate", "response" },
					new Object[] { state, new Date(), data });
		} catch (EASBizException e) {
			e.printStackTrace();
		} catch (BOSException e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * 手工执行
	 * @param ctx
	 * @param bizSysNo
	 * @param bizMethodNo
	 * @param tranNo
	 * @throws BOSException 
	 * @throws EASBizException 
	 */
	public void manual(Context ctx, String bizSysNo, String bizMethodNo,
			String tranNo) throws BOSException, EASBizException {
		
		
//		callBackToBizSys(ctx, bizSysNo, bizMethodNo, tranNo, url, data);
	}

	/**
	 * 所有接口的入口
	 * @param ctx
	 * @param p 接口对象
	 * @throws BOSException 
	 * @throws EASBizException 
	 */
	public void interfaceEntrance(Context ctx, String bizSysNo, String bizMethodNo, String transNo, String data, int scense) throws BOSException, EASBizException {
		// TODO Auto-generated method stub
		IBizInteractLogHelperFacade instance = null;
			if (ctx == null) {
				instance = BizInteractLogHelperFacadeFactory.getRemoteInstance();
			} else {
				instance = BizInteractLogHelperFacadeFactory.getLocalInstance(ctx);
			}
			main(instance, ctx, bizSysNo, bizMethodNo, transNo, data, scense);
		
		
	}
	private void main(final IBizInteractLogHelperFacade instance, final Context ctx, final String bizSysNo, final String bizMethodNo, final String transNo, final String data, final int scense) throws EASBizException, BOSException{
		instance.deal(bizSysNo, BizUpdateUtils.getBizMethodNumBySimple(ctx, bizMethodNo), transNo, data, scense);
	}
}
