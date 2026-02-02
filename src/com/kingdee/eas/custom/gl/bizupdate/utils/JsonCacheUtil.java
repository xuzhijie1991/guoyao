package com.kingdee.eas.custom.gl.bizupdate.utils;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

import org.apache.log4j.Logger;

import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.gl.dei.tool.CommonUtilFacadeFactory;
/**
 * 文件读取操作工具类型（Json字符串缓存操作）
 * @author weishengli
 * @date 2019-09-29
 * @description 使用IO流进行文件保存操作
 */
public class JsonCacheUtil {
	/**
	 * 日志对象
	 */
	private static Logger logger = Logger.getLogger("com.kingdee.eas.custom.gl.bizupdate.utils.JsonCacheUtil");
	/**
     * 保存数据
     * @param filePath 文件保存路径
     * @param fileName 文件名称
     * @param data json字符串
     * @param code 字符串编码
     */
    public static String saveDataToFile(String filePath,String fileName,String data, String code){
    	logger.info(">>>>>文件保存开始---START <<<<<");
    	//返回内容承载
    	StringBuffer returnStr = new StringBuffer("");
    	//IO流
        BufferedWriter writer = null;
        //创建目录
        File dir = new File(filePath);
        if (dir.exists()) {
        	returnStr.append(">-目录" + filePath + "已存在，无需创建！-<");
        	logger.error("[→→→目标目录" + filePath + "已经存在！←←←]");
        }
        if (!filePath.endsWith(File.separator)) {
            filePath = filePath + File.separator;
        }
        //创建目录
        if (dir.mkdirs()) {
        	logger.error("[→→→创建目录" + filePath + "成功！←←←]");
        	returnStr.append(">-目录" + filePath + "创建成功！-<\n");
        } 
        File file = new File(filePath+ fileName + ".txt");
        System.out.println(file+"file");
        //如果文件不存在，则新建一个
        if(!file.exists()){
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        //写入
        try {
            writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file,false), code));
            writer.write(data);
        } catch (IOException e) {
            e.printStackTrace();
        }finally {
            try {
                if(writer != null){
                    writer.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        logger.info("[→→→文件：" + filePath +fileName+ "保存成功！←←←]");
        logger.info(">>>>>文件保存结束---End <<<<<");
		return returnStr.toString();
    }


    /**
     * 获取数据
     * @param filePath 文件路径
     * @param fileName 文件名称
     * @param code 字符串编码
     */
    public static String readDateFromFile(Context ctx, String filePath,String fileName,String code) {
    	logger.info(">>>>>文件读取开始---START <<<<<");
        //为了确保文件一定在之前是存在的，将字符串路径封装成File对象
        File file = new File(filePath + fileName+ ".txt");
        //访问服务器信息
       /* filePath = filePath.replace(":", "$");
        file = new File("/\\10.51.1.27\\"+filePath + fileName+ ".txt");*/
        //本地
        filePath = filePath.replace(":", "$");
		String ip = "10.51.1.27";
		try {
			if (ctx == null) {
				JSONObject templateJson = CommonUtilFacadeFactory.getRemoteInstance().getTemplateJson("server_config");
				ip = templateJson.getString("serverIP");
			} else {
				JSONObject templateJson = CommonUtilFacadeFactory.getLocalInstance(ctx).getTemplateJson("server_config");
				ip = templateJson.getString("serverIP");
			}
		} catch (BOSException e1) {
			System.out.println("异常：" + e1.getMessage());
		}
//		ip = "127.0.0.1";
        file = new File("/\\" + ip + "\\" + filePath + fileName+ ".txt");
        if(!file.exists()){
        	logger.error("[→→→要读取的文件：[ "+filePath + fileName+ ".txt ]不存在！←←←]");
            return null;
        }
        BufferedReader reader = null;
        String laststr = "";
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream, code);
            reader = new BufferedReader(inputStreamReader);
            String tempString = null;
            while ((tempString = reader.readLine()) != null){
                laststr += tempString;
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        logger.info("[→→→文件：" + filePath +fileName+ "读取成功！←←←]");
        logger.info(">>>>>文件读取结束---END <<<<<");
        return laststr;
    }
}
