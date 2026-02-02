package com.kingdee.eas.custom.dataacquist.bill;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractBudgetAndExecuteEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractBudgetAndExecuteEntryInfo()
    {
        this("id");
    }
    protected AbstractBudgetAndExecuteEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 预算情况 's 单据头 property 
     */
    public com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteInfo getParent()
    {
        return (com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:预算情况's 预算年度property 
     */
    public String getBudgetYear()
    {
        return getString("budgetYear");
    }
    public void setBudgetYear(String item)
    {
        setString("budgetYear", item);
    }
    /**
     * Object:预算情况's 年初预算property 
     */
    public java.math.BigDecimal getBeginYearBudget()
    {
        return getBigDecimal("beginYearBudget");
    }
    public void setBeginYearBudget(java.math.BigDecimal item)
    {
        setBigDecimal("beginYearBudget", item);
    }
    /**
     * Object:预算情况's 调整后预算年度property 
     */
    public String getBudgetYearAdjust()
    {
        return getString("budgetYearAdjust");
    }
    public void setBudgetYearAdjust(String item)
    {
        setString("budgetYearAdjust", item);
    }
    /**
     * Object:预算情况's 调整后预算property 
     */
    public java.math.BigDecimal getBeginYearBudgetAdjust()
    {
        return getBigDecimal("beginYearBudgetAdjust");
    }
    public void setBeginYearBudgetAdjust(java.math.BigDecimal item)
    {
        setBigDecimal("beginYearBudgetAdjust", item);
    }
    /**
     * Object:预算情况's 调整差额property 
     */
    public java.math.BigDecimal getAdjustDiffAmt()
    {
        return getBigDecimal("adjustDiffAmt");
    }
    public void setAdjustDiffAmt(java.math.BigDecimal item)
    {
        setBigDecimal("adjustDiffAmt", item);
    }
    /**
     * Object:预算情况's 日期property 
     */
    public java.util.Date getDate()
    {
        return getDate("date");
    }
    public void setDate(java.util.Date item)
    {
        setDate("date", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("0F5E4467");
    }
}