package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractIncomeDistributionEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractIncomeDistributionEntryInfo()
    {
        this("id");
    }
    protected AbstractIncomeDistributionEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 分录 's 单据头 property 
     */
    public com.kingdee.eas.custom.bills.IncomeDistributionInfo getParent()
    {
        return (com.kingdee.eas.custom.bills.IncomeDistributionInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.bills.IncomeDistributionInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:分录's 收入类型property 
     */
    public com.kingdee.eas.custom.businessbills.incomeType getIncomeType()
    {
        return com.kingdee.eas.custom.businessbills.incomeType.getEnum(getString("incomeType"));
    }
    public void setIncomeType(com.kingdee.eas.custom.businessbills.incomeType item)
    {
		if (item != null) {
        setString("incomeType", item.getValue());
		}
    }
    /**
     * Object:分录's 起租日property 
     */
    public java.util.Date getStartDate()
    {
        return getDate("startDate");
    }
    public void setStartDate(java.util.Date item)
    {
        setDate("startDate", item);
    }
    /**
     * Object:分录's 资产出表日property 
     */
    public java.util.Date getDepartureDate()
    {
        return getDate("departureDate");
    }
    public void setDepartureDate(java.util.Date item)
    {
        setDate("departureDate", item);
    }
    /**
     * Object:分录's 停息月property 
     */
    public String getEndMonth()
    {
        return getString("endMonth");
    }
    public void setEndMonth(String item)
    {
        setString("endMonth", item);
    }
    /**
     * Object:分录's 起息月property 
     */
    public String getStartMonth()
    {
        return getString("startMonth");
    }
    public void setStartMonth(String item)
    {
        setString("startMonth", item);
    }
    /**
     * Object:分录's 收入分布property 
     */
    public java.math.BigDecimal getDistributionSum()
    {
        return getBigDecimal("distributionSum");
    }
    public void setDistributionSum(java.math.BigDecimal item)
    {
        setBigDecimal("distributionSum", item);
    }
    /**
     * Object: 分录 's 业务类型 property 
     */
    public com.kingdee.eas.custom.basedata.TenBizTypeInfo getBizType()
    {
        return (com.kingdee.eas.custom.basedata.TenBizTypeInfo)get("bizType");
    }
    public void setBizType(com.kingdee.eas.custom.basedata.TenBizTypeInfo item)
    {
        put("bizType", item);
    }
    /**
     * Object:分录's 期间property 
     */
    public String getPeriod()
    {
        return getString("period");
    }
    public void setPeriod(String item)
    {
        setString("period", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("24520A1E");
    }
}