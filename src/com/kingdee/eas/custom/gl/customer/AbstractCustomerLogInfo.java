package com.kingdee.eas.custom.gl.customer;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractCustomerLogInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractCustomerLogInfo()
    {
        this("id");
    }
    protected AbstractCustomerLogInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:接口日志's 请求报文property 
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
     * Object:接口日志's 相应报文property 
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
     * Object:接口日志's 调用结果property 
     */
    public com.kingdee.eas.custom.gl.customer.SucceedEnum getState()
    {
        return com.kingdee.eas.custom.gl.customer.SucceedEnum.getEnum(getString("state"));
    }
    public void setState(com.kingdee.eas.custom.gl.customer.SucceedEnum item)
    {
		if (item != null) {
        setString("state", item.getValue());
		}
    }
    /**
     * Object:接口日志's 调用时间property 
     */
    public java.util.Date getCallDate()
    {
        return getDate("callDate");
    }
    public void setCallDate(java.util.Date item)
    {
        setDate("callDate", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("F1FF29FA");
    }
}