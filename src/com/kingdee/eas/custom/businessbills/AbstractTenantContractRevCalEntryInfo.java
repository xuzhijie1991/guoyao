package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractTenantContractRevCalEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractTenantContractRevCalEntryInfo()
    {
        this("id");
    }
    protected AbstractTenantContractRevCalEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 收入分布分录 's null property 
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
     * Object:收入分布分录's 利息月份property 
     */
    public String getMonth()
    {
        return getString("month");
    }
    public void setMonth(String item)
    {
        setString("month", item);
    }
    /**
     * Object:收入分布分录's 月利息property 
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
     * Object:收入分布分录's 不含咨询费月利息property 
     */
    public java.math.BigDecimal getNoConsultInterest()
    {
        return getBigDecimal("noConsultInterest");
    }
    public void setNoConsultInterest(java.math.BigDecimal item)
    {
        setBigDecimal("noConsultInterest", item);
    }
    /**
     * Object:收入分布分录's 服务费月利息property 
     */
    public java.math.BigDecimal getServiceInterest()
    {
        return getBigDecimal("serviceInterest");
    }
    public void setServiceInterest(java.math.BigDecimal item)
    {
        setBigDecimal("serviceInterest", item);
    }
    /**
     * Object:收入分布分录's 去税后月利息property 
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
     * Object:收入分布分录's 税金property 
     */
    public java.math.BigDecimal getInterestTax()
    {
        return getBigDecimal("interestTax");
    }
    public void setInterestTax(java.math.BigDecimal item)
    {
        setBigDecimal("interestTax", item);
    }
    /**
     * Object:收入分布分录's 去税后不含咨询费月利息property 
     */
    public java.math.BigDecimal getNoConsultNoTaxInterst()
    {
        return getBigDecimal("noConsultNoTaxInterst");
    }
    public void setNoConsultNoTaxInterst(java.math.BigDecimal item)
    {
        setBigDecimal("noConsultNoTaxInterst", item);
    }
    /**
     * Object:收入分布分录's 不含咨询费税金property 
     */
    public java.math.BigDecimal getNoConsultInterestTax()
    {
        return getBigDecimal("noConsultInterestTax");
    }
    public void setNoConsultInterestTax(java.math.BigDecimal item)
    {
        setBigDecimal("noConsultInterestTax", item);
    }
    /**
     * Object:收入分布分录's 去税后服务费月利息property 
     */
    public java.math.BigDecimal getServiceNoTaxInterest()
    {
        return getBigDecimal("serviceNoTaxInterest");
    }
    public void setServiceNoTaxInterest(java.math.BigDecimal item)
    {
        setBigDecimal("serviceNoTaxInterest", item);
    }
    /**
     * Object:收入分布分录's 服务费税金property 
     */
    public java.math.BigDecimal getServiceInterestTax()
    {
        return getBigDecimal("serviceInterestTax");
    }
    public void setServiceInterestTax(java.math.BigDecimal item)
    {
        setBigDecimal("serviceInterestTax", item);
    }
    /**
     * Object:收入分布分录's 期间property 
     */
    public String getPeriod()
    {
        return getString("period");
    }
    public void setPeriod(String item)
    {
        setString("period", item);
    }
    /**
     * Object:收入分布分录's 税后手续费收入property 
     */
    public java.math.BigDecimal getNoTaxHandFee()
    {
        return getBigDecimal("noTaxHandFee");
    }
    public void setNoTaxHandFee(java.math.BigDecimal item)
    {
        setBigDecimal("noTaxHandFee", item);
    }
    /**
     * Object:收入分布分录's 税后咨询费收入property 
     */
    public java.math.BigDecimal getNoTaxConsultFee()
    {
        return getBigDecimal("noTaxConsultFee");
    }
    public void setNoTaxConsultFee(java.math.BigDecimal item)
    {
        setBigDecimal("noTaxConsultFee", item);
    }
    /**
     * Object:收入分布分录's 税后利息收入（预算）property 
     */
    public java.math.BigDecimal getNoTaxAccrualBud()
    {
        return getBigDecimal("noTaxAccrualBud");
    }
    public void setNoTaxAccrualBud(java.math.BigDecimal item)
    {
        setBigDecimal("noTaxAccrualBud", item);
    }
    /**
     * Object:收入分布分录's 返利收入property 
     */
    public java.math.BigDecimal getRebateAmount()
    {
        return getBigDecimal("rebateAmount");
    }
    public void setRebateAmount(java.math.BigDecimal item)
    {
        setBigDecimal("rebateAmount", item);
    }
    /**
     * Object: 收入分布分录 's 税率% property 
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
     * Object:收入分布分录's 税后咨询费收入(预算)property 
     */
    public java.math.BigDecimal getNoTaxConsultFeeBud()
    {
        return getBigDecimal("noTaxConsultFeeBud");
    }
    public void setNoTaxConsultFeeBud(java.math.BigDecimal item)
    {
        setBigDecimal("noTaxConsultFeeBud", item);
    }
    /**
     * Object:收入分布分录's 税后手续费收入(预算)property 
     */
    public java.math.BigDecimal getNoTaxHandFeeBud()
    {
        return getBigDecimal("noTaxHandFeeBud");
    }
    public void setNoTaxHandFeeBud(java.math.BigDecimal item)
    {
        setBigDecimal("noTaxHandFeeBud", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("915D1404");
    }
}