package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractDistributionTaxInEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractDistributionTaxInEntryInfo()
    {
        this("id");
    }
    protected AbstractDistributionTaxInEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 分录 's 单据头 property 
     */
    public com.kingdee.eas.custom.bills.DistributionTaxInInfo getParent()
    {
        return (com.kingdee.eas.custom.bills.DistributionTaxInInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.bills.DistributionTaxInInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:分录's 收入分布(含税)property 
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
    /**
     * Object:分录's 比列property 
     */
    public java.math.BigDecimal getProportion()
    {
        return getBigDecimal("proportion");
    }
    public void setProportion(java.math.BigDecimal item)
    {
        setBigDecimal("proportion", item);
    }
    /**
     * Object:分录's 收入分布(不含税)property 
     */
    public java.math.BigDecimal getDistributionSumNoTax()
    {
        return getBigDecimal("distributionSumNoTax");
    }
    public void setDistributionSumNoTax(java.math.BigDecimal item)
    {
        setBigDecimal("distributionSumNoTax", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("BEF9062D");
    }
}