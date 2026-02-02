package com.kingdee.eas.custom.gl.skhx;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.eas.custom.gl.dei.tool.CommonUtilFacadeFactory;

public class SKHXFacadeUtils {
	
	public static String getInCond(List<String> idList) {
  		StringBuffer sb = new StringBuffer();
  		for(int i = 0;i < idList.size(); i++){
  	  		if (i == idList.size() - 1) {
  	  			sb.append("'" + idList.get(i) + "'");
  	  		}else{
  	  			sb.append("'" + idList.get(i) + "',");
  	  		}
  	  	}
  	  	return sb.toString();
  	}
	 /**
     * 获取一次性处理的默认条数，根据模板配置，默认20
     * @param ctx
     * @return
     */
    public static int getDefaultCount(Context ctx){
    	int default_count = 20;
    	try {
			JSONObject templateJson = CommonUtilFacadeFactory.getLocalInstance(ctx).getTemplateJson("SKHX_PROVOUCHER_CONFIG");
			default_count = templateJson.getIntValue("default_count");
		} catch (BOSException e) {
			System.out.println("获取默认条数异常：" + e.getMessage());
			e.printStackTrace();
		}
    	return default_count;
    }
    
    public static  String initDateByMonth(){
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(new Date());
		calendar.add(Calendar.MONTH, -1);
		calendar.set(Calendar.DAY_OF_MONTH, 1);
		calendar.set(Calendar.HOUR_OF_DAY, 0);
		calendar.set(Calendar.MINUTE, 0);
		calendar.set(Calendar.SECOND, 0);
		return sdf.format(calendar.getTime());
	}
}
