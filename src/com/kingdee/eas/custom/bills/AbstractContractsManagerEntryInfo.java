package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractContractsManagerEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractContractsManagerEntryInfo()
    {
        this("id");
    }
    protected AbstractContractsManagerEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 租金序列分录 's null property 
     */
    public com.kingdee.eas.custom.bills.ContractsManagerInfo getParent()
    {
        return (com.kingdee.eas.custom.bills.ContractsManagerInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.bills.ContractsManagerInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:租金序列分录's 期次property 
     */
    public String getIssue()
    {
        return getString("issue");
    }
    public void setIssue(String item)
    {
        setString("issue", item);
    }
    /**
     * Object:租金序列分录's 税率property 
     */
    public java.math.BigDecimal getTaxRate()
    {
        return getBigDecimal("taxRate");
    }
    public void setTaxRate(java.math.BigDecimal item)
    {
        setBigDecimal("taxRate", item);
    }
    /**
     * Object:租金序列分录's 应收日期property 
     */
    public java.util.Date getAppDate()
    {
        return getDate("appDate");
    }
    public void setAppDate(java.util.Date item)
    {
        setDate("appDate", item);
    }
    /**
     * Object:租金序列分录's 应收租金property 
     */
    public java.math.BigDecimal getAppRent()
    {
        return getBigDecimal("appRent");
    }
    public void setAppRent(java.math.BigDecimal item)
    {
        setBigDecimal("appRent", item);
    }
    /**
     * Object:租金序列分录's 应收本金property 
     */
    public java.math.BigDecimal getAppPrincipal()
    {
        return getBigDecimal("appPrincipal");
    }
    public void setAppPrincipal(java.math.BigDecimal item)
    {
        setBigDecimal("appPrincipal", item);
    }
    /**
     * Object:租金序列分录's 应收利息property 
     */
    public java.math.BigDecimal getAppInterest()
    {
        return getBigDecimal("appInterest");
    }
    public void setAppInterest(java.math.BigDecimal item)
    {
        setBigDecimal("appInterest", item);
    }
    /**
     * Object:租金序列分录's 调息方式property 
     */
    public String getAdjustInterestWay()
    {
        return getString("adjustInterestWay");
    }
    public void setAdjustInterestWay(String item)
    {
        setString("adjustInterestWay", item);
    }
    /**
     * Object:租金序列分录's 调息时点property 
     */
    public String getAdjustInterestTime()
    {
        return getString("adjustInterestTime");
    }
    public void setAdjustInterestTime(String item)
    {
        setString("adjustInterestTime", item);
    }
    /**
     * Object:租金序列分录's 年利率property 
     */
    public java.math.BigDecimal getInterestRate()
    {
        return getBigDecimal("interestRate");
    }
    public void setInterestRate(java.math.BigDecimal item)
    {
        setBigDecimal("interestRate", item);
    }
    /**
     * Object:租金序列分录's 按金额调整property 
     */
    public java.math.BigDecimal getAmountAdj()
    {
        return getBigDecimal("amountAdj");
    }
    public void setAmountAdj(java.math.BigDecimal item)
    {
        setBigDecimal("amountAdj", item);
    }
    /**
     * Object:租金序列分录's 按比例调整property 
     */
    public java.math.BigDecimal getRatioAdj()
    {
        return getBigDecimal("ratioAdj");
    }
    public void setRatioAdj(java.math.BigDecimal item)
    {
        setBigDecimal("ratioAdj", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("63015BBF");
    }
}