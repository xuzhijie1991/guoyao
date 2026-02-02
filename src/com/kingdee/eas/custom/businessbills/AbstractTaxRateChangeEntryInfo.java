package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractTaxRateChangeEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractTaxRateChangeEntryInfo()
    {
        this("id");
    }
    protected AbstractTaxRateChangeEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 分录 's 单据头 property 
     */
    public com.kingdee.eas.custom.businessbills.TaxRateChangeInfo getParent()
    {
        return (com.kingdee.eas.custom.businessbills.TaxRateChangeInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.businessbills.TaxRateChangeInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:分录's 租金property 
     */
    public java.math.BigDecimal getRent()
    {
        return getBigDecimal("rent");
    }
    public void setRent(java.math.BigDecimal item)
    {
        setBigDecimal("rent", item);
    }
    /**
     * Object:分录's 期次property 
     */
    public String getTerm()
    {
        return getString("term");
    }
    public void setTerm(String item)
    {
        setString("term", item);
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
     * Object:分录's 利息property 
     */
    public java.math.BigDecimal getInterest()
    {
        return getBigDecimal("interest");
    }
    public void setInterest(java.math.BigDecimal item)
    {
        setBigDecimal("interest", item);
    }
    /**
     * Object:分录's 调整前税金property 
     */
    public java.math.BigDecimal getBeforeTaxAmount()
    {
        return getBigDecimal("beforeTaxAmount");
    }
    public void setBeforeTaxAmount(java.math.BigDecimal item)
    {
        setBigDecimal("beforeTaxAmount", item);
    }
    /**
     * Object:分录's 调整后税金property 
     */
    public java.math.BigDecimal getAfterTaxAmount()
    {
        return getBigDecimal("afterTaxAmount");
    }
    public void setAfterTaxAmount(java.math.BigDecimal item)
    {
        setBigDecimal("afterTaxAmount", item);
    }
    /**
     * Object:分录's 税金差异property 
     */
    public java.math.BigDecimal getTaxDifferences()
    {
        return getBigDecimal("taxDifferences");
    }
    public void setTaxDifferences(java.math.BigDecimal item)
    {
        setBigDecimal("taxDifferences", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("C883E61E");
    }
}