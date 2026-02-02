package com.kingdee.eas.custom.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractBizPeriodSigleWayInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractBizPeriodSigleWayInfo()
    {
        this("id");
    }
    protected AbstractBizPeriodSigleWayInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:业务期间's 开始时间property 
     */
    public java.util.Date getStartTime()
    {
        return getDate("startTime");
    }
    public void setStartTime(java.util.Date item)
    {
        setDate("startTime", item);
    }
    /**
     * Object:业务期间's 结束时间property 
     */
    public java.util.Date getEndTime()
    {
        return getDate("endTime");
    }
    public void setEndTime(java.util.Date item)
    {
        setDate("endTime", item);
    }
    /**
     * Object:业务期间's 是否关账property 
     */
    public boolean isIsClost()
    {
        return getBoolean("isClost");
    }
    public void setIsClost(boolean item)
    {
        setBoolean("isClost", item);
    }
    /**
     * Object:业务期间's 期间property 
     */
    public String getPeriodNumber()
    {
        return getString("periodNumber");
    }
    public void setPeriodNumber(String item)
    {
        setString("periodNumber", item);
    }
    /**
     * Object:业务期间's 年份property 
     */
    public int getPeriodYear()
    {
        return getInt("periodYear");
    }
    public void setPeriodYear(int item)
    {
        setInt("periodYear", item);
    }
    /**
     * Object:业务期间's 是否为当前期间property 
     */
    public boolean isIsCurrentPeriod()
    {
        return getBoolean("isCurrentPeriod");
    }
    public void setIsCurrentPeriod(boolean item)
    {
        setBoolean("isCurrentPeriod", item);
    }
    /**
     * Object: 业务期间 's 财务组织 property 
     */
    public com.kingdee.eas.basedata.org.CompanyOrgUnitInfo getCompany()
    {
        return (com.kingdee.eas.basedata.org.CompanyOrgUnitInfo)get("company");
    }
    public void setCompany(com.kingdee.eas.basedata.org.CompanyOrgUnitInfo item)
    {
        put("company", item);
    }
    /**
     * Object:业务期间's 关账时间property 
     */
    public java.util.Date getCloseTime()
    {
        return getDate("closeTime");
    }
    public void setCloseTime(java.util.Date item)
    {
        setDate("closeTime", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("386524F1");
    }
}