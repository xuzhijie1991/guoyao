// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SMSValidataCodeUtil.java from InputFileObject

package com.kingdee.eas.cp.eip.sso.web.validatecode;

import com.kingdee.bos.Context;
import com.kingdee.eas.cp.eip.sso.web.EASCredentials;
import com.kingdee.eas.cp.eip.sso.web.server.EASLoginHandler;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import org.apache.log4j.Logger;

public class SMSValidataCodeUtil
{

    public SMSValidataCodeUtil()
    {
    }

    public static final boolean isEnableSMSValidateCode(HttpServletRequest request)
    {
    	EASCredentials credentials = (EASCredentials)request.getSession().getAttribute("secondAuthContext");
//    	Context ctx = EASLoginHandler.getContextBySessionID(credentials.getEasSessionId());
        return false;
    }

    private static Logger logger = Logger.getLogger("com.kingdee.eas.cp.eip.sso.web.validatecode.SMSValidataCodeUtil");
    private static String authType[] = {
        "BaseDB", "KingdeeCloud", "BaseAD", "BaseLDAP"
    };

}
