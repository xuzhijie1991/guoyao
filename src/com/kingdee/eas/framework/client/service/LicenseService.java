/*jadclipse*/// Decompiled by Jad v1.5.8e2. Copyright 2001 Pavel Kouznetsov.

package com.kingdee.eas.framework.client.service;

import com.kingdee.bos.metadata.IMetaDataPK;
import com.kingdee.bos.ui.face.IUIObject;
import com.kingdee.eas.base.license.LicenseException;
import com.kingdee.eas.base.license.LicenseUserInfo;
import com.kingdee.eas.base.license.client.LicenseController;
import com.kingdee.eas.base.license.client.monitor.LicenseClientUtil;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.framework.client.CoreUI;
import com.kingdee.eas.framework.client.FrameWorkClientUtils;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.util.StringUtils;
import java.util.*;

import org.apache.log4j.Logger;

/**
 * πÊ±‹µÙLicense
 * @author hanhao
 *
 */
public class LicenseService
{

    public LicenseService(IUIObject ui)
    {
        logger = Logger.getLogger(com.kingdee.eas.framework.client.service.LicenseService.class);
        hasLicence = false;
        this.ui = ui;
    }

    public void checkLicence()
        throws Exception
    {
//        LicenseUserInfo user = (LicenseUserInfo)SysContext.getSysContext().getProperty("License.UserInfo");
//        LicenseController lc = FrameWorkClientUtils.getLicenseController();
//        String className = getUIClassName(ui);
//        if(!needCheck(lc, className))
//            return;
//        int licenselcFlag = lc.requestLicense(user, className);
//        switch(licenselcFlag)
//        {
//        case 3: // '\003'
//        default:
//            break;
//
//        case 1: // '\001'
//            hasLicence = true;
//            if(!licenseRecordList.contains(className))
//                licenseRecordList.add(className);
//            break;
//
//        case 4: // '\004'
//            MsgBox.showDetailAndOK((CoreUI)ui, EASResource.getString("com.kingdee.eas.framework.FrameWorkResource.Error_License_Invalid"), constructMessage(lc, className), 0);
//            abort();
//            break;
//
//        case 2: // '\002'
//            MsgBox.showDetailAndOK((CoreUI)ui, EASResource.getString("com.kingdee.eas.framework.FrameWorkResource.Error_License_NO_SURPLUS"), constructMessage(lc, className), 0);
//            abort();
//            break;
//        }
    }

    public void releaseLicense()
        throws Exception
    {
        String sessionId;
        LicenseController lc;
        if(!hasLicence)
//            break MISSING_BLOCK_LABEL_62;
        	return;
        sessionId = SysContext.getSysContext().getSessionID();
        lc = FrameWorkClientUtils.getLicenseController();
        String className;
        className = getUIClassName(ui);
        if(!needCheck(lc, className))
            return;
        try
        {
            lc.releaseLicense(sessionId, className);
            licenseRecordList.remove(className);
        }
        catch(LicenseException lex) { }
        hasLicence = false;
    }

    private String getUIClassName(IUIObject uiObject)
    {
        String className = null;
        if(uiObject.getMetaDataPK() != null)
            className = uiObject.getMetaDataPK().getFullName();
        else
            className = uiObject.getClass().getName();
        return className;
    }

    private boolean needCheck(LicenseController lc, String fullClassName)
        throws LicenseException
    {
    	Map map = ui.getUIContext();
        String check = (String)map.get("checkLicense");
        
        if(!StringUtils.isEmpty(check) && check.trim().equalsIgnoreCase("true"))
        {
            logger.info("license main menu,need check\uFF1A" + fullClassName);
            return true;
        } else
        {
            logger.info("coreui license unlimited \uFF1A" + fullClassName);
            return false;
        }
    }

    private String constructMessage(LicenseController lc, String className)
        throws LicenseException
    {
        if(lc == null || className == null)
        {
            return "";
        } else
        {
            StringBuffer buffer = new StringBuffer();
            buffer.append(EASResource.getString("com.kingdee.eas.framework.FrameWorkResource.Msg_ClassName"));
            buffer.append(ui.getUITitle() + "[" + getUIClassName(ui) + "]");
            buffer.append("\n");
            buffer.append(constructLicenseMessage(lc, className));
            return buffer.toString();
        }
    }

    private final String getPackageNameForClass(Class cls)
    {
        String packageName = getUIClassName(ui);
        return packageName.substring(0, packageName.lastIndexOf(".") + 1);
    }

    private void abort()
    {
        ((CoreUI)ui).setCursorOfDefault();
        SysUtil.abort();
    }

    public static final List getLicenseRecordList()
    {
        return licenseRecordList;
    }

    public static final String constructLicenseMessage(LicenseController lc, String className)
        throws LicenseException
    {
        if(lc == null || className == null)
            return "";
        StringBuffer buffer = new StringBuffer();
        buffer.append(EASResource.getString("com.kingdee.eas.framework.FrameWorkResource.Msg_ModuleName"));
        String moduleName = lc.getModuleByPackage(className);
        if(moduleName == null || moduleName.trim().length() == 0)
            buffer.append(EASResource.getString("com.kingdee.eas.framework.FrameWorkResource.Msg_UnlimitUI"));
        else
            buffer.append(LicenseClientUtil.getModularAliasNameByModularName(moduleName) + "[" + moduleName + "]");
        buffer.append("\n");
        buffer.append(EASResource.getString("com.kingdee.eas.framework.FrameWorkResource.Msg_SubSystem"));
        String subSysName = LicenseClientUtil.getSubSystemNameByModularName(moduleName);
        if(subSysName == null || subSysName.trim().length() == 0)
            buffer.append(EASResource.getString("com.kingdee.eas.framework.FrameWorkResource.Msg_UnlimitUI"));
        else
            buffer.append(LicenseClientUtil.getModularAliasNameByModularName(subSysName) + "[" + subSysName + "]");
        buffer.append("\n");
        return buffer.toString();
    }

    private Logger logger;
    private boolean hasLicence;
    private IUIObject ui;
    private static List licenseRecordList = new ArrayList();

}


/*
	DECOMPILATION REPORT

	Decompiled from: D:\LY\goocar\lib\client\bos\eas_framework-client.jar
	Total time: 1606 ms
	Jad reported messages/errors:
The class file version is 48.0 (only 45.3, 46.0 and 47.0 are supported)
Couldn't resolve all exception handlers in method releaseLicense
	Exit status: 0
	Caught exceptions:
*/