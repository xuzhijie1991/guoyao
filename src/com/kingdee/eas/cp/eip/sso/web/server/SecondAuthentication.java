// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SecondAuthentication.java from InputFileObject

package com.kingdee.eas.cp.eip.sso.web.server;

import com.kingdee.eas.cp.eip.sso.web.EASCredentials;
import com.kingdee.eas.cp.eip.sso.web.validatecode.SMSValidataCodeUtil;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import org.jasig.cas.web.flow.AbstractLoginAction;
import org.jasig.cas.web.flow.util.ContextUtils;
import org.springframework.webflow.core.collection.MutableAttributeMap;
import org.springframework.webflow.execution.Event;
import org.springframework.webflow.execution.RequestContext;

public class SecondAuthentication extends AbstractLoginAction
{

    public SecondAuthentication()
    {
    }

    protected Event doExecuteInternal(RequestContext context, String ticketGrantingTicketId, String service, boolean gateway, boolean renew, boolean warn)
    {
        EASCredentials credentials = (EASCredentials)context.getConversationScope().get("secondAuthContext");
        HttpServletRequest request = ContextUtils.getHttpServletRequest(context);
        request.getSession().setAttribute("secondAuthContext", credentials);
        boolean isRequiredCheck = isRequiredCheck(request);
        if(isRequiredCheck)
            return result("secondAuthenticationRequired");
        else
            return result("secondAuthenticationNotRequired");
    }

    private boolean isRequiredCheck(HttpServletRequest request)
    {
        boolean isRequiredSMSCheck = SMSValidataCodeUtil.isEnableSMSValidateCode(request);
        if(isRequiredSMSCheck)
        {
            request.getSession().setAttribute("secondAuthType", "SMS");
            return true;
        } else
        {
            return false;
        }
    }
}
