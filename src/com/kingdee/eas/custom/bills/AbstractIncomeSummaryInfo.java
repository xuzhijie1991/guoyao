package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractIncomeSummaryInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractIncomeSummaryInfo()
    {
        this("id");
    }
    protected AbstractIncomeSummaryInfo(String pkField)
    {
        super(pkField);
        put("entrys", new com.kingdee.eas.custom.bills.IncomeSummaryEntryCollection());
    }
    /**
     * Object: 收入汇总 's 分录 property 
     */
    public com.kingdee.eas.custom.bills.IncomeSummaryEntryCollection getEntrys()
    {
        return (com.kingdee.eas.custom.bills.IncomeSummaryEntryCollection)get("entrys");
    }
    /**
     * Object:收入汇总's 是否生成凭证property 
     */
    public boolean isFivouchered()
    {
        return getBoolean("Fivouchered");
    }
    public void setFivouchered(boolean item)
    {
        setBoolean("Fivouchered", item);
    }
    /**
     * Object: 收入汇总 's 业务编号 property 
     */
    public com.kingdee.eas.custom.businessbills.TenantContractInfo getBizNumber()
    {
        return (com.kingdee.eas.custom.businessbills.TenantContractInfo)get("bizNumber");
    }
    public void setBizNumber(com.kingdee.eas.custom.businessbills.TenantContractInfo item)
    {
        put("bizNumber", item);
    }
    /**
     * Object: 收入汇总 's 承租人 property 
     */
    public com.kingdee.eas.basedata.master.cssp.CustomerInfo getTenant()
    {
        return (com.kingdee.eas.basedata.master.cssp.CustomerInfo)get("tenant");
    }
    public void setTenant(com.kingdee.eas.basedata.master.cssp.CustomerInfo item)
    {
        put("tenant", item);
    }
    /**
     * Object: 收入汇总 's 公司简称 property 
     */
    public com.kingdee.eas.basedata.org.CompanyOrgUnitInfo getCompany()
    {
        return (com.kingdee.eas.basedata.org.CompanyOrgUnitInfo)get("company");
    }
    public void setCompany(com.kingdee.eas.basedata.org.CompanyOrgUnitInfo item)
    {
        put("company", item);
    }
    /**
     * Object: 收入汇总 's 业务类型 property 
     */
    public com.kingdee.eas.custom.basedata.TenBizTypeInfo getBizType()
    {
        return (com.kingdee.eas.custom.basedata.TenBizTypeInfo)get("bizType");
    }
    public void setBizType(com.kingdee.eas.custom.basedata.TenBizTypeInfo item)
    {
        put("bizType", item);
    }
    /**
     * Object:收入汇总's 收入类型property 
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
     * Object:收入汇总's 起租日property 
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
     * Object:收入汇总's 资产出表日property 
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
     * Object:收入汇总's 状态property 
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
     * Object:收入汇总's 不含税收入property 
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
     * Object:收入汇总's 调整金额property 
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
     * Object:收入汇总's 差异property 
     */
    public java.math.BigDecimal getDifference()
    {
        return getBigDecimal("difference");
    }
    public void setDifference(java.math.BigDecimal item)
    {
        setBigDecimal("difference", item);
    }
    /**
     * Object:收入汇总's 分布合计property 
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
     * Object:收入汇总's 起息月property 
     */
    public String getStartMonth()
    {
        return getString("startMonth");
    }
    public void setStartMonth(String item)
    {
        setString("startMonth", item);
    }
    /**
     * Object:收入汇总's 停息月property 
     */
    public String getEndMonth()
    {
        return getString("endMonth");
    }
    public void setEndMonth(String item)
    {
        setString("endMonth", item);
    }
    /**
     * Object:收入汇总's 备注property 
     */
    public String getRemark()
    {
        return getString("remark");
    }
    public void setRemark(String item)
    {
        setString("remark", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("E6A07976");
    }
}