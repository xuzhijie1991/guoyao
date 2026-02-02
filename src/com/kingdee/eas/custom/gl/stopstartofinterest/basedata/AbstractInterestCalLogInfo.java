package com.kingdee.eas.custom.gl.stopstartofinterest.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractInterestCalLogInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractInterestCalLogInfo()
    {
        this("id");
    }
    protected AbstractInterestCalLogInfo(String pkField)
    {
        super(pkField);
        put("Entry", new com.kingdee.eas.custom.gl.stopstartofinterest.basedata.InterestCalLogEntryCollection());
    }
    /**
     * Object:停息起息操作日志's 操作property 
     */
    public com.kingdee.eas.custom.businessbills.interestState getOpera()
    {
        return com.kingdee.eas.custom.businessbills.interestState.getEnum(getString("opera"));
    }
    public void setOpera(com.kingdee.eas.custom.businessbills.interestState item)
    {
		if (item != null) {
        setString("opera", item.getValue());
		}
    }
    /**
     * Object: 停息起息操作日志 's 用户 property 
     */
    public com.kingdee.eas.base.permission.UserInfo getUser()
    {
        return (com.kingdee.eas.base.permission.UserInfo)get("user");
    }
    public void setUser(com.kingdee.eas.base.permission.UserInfo item)
    {
        put("user", item);
    }
    /**
     * Object:停息起息操作日志's 时间property 
     */
    public java.util.Date getDate()
    {
        return getDate("date");
    }
    public void setDate(java.util.Date item)
    {
        setDate("date", item);
    }
    /**
     * Object:停息起息操作日志's IPproperty 
     */
    public String getIp()
    {
        return getString("ip");
    }
    public void setIp(String item)
    {
        setString("ip", item);
    }
    /**
     * Object:停息起息操作日志's 合同号property 
     */
    public String getCtNum()
    {
        return getString("ctNum");
    }
    public void setCtNum(String item)
    {
        setString("ctNum", item);
    }
    /**
     * Object: 停息起息操作日志 's 第1个表体 property 
     */
    public com.kingdee.eas.custom.gl.stopstartofinterest.basedata.InterestCalLogEntryCollection getEntry()
    {
        return (com.kingdee.eas.custom.gl.stopstartofinterest.basedata.InterestCalLogEntryCollection)get("Entry");
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("072794E2");
    }
}