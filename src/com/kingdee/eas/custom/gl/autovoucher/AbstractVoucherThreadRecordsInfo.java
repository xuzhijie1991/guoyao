package com.kingdee.eas.custom.gl.autovoucher;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractVoucherThreadRecordsInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractVoucherThreadRecordsInfo()
    {
        this("id");
    }
    protected AbstractVoucherThreadRecordsInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 凭证线程记录表 's 操作人 property 
     */
    public com.kingdee.eas.base.permission.UserInfo getOperator()
    {
        return (com.kingdee.eas.base.permission.UserInfo)get("operator");
    }
    public void setOperator(com.kingdee.eas.base.permission.UserInfo item)
    {
        put("operator", item);
    }
    /**
     * Object:凭证线程记录表's 操作时间property 
     */
    public java.util.Date getOperateTime()
    {
        return getDate("operateTime");
    }
    public void setOperateTime(java.util.Date item)
    {
        setDate("operateTime", item);
    }
    /**
     * Object:凭证线程记录表's 详情property 
     */
    public String getDetails()
    {
        return getString("details");
    }
    public void setDetails(String item)
    {
        setString("details", item);
    }
    /**
     * Object:凭证线程记录表's 线程状态property 
     */
    public String getState()
    {
        return getString("state");
    }
    public void setState(String item)
    {
        setString("state", item);
    }
    /**
     * Object:凭证线程记录表's 结束时间property 
     */
    public java.util.Date getEndTime()
    {
        return getDate("endTime");
    }
    public void setEndTime(java.util.Date item)
    {
        setDate("endTime", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("4DB623F7");
    }
}