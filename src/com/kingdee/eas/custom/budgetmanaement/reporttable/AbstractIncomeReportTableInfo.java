package com.kingdee.eas.custom.budgetmanaement.reporttable;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractIncomeReportTableInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractIncomeReportTableInfo()
    {
        this("id");
    }
    protected AbstractIncomeReportTableInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:收入台账's 期间property 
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
     * Object:收入台账's 金额property 
     */
    public java.math.BigDecimal getAmount()
    {
        return getBigDecimal("amount");
    }
    public void setAmount(java.math.BigDecimal item)
    {
        setBigDecimal("amount", item);
    }
    /**
     * Object:收入台账's 收入类型property 
     */
    public String getIncomeType()
    {
        return getString("incomeType");
    }
    public void setIncomeType(String item)
    {
        setString("incomeType", item);
    }
    /**
     * Object: 收入台账 's 业务合同号 property 
     */
    public com.kingdee.eas.custom.businessbills.TenantContractInfo getContractNumber()
    {
        return (com.kingdee.eas.custom.businessbills.TenantContractInfo)get("contractNumber");
    }
    public void setContractNumber(com.kingdee.eas.custom.businessbills.TenantContractInfo item)
    {
        put("contractNumber", item);
    }
    /**
     * Object:收入台账's 所属公司property 
     */
    public String getCompany()
    {
        return getString("company");
    }
    public void setCompany(String item)
    {
        setString("company", item);
    }
    /**
     * Object:收入台账's 部门property 
     */
    public String getDep()
    {
        return getString("dep");
    }
    public void setDep(String item)
    {
        setString("dep", item);
    }
    /**
     * Object:收入台账's 版本号property 
     */
    public java.math.BigDecimal getVersion()
    {
        return getBigDecimal("version");
    }
    public void setVersion(java.math.BigDecimal item)
    {
        setBigDecimal("version", item);
    }
    /**
     * Object:收入台账's 承租人property 
     */
    public String getTenant()
    {
        return getString("tenant");
    }
    public void setTenant(String item)
    {
        setString("tenant", item);
    }
    /**
     * Object:收入台账's 租赁类型property 
     */
    public String getTenantBizType()
    {
        return getString("tenantBizType");
    }
    public void setTenantBizType(String item)
    {
        setString("tenantBizType", item);
    }
    /**
     * Object:收入台账's 行业一级分类property 
     */
    public String getIndustryLevel1()
    {
        return getString("industryLevel1");
    }
    public void setIndustryLevel1(String item)
    {
        setString("industryLevel1", item);
    }
    /**
     * Object:收入台账's 行业二级分类property 
     */
    public String getIndustryLevel2()
    {
        return getString("industryLevel2");
    }
    public void setIndustryLevel2(String item)
    {
        setString("industryLevel2", item);
    }
    /**
     * Object:收入台账's 行业三级分类property 
     */
    public String getIndustryLevel3()
    {
        return getString("industryLevel3");
    }
    public void setIndustryLevel3(String item)
    {
        setString("industryLevel3", item);
    }
    /**
     * Object:收入台账's 起租日property 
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
     * Object:收入台账's 到期日property 
     */
    public java.util.Date getEndDate()
    {
        return getDate("endDate");
    }
    public void setEndDate(java.util.Date item)
    {
        setDate("endDate", item);
    }
    /**
     * Object:收入台账's 封包日property 
     */
    public java.util.Date getPackageDate()
    {
        return getDate("packageDate");
    }
    public void setPackageDate(java.util.Date item)
    {
        setDate("packageDate", item);
    }
    /**
     * Object:收入台账's 发行日property 
     */
    public java.util.Date getIssueDate()
    {
        return getDate("issueDate");
    }
    public void setIssueDate(java.util.Date item)
    {
        setDate("issueDate", item);
    }
    /**
     * Object:收入台账's 出表日property 
     */
    public java.util.Date getOutTableDate()
    {
        return getDate("outTableDate");
    }
    public void setOutTableDate(java.util.Date item)
    {
        setDate("outTableDate", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("E7242DA1");
    }
}