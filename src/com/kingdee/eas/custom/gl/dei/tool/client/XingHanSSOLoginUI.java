/**
 * output package name
 */
package com.kingdee.eas.custom.gl.dei.tool.client;

import java.awt.event.*;
import java.util.Map;

import org.apache.log4j.Logger;

import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.gl.dei.tool.CommonUtilFacadeFactory;
import com.kingdee.eas.framework.*;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.util.StringUtils;

/**
 * output class name
 */
public class XingHanSSOLoginUI extends AbstractXingHanSSOLoginUI
{
    private static final Logger logger = CoreUIObject.getLogger(XingHanSSOLoginUI.class);
    private String templateNum = "SSOConfig";
    /**
     * output class constructor
     */
    public XingHanSSOLoginUI() throws Exception
    {
        super();
    }

    /**
     * output storeFields method
     */
    public void storeFields()
    {
        super.storeFields();
    }
    @Override
    public void onLoad() throws Exception {
    	// TODO Auto-generated method stub
    	JSONObject data = new JSONObject();
    	JSONObject templateJson = null;
		try {
			templateJson = CommonUtilFacadeFactory.getRemoteInstance()
				.getTemplateJson(templateNum);
		} catch (Exception e) {
			MsgBox.showInfo(e.getMessage());
			SysUtil.abort();
		}
    	String tatget_url = templateJson.getString("index_url");
    	if (StringUtils.isEmpty(tatget_url)) {
    		MsgBox.showInfo("请配置index_url信息");
    		SysUtil.abort();
    	}
    	String base_url = templateJson.getString("base_url");
    	if (StringUtils.isEmpty(base_url)) {
    		MsgBox.showInfo("请配置base_url信息");
    		SysUtil.abort();
    	}
    	System.out.println("target_url:" + tatget_url);
    	System.out.println("base_url:" + base_url);
//    	"http://10.51.3.107:8022/ierp/index.html?formId=pc_main_console";
    	String access_token = null;
		try {
			access_token = CommonUtilFacadeFactory.getRemoteInstance().getAccessToken(true);
		} catch (Exception e) {
			MsgBox.showInfo(e.getMessage());
			SysUtil.abort();
		}
		Map<String, Object> uiCtx = getUIContext();
		String logType = ((String) uiCtx.get("UIClassParam"));
		if (!StringUtils.isEmpty(logType)) {
			String temp = templateJson.getString(logType);
			if (!StringUtils.isEmpty(temp)) {
				tatget_url = temp;
			}
			
		}
		System.out.println("last_target_url:" + tatget_url);
    	String baseUrl = base_url + "/accessTokenLogin.do?access_token=" + access_token + "&redirect=" + tatget_url;
    	System.out.println("last_base_url:" + baseUrl);
//    	String baseUrl = "http://10.51.3.107:8022/ierp/accessTokenLogin.do?access_token=" + access_token + "&redirect=" + tatget_url;
    	FrameWorkUtils.openByDefaultBrowser(baseUrl);
    	SysUtil.abort();
    }
}