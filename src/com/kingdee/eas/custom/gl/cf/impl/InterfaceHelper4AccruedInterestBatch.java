package com.kingdee.eas.custom.gl.cf.impl;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.commonutil.facade.CommonUtilFacadeFactory;
import com.kingdee.eas.custom.gl.cf.AccruedInterestFactory;
import com.kingdee.eas.custom.gl.cf.AccruedInterestInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.util.StringUtils;

public class InterfaceHelper4AccruedInterestBatch extends InterfaceHelper4AccruedInterestBase{

	public String accruedInterestBatch(Context ctx, String eleasingCode,
			String jsonStr) {
		String msg = null;
		try {
			accruedInterestBatchEAS(ctx, eleasingCode, jsonStr);
		} catch (Exception e) {
			msg = e.getMessage();
			e.printStackTrace();
		}
		return msg;
	}

	private void accruedInterestBatchEAS(final Context ctx, final String eleasingCode,
			String jsonStr) throws EASBizException, BOSException {
		// TODO Auto-generated method stub
		final JSONArray jsonArr = initBatchJsonStr(ctx, eleasingCode, jsonStr);
		new Thread() {
			@Override
			public void run() {
				luoku(ctx, eleasingCode, jsonArr);
			}
		}.start();
		
	}
	private void luoku(Context ctx, String eleasingCode, JSONArray jsonArr) {
		//落库
		long timeStart = System.currentTimeMillis();
		CoreBaseCollection billCol = new CoreBaseCollection();
		AccruedInterestInfo info = null;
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
			try {
				CommonUtilFacadeFactory.getLocalInstance(ctx).callbackLogOfFail(eleasingCode, sb.toString());
			} catch (BOSException e) {
				// TODO Auto-generated catch block
				System.out.println("批量接口落库失败：" + e.getMessage());
				e.printStackTrace();
			}
			return;
//			throw new EASBizException(new NumericExceptionSubItem("", sb.toString()));
		}
		IObjectPK[] pks = null;
		try {
			pks = AccruedInterestFactory.getLocalInstance(ctx).addnewBatchData(billCol);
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
