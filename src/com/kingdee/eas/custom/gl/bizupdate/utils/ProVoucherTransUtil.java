package com.kingdee.eas.custom.gl.bizupdate.utils;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.Map.Entry;

import javax.swing.JEditorPane;

import org.apache.log4j.Logger;

import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;
import redis.clients.jedis.JedisPoolConfig;
import redis.clients.jedis.ScanParams;
import redis.clients.jedis.ScanResult;


import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.google.gson.JsonObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.ContextUtils;
import com.kingdee.bos.framework.cache.CustomCacheService;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.base.dap.DAPAssistant;
import com.kingdee.eas.basedata.master.account.AccountViewInfo;
import com.kingdee.eas.basedata.master.auxacct.AssistantHGInfo;
import com.kingdee.eas.basedata.master.auxacct.AsstActTypeInfo;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.dei.tool.CommonUtilFacadeFactory;
import com.kingdee.eas.custom.util.RedisUtil;


public class ProVoucherTransUtil {

//	static CustomCacheService assistantHGCache = new CustomCacheService("cache.voucherHGCache");
	//redis缓存key的前缀
	public static final String PROKEY = "eas:assistantHG:";
	private static HashMap<String,AssistantHGInfo> assistantHGMap = new HashMap();
	
	//获取核算组合项GeneralAsstActType
	public static AssistantHGInfo getAssistantHGProToVoucher(Context ctx, String id1,String id2,AsstActTypeInfo asstActTypeInfo1,AsstActTypeInfo asstActTypeInfo2,AccountViewInfo accountViewInfo){
		String key = id1 + "++" + id2;
		Boolean isUseRedis = false;
		int timeOut = 60 * 30;
		try {
			JSONObject RedisConfig = CommonUtilFacadeFactory.getLocalInstance(ctx).getTemplateJson("RedisConfig");
			isUseRedis = (Boolean)RedisConfig.get("isUseRedis");
			timeOut = (Integer)RedisConfig.get("timeOut");
		} catch (BOSException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		AssistantHGInfo assistHg = null;
		if(isUseRedis){
			//使用redis缓存
			key = PROKEY + key;
			assistHg = (AssistantHGInfo)RedisUtil.getCache(ctx,key);
			try {
				if(assistHg == null){
					HashMap<String, GeneralAsstActTypeInfo> asstHGAttributeMap = new HashMap();  
					if(asstActTypeInfo1 != null){					
						GeneralAsstActTypeInfo generalAsstActTypeInfo = new GeneralAsstActTypeInfo();
						generalAsstActTypeInfo.put("id",  id1);
						asstHGAttributeMap.put(asstActTypeInfo1.getAsstHGAttribute(),generalAsstActTypeInfo);
					}
					if(asstActTypeInfo2 != null){					
						GeneralAsstActTypeInfo generalAsstActTypeInfo1 = new GeneralAsstActTypeInfo();
						generalAsstActTypeInfo1.put("id",  id2);
						asstHGAttributeMap.put(asstActTypeInfo2.getAsstHGAttribute(),generalAsstActTypeInfo1);
					}
					//获取assistHg
					 DAPAssistant assistant = new DAPAssistant();
					 assistHg = assistant.getAssistantHG(ctx, accountViewInfo, asstHGAttributeMap);
					 //缓存
					 RedisUtil.cacheValue(ctx, key, assistHg, timeOut);
				}
			} catch (EASBizException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (BOSException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} 
		}else{
			//使用map缓存
			assistHg = assistantHGMap.get(key);
			if(assistHg == null){
				HashMap<String, GeneralAsstActTypeInfo> asstHGAttributeMap = new HashMap();  
				if(asstActTypeInfo1 != null){					
					GeneralAsstActTypeInfo generalAsstActTypeInfo = new GeneralAsstActTypeInfo();
					generalAsstActTypeInfo.put("id",  id1);
					asstHGAttributeMap.put(asstActTypeInfo1.getAsstHGAttribute(),generalAsstActTypeInfo);
				}
				if(asstActTypeInfo2 != null){					
					GeneralAsstActTypeInfo generalAsstActTypeInfo1 = new GeneralAsstActTypeInfo();
					generalAsstActTypeInfo1.put("id",  id2);
					asstHGAttributeMap.put(asstActTypeInfo2.getAsstHGAttribute(),generalAsstActTypeInfo1);
				}
				//获取assistHg
				 DAPAssistant assistant = new DAPAssistant();
				 try {
					assistHg = assistant.getAssistantHG(ctx, accountViewInfo, asstHGAttributeMap);
					assistantHGMap.put(key, assistHg);
				} catch (EASBizException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (BOSException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
		

		return assistHg;
	}
	
	//根据id构造核算组合项  
	public static AssistantHGInfo getAssistantHGById(Context ctx, String id){
		AssistantHGInfo assistHg = new AssistantHGInfo();
		assistHg.setId(BOSUuid.read(id));
		
		return assistHg;
	}
	
	/**
	 * 清除核算组合项缓存
	 * @return
	 */
	public static boolean clearAssistantHGChache(){
		assistantHGMap.clear();
		return true;
	}
	
	
//	public static String clearAssistantHGChache(){
//		String allKey = proKey + "*";
//		Jedis jedis = RedisUtil.getJedis();
//		ScanParams scanParams = new ScanParams();
//        scanParams.match(allKey.getBytes(charset));
//        scanParams.count(1000);
//        ScanResult<String> sr = jedis.scan("0", scanParams);
//        List<String> keys = sr.getResult();
//		for(String key: keys){
//			jedis.del(key.getBytes(charset));
//		}
//		RedisUtil.close(jedis);
//		return "删除" + keys.size() + "条记录" ;
//	}
	
}
