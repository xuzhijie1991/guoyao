package com.kingdee.eas.custom.budgetmanaement.basicdata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractOtherAddRateInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractOtherAddRateInfo()
    {
        this("id");
    }
    protected AbstractOtherAddRateInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 附加税率 's 公司 property 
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
     * Object:附加税率's 税种property 
     */
    public String getRateType()
    {
        return getString("rateType");
    }
    public void setRateType(String item)
    {
        setString("rateType", item);
    }
    /**
     * Object:附加税率's 附加税率property 
     */
    public java.math.BigDecimal getAddRate()
    {
        return getBigDecimal("addRate");
    }
    public void setAddRate(java.math.BigDecimal item)
    {
        setBigDecimal("addRate", item);
    }
    /**
     * Object:附加税率's 是否启用property 
     */
    public boolean isIsStart()
    {
        return getBoolean("isStart");
    }
    public void setIsStart(boolean item)
    {
        setBoolean("isStart", item);
    }
    /**
     * Object:附加税率's 生效日期property 
     */
    public java.util.Date getStartTime()
    {
        return getDate("startTime");
    }
    public void setStartTime(java.util.Date item)
    {
        setDate("startTime", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("4ACE1FA3");
    }
}