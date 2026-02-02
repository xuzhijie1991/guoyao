package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractIncomeCalculateEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractIncomeCalculateEntryInfo()
    {
        this("id");
    }
    protected AbstractIncomeCalculateEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 分录 's 单据头 property 
     */
    public com.kingdee.eas.custom.bills.IncomeCalculateInfo getParent()
    {
        return (com.kingdee.eas.custom.bills.IncomeCalculateInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.bills.IncomeCalculateInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:分录's 现金流property 
     */
    public java.math.BigDecimal getCashFlow()
    {
        return getBigDecimal("cashFlow");
    }
    public void setCashFlow(java.math.BigDecimal item)
    {
        setBigDecimal("cashFlow", item);
    }
    /**
     * Object:分录's 日期property 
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
     * Object:分录's 本金property 
     */
    public java.math.BigDecimal getPrincipal()
    {
        return getBigDecimal("principal");
    }
    public void setPrincipal(java.math.BigDecimal item)
    {
        setBigDecimal("principal", item);
    }
    /**
     * Object:分录's 应收利息property 
     */
    public java.math.BigDecimal getRecInterest()
    {
        return getBigDecimal("recInterest");
    }
    public void setRecInterest(java.math.BigDecimal item)
    {
        setBigDecimal("recInterest", item);
    }
    /**
     * Object:分录's 摊余成本property 
     */
    public java.math.BigDecimal getAmortizedCost()
    {
        return getBigDecimal("amortizedCost");
    }
    public void setAmortizedCost(java.math.BigDecimal item)
    {
        setBigDecimal("amortizedCost", item);
    }
    /**
     * Object:分录's 月份property 
     */
    public String getMonth()
    {
        return getString("month");
    }
    public void setMonth(String item)
    {
        setString("month", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("A458C8DC");
    }
}