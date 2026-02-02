// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CheckSecondAuthentication.java from InputFileObject

package com.kingdee.eas.cp.eip.sso.web.server;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.jasig.cas.web.flow.AbstractLoginAction;
import org.jasig.cas.web.flow.util.ContextUtils;
import org.springframework.webflow.execution.Event;
import org.springframework.webflow.execution.RequestContext;

import com.kingdee.bos.Context;
import com.kingdee.eas.cp.eip.sso.web.EASCredentials;

// Referenced classes of package com.kingdee.eas.cp.eip.sso.web.server:
//            EASLoginHandler

public class CheckSecondAuthentication extends AbstractLoginAction
{

    public CheckSecondAuthentication()
    {
    }

    protected Event doExecuteInternal(RequestContext context, String ticketGrantingTicketId, String service, boolean gateway, boolean renew, boolean warn)
    {
        HttpServletRequest request = ContextUtils.getHttpServletRequest(context);
        ContextUtils.addAttribute(context, "ticketGrantingTicketId", context.getConversationScope().get("tgt"));
        String authType = request.getParameter("authType");
        if(StringUtils.isEmpty(authType))
            return success();
        if(0 == Integer.parseInt(authType))
        {
            EASCredentials credentials = (EASCredentials)request.getSession().getAttribute("secondAuthContext");
            Context ctx = EASLoginHandler.getContextBySessionID(credentials.getEasSessionId());
            try
            {
                String vcode = request.getParameter("vcode");
//                SMSValidataCodeFacadeFactory.getLocalInstance(ctx).checkCode(credentials.getUsername(), vcode);
            }
            catch(Exception e)
            {
                logger.error("\u6821\u9A8C\u5931\u8D25\uFF01", e);
                request.setAttribute("errMsg", e.getMessage());
                request.setAttribute("checkError", "true");
                return error();
            }
        }
        return success();
    }

    private static Logger logger = Logger.getLogger("com.kingdee.eas.cp.eip.sso.web.server.CheckSecondAuthentication");
    private static final int AUTHTYPE_SMS = 0;

}
