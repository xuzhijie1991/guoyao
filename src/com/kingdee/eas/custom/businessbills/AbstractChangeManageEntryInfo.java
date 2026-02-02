package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractChangeManageEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractChangeManageEntryInfo()
    {
        this("id");
    }
    protected AbstractChangeManageEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 租金序列变更分录 's 单据头 property 
     */
    public com.kingdee.eas.custom.businessbills.ChangeManageInfo getParent()
    {
        return (com.kingdee.eas.custom.businessbills.ChangeManageInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.businessbills.ChangeManageInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:租金序列变更分录's 期次（前）property 
     */
    public String getIssueBefore()
    {
        return getString("issueBefore");
    }
    public void setIssueBefore(String item)
    {
        setString("issueBefore", item);
    }
    /**
     * Object:租金序列变更分录's 租金日（前）property 
     */
    public java.util.Date getRentDateBefore()
    {
        return getDate("rentDateBefore");
    }
    public void setRentDateBefore(java.util.Date item)
    {
        setDate("rentDateBefore", item);
    }
    /**
     * Object:租金序列变更分录's 租金（前）property 
     */
    public java.math.BigDecimal getRentBefore()
    {
        return getBigDecimal("rentBefore");
    }
    public void setRentBefore(java.math.BigDecimal item)
    {
        setBigDecimal("rentBefore", item);
    }
    /**
     * Object:租金序列变更分录's 本金（前）property 
     */
    public java.math.BigDecimal getPrincipalBefore()
    {
        return getBigDecimal("principalBefore");
    }
    public void setPrincipalBefore(java.math.BigDecimal item)
    {
        setBigDecimal("principalBefore", item);
    }
    /**
     * Object:租金序列变更分录's 利息（前）property 
     */
    public java.math.BigDecimal getInterestBefore()
    {
        return getBigDecimal("interestBefore");
    }
    public void setInterestBefore(java.math.BigDecimal item)
    {
        setBigDecimal("interestBefore", item);
    }
    /**
     * Object:租金序列变更分录's 期次（后）property 
     */
    public String getIssueAfter()
    {
        return getString("issueAfter");
    }
    public void setIssueAfter(String item)
    {
        setString("issueAfter", item);
    }
    /**
     * Object:租金序列变更分录's 租金日（后）property 
     */
    public java.util.Date getRentDateAfter()
    {
        return getDate("rentDateAfter");
    }
    public void setRentDateAfter(java.util.Date item)
    {
        setDate("rentDateAfter", item);
    }
    /**
     * Object:租金序列变更分录's 租金（后）property 
     */
    public java.math.BigDecimal getRentAfter()
    {
        return getBigDecimal("rentAfter");
    }
    public void setRentAfter(java.math.BigDecimal item)
    {
        setBigDecimal("rentAfter", item);
    }
    /**
     * Object:租金序列变更分录's 本金（后）property 
     */
    public java.math.BigDecimal getPrincipalAfter()
    {
        return getBigDecimal("principalAfter");
    }
    public void setPrincipalAfter(java.math.BigDecimal item)
    {
        setBigDecimal("principalAfter", item);
    }
    /**
     * Object:租金序列变更分录's 利息（后）property 
     */
    public java.math.BigDecimal getInterestAfter()
    {
        return getBigDecimal("interestAfter");
    }
    public void setInterestAfter(java.math.BigDecimal item)
    {
        setBigDecimal("interestAfter", item);
    }
    /**
     * Object:租金序列变更分录's 税率（前）property 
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
     * Object:租金序列变更分录's 税后利息（前）property 
     */
    public java.math.BigDecimal getNoTaxInterestBefore()
    {
        return getBigDecimal("noTaxInterestBefore");
    }
    public void setNoTaxInterestBefore(java.math.BigDecimal item)
    {
        setBigDecimal("noTaxInterestBefore", item);
    }
    /**
     * Object:租金序列变更分录's 税后利息（后）property 
     */
    public java.math.BigDecimal getNoTaxInterestAfter()
    {
        return getBigDecimal("noTaxInterestAfter");
    }
    public void setNoTaxInterestAfter(java.math.BigDecimal item)
    {
        setBigDecimal("noTaxInterestAfter", item);
    }
    /**
     * Object:租金序列变更分录's 按金额调整（前）property 
     */
    public java.math.BigDecimal getAmountAdjBefore()
    {
        return getBigDecimal("amountAdjBefore");
    }
    public void setAmountAdjBefore(java.math.BigDecimal item)
    {
        setBigDecimal("amountAdjBefore", item);
    }
    /**
     * Object:租金序列变更分录's 按金额调整（后）property 
     */
    public java.math.BigDecimal getAmountAdjAfter()
    {
        return getBigDecimal("amountAdjAfter");
    }
    public void setAmountAdjAfter(java.math.BigDecimal item)
    {
        setBigDecimal("amountAdjAfter", item);
    }
    /**
     * Object:租金序列变更分录's 按比例调整（前）property 
     */
    public java.math.BigDecimal getRatioAdjBefore()
    {
        return getBigDecimal("ratioAdjBefore");
    }
    public void setRatioAdjBefore(java.math.BigDecimal item)
    {
        setBigDecimal("ratioAdjBefore", item);
    }
    /**
     * Object:租金序列变更分录's 按比例调整（后）property 
     */
    public java.math.BigDecimal getRatioAdjAfter()
    {
        return getBigDecimal("ratioAdjAfter");
    }
    public void setRatioAdjAfter(java.math.BigDecimal item)
    {
        setBigDecimal("ratioAdjAfter", item);
    }
    /**
     * Object:租金序列变更分录's eleasing计划ID（前）property 
     */
    public String getPlanIdBefore()
    {
        return getString("planIdBefore");
    }
    public void setPlanIdBefore(String item)
    {
        setString("planIdBefore", item);
    }
    /**
     * Object:租金序列变更分录's eleasing计划ID（后）property 
     */
    public String getPlanIdAfter()
    {
        return getString("planIdAfter");
    }
    public void setPlanIdAfter(String item)
    {
        setString("planIdAfter", item);
    }
    /**
     * Object: 租金序列变更分录 's 税率 property 
     */
    public com.kingdee.eas.custom.bills.TaxRateInfo getTaxRateInfo()
    {
        return (com.kingdee.eas.custom.bills.TaxRateInfo)get("taxRateInfo");
    }
    public void setTaxRateInfo(com.kingdee.eas.custom.bills.TaxRateInfo item)
    {
        put("taxRateInfo", item);
    }
    /**
     * Object:租金序列变更分录's 税率（后）property 
     */
    public java.math.BigDecimal getTaxRateAfter()
    {
        return getBigDecimal("taxRateAfter");
    }
    public void setTaxRateAfter(java.math.BigDecimal item)
    {
        setBigDecimal("taxRateAfter", item);
    }
    /**
     * Object:租金序列变更分录's 收款金额property 
     */
    public java.math.BigDecimal getRevAmount()
    {
        return getBigDecimal("revAmount");
    }
    public void setRevAmount(java.math.BigDecimal item)
    {
        setBigDecimal("revAmount", item);
    }
    /**
     * Object:租金序列变更分录's 坐扣金额property 
     */
    public java.math.BigDecimal getPutPayAmount()
    {
        return getBigDecimal("putPayAmount");
    }
    public void setPutPayAmount(java.math.BigDecimal item)
    {
        setBigDecimal("putPayAmount", item);
    }
    /**
     * Object:租金序列变更分录's 抵扣金额property 
     */
    public java.math.BigDecimal getMarginAmount()
    {
        return getBigDecimal("marginAmount");
    }
    public void setMarginAmount(java.math.BigDecimal item)
    {
        setBigDecimal("marginAmount", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("82902FB6");
    }
}