package com.kingdee.eas.custom.simplytools.ftptool;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Enumeration;
import java.util.PropertyResourceBundle;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.eas.custom.simplytools.ftptool.utils.Ftp;
import com.kingdee.eas.custom.simplytools.ftptool.utils.FtpUtil2;
import com.kingdee.util.StringUtils;


public class FTPToolFacadeControllerBean extends AbstractFTPToolFacadeControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.simplytools.ftptool.FTPToolFacadeControllerBean");
    
    private final String CONFIG_FILENAME = "/\\127.0.0.1\\D$\\ftp\\ftp_config.properties";
    protected void _renameFile(Context ctx)throws BOSException
    {
    	ResourceBundle config = getResource(ctx);
    	if (config == null) {
    		logger.error("[→→→要读取的文件：[ " + CONFIG_FILENAME +" ]配置加载失败！←←←]");
    		return;
    	}
    	String ip = config.getString("ip");
    	String user = config.getString("user");
    	String pwd = config.getString("pwd");
    	String path = config.getString("path");
    	int port = Integer.valueOf(config.getString("port"));
    	System.out.println("FTP server IP :" + ip);
    	System.out.println("FTP server USER :" + user);
    	System.out.println("FTP server PATH :" + path);
    	System.out.println("FTP server PORT :" + port);
    	Ftp ftpInstance=new Ftp(ip, user, pwd, port, path);
		FtpUtil2 ftpUtil=new FtpUtil2();
		String onlyRenameStr = null;
		try {
			onlyRenameStr = config.getString("onlyRename");
		} catch (Exception e1) {
		}
		if (!StringUtils.isEmpty(onlyRenameStr) && Boolean.valueOf(onlyRenameStr)) {
			try {
				ftpUtil.rename(ftpInstance);
			} catch (Exception e) {
				logger.error("[→→→更名失败：" + e.getMessage());
				e.printStackTrace();
			} 
		} else {
			try {
				ftpUtil.changeCharSet(ftpInstance);
			} catch (Exception e) {
				logger.error("[→→→变更字符集失败：" + e.getMessage());
				e.printStackTrace();
			} 
		}
		
    }
	private ResourceBundle getResource(Context ctx) {
		FileInputStream fileInputStream = null;
		InputStream vis_loadProp = null;
		try {
			File file = new File(CONFIG_FILENAME);
			System.out.println("绝对路径：" + file.getAbsolutePath());
			if (!file.exists()) {
				logger.error("[→→→要读取的文件：[ " + CONFIG_FILENAME +" ]不存在！←←←]");
            	return null;
			}
				
			fileInputStream = new FileInputStream(CONFIG_FILENAME);
			vis_loadProp = new BufferedInputStream(fileInputStream);
			if (vis_loadProp==null) {
				logger.error("[→→→要读取的文件：[ " + CONFIG_FILENAME +" ]内容为空！←←←]");
				return null;
			}
			ResourceBundle vResBundle = new PropertyResourceBundle(vis_loadProp);
			return vResBundle;
		} catch (Exception e) {
			return null;
		}
		finally
		{
			try {
				if (fileInputStream!=null)
					fileInputStream.close();
			} catch (IOException e) {
			}			
		}
       
	}
    
}