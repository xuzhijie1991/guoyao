package com.kingdee.eas.custom.gl.cf.impl;

import net.sf.json.JSONArray;
import net.sf.json.JSONException;
import net.sf.json.JSONObject;


import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.commonutil.facade.CommonUtilFacadeFactory;
import com.kingdee.eas.custom.gl.cf.RepayCapitalAndInterestFactory;
import com.kingdee.eas.custom.gl.cf.RepayCapitalAndInterestInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.util.StringUtils;

/**
 * 还本付息（批量）接口处理类
 * @author Jer
 *
 */
public class InterfaceHelper4RepayCapitalAndInterestBatch extends InterfaceHelper4RepayCapitalAndInterestBase{
	
	public String repayCapitalAndInterestBatch(Context ctx, String eleasingCode,
			String jsonStr) {
		String msg = null;
		try {
			repayCapitalAndInterestBatchEAS(ctx, eleasingCode, jsonStr);
		} catch (Exception e) {
			msg = e.getMessage();
			e.printStackTrace();
		}
		return msg;
	}

	private void repayCapitalAndInterestBatchEAS(final Context ctx, final String eleasingCode,
			String jsonStr) throws EASBizException, BOSException, JSONException {
		//初始化json报文
		final JSONArray jsonArr = initBatchJsonStr(ctx, eleasingCode, jsonStr);
		
		new Thread() {
			@Override
			public void run() {
				luoku(ctx, eleasingCode, jsonArr);
			}
		}.start();
	}
	
	private void luoku(Context ctx, String eleasingCode, JSONArray jsonArr) {
		// TODO Auto-generated method stub
		long timeStart = System.currentTimeMillis();
		//落库
		CoreBaseCollection billCol = new CoreBaseCollection();
		
		RepayCapitalAndInterestInfo info = null;
		StringBuffer sb = new StringBuffer("");
		for (int i = 0; i < jsonArr.size(); i++) {
			System.out.println("循环" + (i+1));
			JSONObject jsonObj = (JSONObject) jsonArr.get(i);
			String sourceBillID = jsonObj.getString("sourceBillID");
			try {
				info = genBill(ctx, jsonObj);
			} catch (Exception e) {
				e.printStackTrace();
				sb.append("sourceBillID：").append(sourceBillID).append("构造单据出错，原因：").append(e.getMessage()).append(";");
				continue;
			}
			billCol.add(info);
		}
		if (!StringUtils.isEmpty(sb.toString())) {
			System.out.println("校验失败，存在错误信息：" + sb.toString());
			try {
				CommonUtilFacadeFactory.getLocalInstance(ctx).callbackLogOfFail(eleasingCode, sb.toString());
			} catch (BOSException e) {
				// TODO Auto-generated catch block
				System.out.println("批量接口落库失败：" + e.getMessage());
				e.printStackTrace();
			}
			return;
		}
		System.out.println("校验成功，正在固化");
		IObjectPK[] pks = null;
		try {
			pks = RepayCapitalAndInterestFactory.getLocalInstance(ctx).addnewBatchData(billCol);
		} catch (EASBizException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		bindEleasingCodeAndBizPks(ctx, eleasingCode, pks);
		long timeEnd = System.currentTimeMillis();
		String msg = jsonArr.size() + "条数据落库成功，总耗时"
		+ (int) ((timeEnd - timeStart)/1000) + "秒";
		System.out.println("===========================================");
		System.out.println(msg);
	}
}
