package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractAdjustInterestMatterEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractAdjustInterestMatterEntryInfo()
    {
        this("id");
    }
    protected AbstractAdjustInterestMatterEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 分录 's 单据头 property 
     */
    public com.kingdee.eas.custom.businessbills.AdjustInterestMatterInfo getParent()
    {
        return (com.kingdee.eas.custom.businessbills.AdjustInterestMatterInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.businessbills.AdjustInterestMatterInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:分录's 期次property 
     */
    public String getBefIssue()
    {
        return getString("befIssue");
    }
    public void setBefIssue(String item)
    {
        setString("befIssue", item);
    }
    /**
     * Object:分录's 调整前本金property 
     */
    public java.math.BigDecimal getBefCapital()
    {
        return getBigDecimal("befCapital");
    }
    public void setBefCapital(java.math.BigDecimal item)
    {
        setBigDecimal("befCapital", item);
    }
    /**
     * Object:分录's 调整前租金property 
     */
    public java.math.BigDecimal getForeRentAmt()
    {
        return getBigDecimal("foreRentAmt");
    }
    public void setForeRentAmt(java.math.BigDecimal item)
    {
        setBigDecimal("foreRentAmt", item);
    }
    /**
     * Object:分录's 调整前利息property 
     */
    public java.math.BigDecimal getBeforeIntAmt()
    {
        return getBigDecimal("beforeIntAmt");
    }
    public void setBeforeIntAmt(java.math.BigDecimal item)
    {
        setBigDecimal("beforeIntAmt", item);
    }
    /**
     * Object:分录's 调整前税金property 
     */
    public java.math.BigDecimal getBeforeTaxAmt()
    {
        return getBigDecimal("beforeTaxAmt");
    }
    public void setBeforeTaxAmt(java.math.BigDecimal item)
    {
        setBigDecimal("beforeTaxAmt", item);
    }
    /**
     * Object:分录's 调整后租金property 
     */
    public java.math.BigDecimal getAfterRentAmt()
    {
        return getBigDecimal("afterRentAmt");
    }
    public void setAfterRentAmt(java.math.BigDecimal item)
    {
        setBigDecimal("afterRentAmt", item);
    }
    /**
     * Object:分录's 调整后利息property 
     */
    public java.math.BigDecimal getAfterIntAmt()
    {
        return getBigDecimal("afterIntAmt");
    }
    public void setAfterIntAmt(java.math.BigDecimal item)
    {
        setBigDecimal("afterIntAmt", item);
    }
    /**
     * Object:分录's 调整后税金property 
     */
    public java.math.BigDecimal getAfterTaxAmt()
    {
        return getBigDecimal("afterTaxAmt");
    }
    public void setAfterTaxAmt(java.math.BigDecimal item)
    {
        setBigDecimal("afterTaxAmt", item);
    }
    /**
     * Object:分录's 租金差异property 
     */
    public java.math.BigDecimal getRentDifferences()
    {
        return getBigDecimal("rentDifferences");
    }
    public void setRentDifferences(java.math.BigDecimal item)
    {
        setBigDecimal("rentDifferences", item);
    }
    /**
     * Object:分录's 利息差异property 
     */
    public java.math.BigDecimal getIntDifferences()
    {
        return getBigDecimal("intDifferences");
    }
    public void setIntDifferences(java.math.BigDecimal item)
    {
        setBigDecimal("intDifferences", item);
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
    /**
     * Object:分录's 调息前版本property 
     */
    public String getVersionBefore()
    {
        return getString("versionBefore");
    }
    public void setVersionBefore(String item)
    {
        setString("versionBefore", item);
    }
    /**
     * Object:分录's 按金额调整property 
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
     * Object:分录's 按比例调整property 
     */
    public java.math.BigDecimal getRatioAdj()
    {
        return getBigDecimal("ratioAdj");
    }
    public void setRatioAdj(java.math.BigDecimal item)
    {
        setBigDecimal("ratioAdj", item);
    }
    /**
     * Object:分录's 调整后本金property 
     */
    public java.math.BigDecimal getAfterCapital()
    {
        return getBigDecimal("afterCapital");
    }
    public void setAfterCapital(java.math.BigDecimal item)
    {
        setBigDecimal("afterCapital", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("65BB6B11");
    }
}