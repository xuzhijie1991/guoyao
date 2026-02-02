package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractTenantContractEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractTenantContractEntryInfo()
    {
        this("id");
    }
    protected AbstractTenantContractEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 租金序列分录 's 单据头 property 
     */
    public com.kingdee.eas.custom.businessbills.TenantContractInfo getParent()
    {
        return (com.kingdee.eas.custom.businessbills.TenantContractInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.businessbills.TenantContractInfo item)
    {
        put("parent", item);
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
     * Object:租金序列分录's 税后利息property 
     */
    public java.math.BigDecimal getNoTaxInterest()
    {
        return getBigDecimal("noTaxInterest");
    }
    public void setNoTaxInterest(java.math.BigDecimal item)
    {
        setBigDecimal("noTaxInterest", item);
    }
    /**
     * Object:租金序列分录's 实收日期property 
     */
    public java.util.Date getRevDate()
    {
        return getDate("revDate");
    }
    public void setRevDate(java.util.Date item)
    {
        setDate("revDate", item);
    }
    /**
     * Object:租金序列分录's 实收租金property 
     */
    public java.math.BigDecimal getRevRent()
    {
        return getBigDecimal("revRent");
    }
    public void setRevRent(java.math.BigDecimal item)
    {
        setBigDecimal("revRent", item);
    }
    /**
     * Object:租金序列分录's 实收本金property 
     */
    public java.math.BigDecimal getRevPrincipal()
    {
        return getBigDecimal("revPrincipal");
    }
    public void setRevPrincipal(java.math.BigDecimal item)
    {
        setBigDecimal("revPrincipal", item);
    }
    /**
     * Object:租金序列分录's 实收利息property 
     */
    public java.math.BigDecimal getRevInterest()
    {
        return getBigDecimal("revInterest");
    }
    public void setRevInterest(java.math.BigDecimal item)
    {
        setBigDecimal("revInterest", item);
    }
    /**
     * Object:租金序列分录's 实收余额property 
     */
    public java.math.BigDecimal getRevBalance()
    {
        return getBigDecimal("revBalance");
    }
    public void setRevBalance(java.math.BigDecimal item)
    {
        setBigDecimal("revBalance", item);
    }
    /**
     * Object:租金序列分录's 实收罚息property 
     */
    public java.math.BigDecimal getRevPunish()
    {
        return getBigDecimal("revPunish");
    }
    public void setRevPunish(java.math.BigDecimal item)
    {
        setBigDecimal("revPunish", item);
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
     * Object:租金序列分录's eleasingIdproperty 
     */
    public String getEleasingId()
    {
        return getString("eleasingId");
    }
    public void setEleasingId(String item)
    {
        setString("eleasingId", item);
    }
    /**
     * Object:租金序列分录's 发票信息property 
     */
    public String getTaxInfo()
    {
        return getString("taxInfo");
    }
    public void setTaxInfo(String item)
    {
        setString("taxInfo", item);
    }
    /**
     * Object:租金序列分录's 未收租金property 
     */
    public java.math.BigDecimal getNotRent()
    {
        return getBigDecimal("notRent");
    }
    public void setNotRent(java.math.BigDecimal item)
    {
        setBigDecimal("notRent", item);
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
    /**
     * Object: 租金序列分录 's 税率% property 
     */
    public com.kingdee.eas.custom.bills.TaxRateInfo getTaxRate()
    {
        return (com.kingdee.eas.custom.bills.TaxRateInfo)get("taxRate");
    }
    public void setTaxRate(com.kingdee.eas.custom.bills.TaxRateInfo item)
    {
        put("taxRate", item);
    }
    /**
     * Object:租金序列分录's 网银编码property 
     */
    public String getEBankNumber()
    {
        return getString("eBankNumber");
    }
    public void setEBankNumber(String item)
    {
        setString("eBankNumber", item);
    }
    /**
     * Object:租金序列分录's 税率%property 
     */
    public java.math.BigDecimal getTaxRateStr()
    {
        return getBigDecimal("taxRateStr");
    }
    public void setTaxRateStr(java.math.BigDecimal item)
    {
        setBigDecimal("taxRateStr", item);
    }
    /**
     * Object:租金序列分录's 坐扣金额property 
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
     * Object:租金序列分录's 抵扣金额property 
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
        return new BOSObjectType("052CCB2F");
    }
}