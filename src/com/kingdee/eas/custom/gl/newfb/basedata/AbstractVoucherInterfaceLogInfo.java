package com.kingdee.eas.custom.gl.newfb.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractVoucherInterfaceLogInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractVoucherInterfaceLogInfo()
    {
        this("id");
    }
    protected AbstractVoucherInterfaceLogInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 凭证接口日志 's 调用者 property 
     */
    public com.kingdee.eas.base.permission.UserInfo getCaller()
    {
        return (com.kingdee.eas.base.permission.UserInfo)get("caller");
    }
    public void setCaller(com.kingdee.eas.base.permission.UserInfo item)
    {
        put("caller", item);
    }
    /**
     * Object:凭证接口日志's 调用方IPproperty 
     */
    public String getHost()
    {
        return getString("host");
    }
    public void setHost(String item)
    {
        setString("host", item);
    }
    /**
     * Object:凭证接口日志's 调用时间property 
     */
    public java.util.Date getBizDate()
    {
        return getDate("bizDate");
    }
    public void setBizDate(java.util.Date item)
    {
        setDate("bizDate", item);
    }
    /**
     * Object:凭证接口日志's 请求参数property 
     */
    public byte[] getParams()
    {
        return (byte[])get("params");
    }
    public void setParams(byte[] item)
    {
        put("params", item);
    }
    /**
     * Object:凭证接口日志's 请求报文property 
     */
    public byte[] getRequest()
    {
        return (byte[])get("request");
    }
    public void setRequest(byte[] item)
    {
        put("request", item);
    }
    /**
     * Object:凭证接口日志's 响应报文property 
     */
    public byte[] getResponse()
    {
        return (byte[])get("response");
    }
    public void setResponse(byte[] item)
    {
        put("response", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("0D56703C");
    }
}