package com.kingdee.eas.custom.commonutil.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractCommonLogInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractCommonLogInfo()
    {
        this("id");
    }
    protected AbstractCommonLogInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:通用日志's 业务日期property 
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
     * Object:通用日志's 请求报文property 
     */
    public String getRequestMsg()
    {
        return getString("requestMsg");
    }
    public void setRequestMsg(String item)
    {
        setString("requestMsg", item);
    }
    /**
     * Object:通用日志's 响应报文property 
     */
    public String getResponseMsg()
    {
        return getString("responseMsg");
    }
    public void setResponseMsg(String item)
    {
        setString("responseMsg", item);
    }
    /**
     * Object:通用日志's 响应状态property 
     */
    public com.kingdee.eas.custom.commonutil.basedata.StatusEnum getStatus()
    {
        return com.kingdee.eas.custom.commonutil.basedata.StatusEnum.getEnum(getString("status"));
    }
    public void setStatus(com.kingdee.eas.custom.commonutil.basedata.StatusEnum item)
    {
		if (item != null) {
        setString("status", item.getValue());
		}
    }
    /**
     * Object:通用日志's 交易码property 
     */
    public String getEleasingCode()
    {
        return getString("eleasingCode");
    }
    public void setEleasingCode(String item)
    {
        setString("eleasingCode", item);
    }
    /**
     * Object:通用日志's 访问IPproperty 
     */
    public String getClientIP()
    {
        return getString("clientIP");
    }
    public void setClientIP(String item)
    {
        setString("clientIP", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("BF5404A2");
    }
}