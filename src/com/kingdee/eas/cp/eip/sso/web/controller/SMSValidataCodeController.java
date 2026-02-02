// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SMSValidataCodeController.java from InputFileObject

package com.kingdee.eas.cp.eip.sso.web.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sf.json.JSONObject;

import org.apache.log4j.Logger;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.AbstractController;

import com.kingdee.bos.Context;
import com.kingdee.eas.base.usermonitor.UserMonitorFactory;
import com.kingdee.eas.cp.eip.sso.web.EASCredentials;
import com.kingdee.eas.cp.eip.sso.web.server.EASLoginHandler;

public class SMSValidataCodeController extends AbstractController
{

    public SMSValidataCodeController()
    {
    }

    protected ModelAndView handleRequestInternal(HttpServletRequest request, HttpServletResponse response)
        throws Exception
    {
        String method = request.getParameter("method");
        EASCredentials credentials = (EASCredentials)request.getSession().getAttribute("secondAuthContext");
        Context ctx = EASLoginHandler.getContextBySessionID(credentials.getEasSessionId());
        JSONObject result = new JSONObject();
        result.put("success", Boolean.valueOf(false));
        if("sendSMSCode".equals(method))
        {
            try
            {
//                int sendType = SMSValidataCodeFacadeFactory.getLocalInstance(ctx).sendCode(credentials.getUsername());
                result.put("success", Boolean.valueOf(true));
                result.put("sendType", Integer.valueOf(1));
                result.put("reSendTime", Integer.valueOf(60));
            }
            catch(Exception e)
            {
                logger.error("\u53D1\u9001\u5931\u8D25\uFF01", e);
                result.put("errMsg", e.getMessage());
            }
            response.setContentType("text/html");
            response.getOutputStream().write(result.toString().getBytes("utf-8"));
        } else
        if("refreshMonitor".equals(method))
        {
            try
            {
                UserMonitorFactory.getLocalInstance(ctx).updateTimerLastOperateTime(ctx.getContextID());
                result.put("success", Boolean.valueOf(true));
            }
            catch(Exception e)
            {
                logger.error("\u5237\u65B0\u7528\u6237\u76D1\u63A7\u5931\u8D25\uFF1A", e);
            }
            response.setContentType("text/html");
            response.getOutputStream().write(result.toString().getBytes("utf-8"));
        } else
        if("returnLogin".equals(method))
        {
//            UserMonitorFactory.getLocalInstance(ctx).deleteSessionAndUserMonitorInfo(ctx.getContextID(), Boolean.valueOf(false));
            response.sendRedirect("/portal");
        }
        return null;
    }

    private static Logger logger = Logger.getLogger("com.kingdee.eas.cp.eip.sso.web.controller.SMSValidataCodeController");

}
