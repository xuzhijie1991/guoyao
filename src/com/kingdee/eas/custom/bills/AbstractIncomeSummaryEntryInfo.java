package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractIncomeSummaryEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractIncomeSummaryEntryInfo()
    {
        this("id");
    }
    protected AbstractIncomeSummaryEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 分录 's 单据头 property 
     */
    public com.kingdee.eas.custom.bills.IncomeSummaryInfo getParent()
    {
        return (com.kingdee.eas.custom.bills.IncomeSummaryInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.bills.IncomeSummaryInfo item)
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
     * Object:分录's 状态property 
     */
    public com.kingdee.eas.custom.businessbills.interestState getStatus()
    {
        return com.kingdee.eas.custom.businessbills.interestState.getEnum(getString("status"));
    }
    public void setStatus(com.kingdee.eas.custom.businessbills.interestState item)
    {
		if (item != null) {
        setString("status", item.getValue());
		}
    }
    /**
     * Object:分录's 不含税收入property 
     */
    public java.math.BigDecimal getNoTaxAmount()
    {
        return getBigDecimal("noTaxAmount");
    }
    public void setNoTaxAmount(java.math.BigDecimal item)
    {
        setBigDecimal("noTaxAmount", item);
    }
    /**
     * Object:分录's 调整金额property 
     */
    public java.math.BigDecimal getAdjustAmount()
    {
        return getBigDecimal("adjustAmount");
    }
    public void setAdjustAmount(java.math.BigDecimal item)
    {
        setBigDecimal("adjustAmount", item);
    }
    /**
     * Object:分录's 差异property 
     */
    public java.math.BigDecimal getDifferences()
    {
        return getBigDecimal("differences");
    }
    public void setDifferences(java.math.BigDecimal item)
    {
        setBigDecimal("differences", item);
    }
    /**
     * Object:分录's 分布合计property 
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
    public com.kingdee.eas.custom.basedata.TenantBizTypeInfo getBizType()
    {
        return (com.kingdee.eas.custom.basedata.TenantBizTypeInfo)get("bizType");
    }
    public void setBizType(com.kingdee.eas.custom.basedata.TenantBizTypeInfo item)
    {
        put("bizType", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("851F189C");
    }
}