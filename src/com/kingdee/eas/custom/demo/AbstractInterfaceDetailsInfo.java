package com.kingdee.eas.custom.demo;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractInterfaceDetailsInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractInterfaceDetailsInfo()
    {
        this("id");
    }
    protected AbstractInterfaceDetailsInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 接口详情 's 来源系统 property 
     */
    public com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysInfo getSourceSys()
    {
        return (com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysInfo)get("sourceSys");
    }
    public void setSourceSys(com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysInfo item)
    {
        put("sourceSys", item);
    }
    /**
     * Object:接口详情's 请求报文property 
     */
    public String getRequest()
    {
        return getString("request");
    }
    public void setRequest(String item)
    {
        setString("request", item);
    }
    /**
     * Object:接口详情's 接收时间property 
     */
    public java.util.Date getReceDate()
    {
        return getDate("receDate");
    }
    public void setReceDate(java.util.Date item)
    {
        setDate("receDate", item);
    }
    /**
     * Object:接口详情's 方法名property 
     */
    public String getMethodName()
    {
        return getString("methodName");
    }
    public void setMethodName(String item)
    {
        setString("methodName", item);
    }
    /**
     * Object: 接口详情 's 调用者 property 
     */
    public com.kingdee.eas.base.permission.UserInfo getCaller()
    {
        return (com.kingdee.eas.base.permission.UserInfo)get("caller");
    }
    public void setCaller(com.kingdee.eas.base.permission.UserInfo item)
    {
        put("caller", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("1B6AA949");
    }
}