package org.apache.axis.providers.java.util;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;
import org.apache.log4j.Logger;
import org.apache.axis.providers.java.util.SafeProperties;

/**
 * 配置文件操作工具类
 * @author kingdee
 * @date 2019-08-14
 * @description 配置文件的读写操作
 *
 */
public class PropertiesUtil {
	/**
	 * 日志对象
	 */
	private static Logger logger = Logger.getLogger("com.kingdee.eas.mg.util.PropertiesUtil");
	/**
	 * 读取配置文件
	 * @param propertiesFilePath	配置文件路径
	 * @param propertiesFileName	配置文件名称
	 * @return
	 */
	public static Map<String,String> readProperties(String propertiesFilePath,String propertiesFileName){
		//配置文件操作类
		SafeProperties prop = new SafeProperties();     
		//结果集接收Map
		Map<String,String> result = new LinkedHashMap<String,String>();
		try{
	        //读取属性文件
	         InputStreamReader in = new InputStreamReader(new FileInputStream(propertiesFilePath+propertiesFileName),"UTF-8");
	         prop.load(in);     ///加载属性列表
	         Iterator<String> it=prop.stringPropertyNames().iterator();
	         logger.info(">>> 读取配置文件："+propertiesFileName+"开始 <<<");
	         while(it.hasNext()){
	        	 String key=it.next();
	        	 result.put(key, prop.getProperty(key));
	         }
	         logger.info(">>> 读取配置文件："+propertiesFileName+"结束 <<<");
	         in.close();
		}catch(Exception e){
			e.printStackTrace();
			logger.error(e);
        }
		return result;
	}
	
	/**
	 * 写入配置文件
	 * @param propertiesFilePath	配置文件路径
	 * @param propertiesFileName	配置文件名称
	 * @param isAppend	是否是拼接添加（是，则在原基础上添加配置信息；否，则覆盖原基础信息）
	 * @param valueMap	配置信息Map
	 * @return
	 */
	public static void writeProperties(String propertiesFilePath,String propertiesFileName,boolean isAppend,Map<String,String> valueMap){
		//配置文件操作类
		Properties prop = new Properties();   
		try{
			//保存属性到文件
			OutputStreamWriter oFile = new OutputStreamWriter(new FileOutputStream(propertiesFilePath+propertiesFileName, isAppend));//true表示追加打开
            logger.info(">>> 写入配置文件："+propertiesFileName+"开始 <<<");
            //遍历添加配置
            for (String key : valueMap.keySet()) {
            	prop.setProperty(key, valueMap.get(key));
			}
            prop.store(oFile, "The New properties file is on here!");
            logger.info(">>> 写入配置文件："+propertiesFileName+"结束 <<<");
            oFile.close();
		}catch(Exception e){
			e.printStackTrace();
			logger.error(e);
        }
	}
}

