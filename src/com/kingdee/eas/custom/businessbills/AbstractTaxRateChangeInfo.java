package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractTaxRateChangeInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractTaxRateChangeInfo()
    {
        this("id");
    }
    protected AbstractTaxRateChangeInfo(String pkField)
    {
        super(pkField);
        put("entrys", new com.kingdee.eas.custom.businessbills.TaxRateChangeEntryCollection());
    }
    /**
     * Object: 税率变更 's 分录 property 
     */
    public com.kingdee.eas.custom.businessbills.TaxRateChangeEntryCollection getEntrys()
    {
        return (com.kingdee.eas.custom.businessbills.TaxRateChangeEntryCollection)get("entrys");
    }
    /**
     * Object:税率变更's 生效日期property 
     */
    public java.util.Date getEffectiveDate()
    {
        return getDate("effectiveDate");
    }
    public void setEffectiveDate(java.util.Date item)
    {
        setDate("effectiveDate", item);
    }
    /**
     * Object:税率变更's 合同号property 
     */
    public String getContractNumber()
    {
        return getString("contractNumber");
    }
    public void setContractNumber(String item)
    {
        setString("contractNumber", item);
    }
    /**
     * Object:税率变更's 业务类型property 
     */
    public com.kingdee.eas.custom.businessbills.businessType getBusinessType()
    {
        return com.kingdee.eas.custom.businessbills.businessType.getEnum(getString("businessType"));
    }
    public void setBusinessType(com.kingdee.eas.custom.businessbills.businessType item)
    {
		if (item != null) {
        setString("businessType", item.getValue());
		}
    }
    /**
     * Object:税率变更's 起租日期property 
     */
    public java.util.Date getHireDate()
    {
        return getDate("hireDate");
    }
    public void setHireDate(java.util.Date item)
    {
        setDate("hireDate", item);
    }
    /**
     * Object:税率变更's 内部收益率property 
     */
    public java.math.BigDecimal getInternalRate()
    {
        return getBigDecimal("internalRate");
    }
    public void setInternalRate(java.math.BigDecimal item)
    {
        setBigDecimal("internalRate", item);
    }
    /**
     * Object:税率变更's 预制凭证号property 
     */
    public String getPreVoucherNum()
    {
        return getString("preVoucherNum");
    }
    public void setPreVoucherNum(String item)
    {
        setString("preVoucherNum", item);
    }
    /**
     * Object:税率变更's 正式凭证号property 
     */
    public String getOffVoucherNum()
    {
        return getString("offVoucherNum");
    }
    public void setOffVoucherNum(String item)
    {
        setString("offVoucherNum", item);
    }
    /**
     * Object:税率变更's 制单日期property 
     */
    public java.util.Date getCreateDate()
    {
        return getDate("createDate");
    }
    public void setCreateDate(java.util.Date item)
    {
        setDate("createDate", item);
    }
    /**
     * Object:税率变更's 调整前总税金property 
     */
    public java.math.BigDecimal getBeforeTaxTotalAmt()
    {
        return getBigDecimal("beforeTaxTotalAmt");
    }
    public void setBeforeTaxTotalAmt(java.math.BigDecimal item)
    {
        setBigDecimal("beforeTaxTotalAmt", item);
    }
    /**
     * Object:税率变更's 调整后总税金property 
     */
    public java.math.BigDecimal getAfterTaxTotalAmt()
    {
        return getBigDecimal("afterTaxTotalAmt");
    }
    public void setAfterTaxTotalAmt(java.math.BigDecimal item)
    {
        setBigDecimal("afterTaxTotalAmt", item);
    }
    /**
     * Object:税率变更's 租金总额property 
     */
    public java.math.BigDecimal getRentTotalAmt()
    {
        return getBigDecimal("rentTotalAmt");
    }
    public void setRentTotalAmt(java.math.BigDecimal item)
    {
        setBigDecimal("rentTotalAmt", item);
    }
    /**
     * Object:税率变更's 税金差异property 
     */
    public java.math.BigDecimal getTotalTaxDifferences()
    {
        return getBigDecimal("totalTaxDifferences");
    }
    public void setTotalTaxDifferences(java.math.BigDecimal item)
    {
        setBigDecimal("totalTaxDifferences", item);
    }
    /**
     * Object: 税率变更 's 客户名称 property 
     */
    public com.kingdee.eas.basedata.master.cssp.CustomerInfo getCustomer()
    {
        return (com.kingdee.eas.basedata.master.cssp.CustomerInfo)get("customer");
    }
    public void setCustomer(com.kingdee.eas.basedata.master.cssp.CustomerInfo item)
    {
        put("customer", item);
    }
    /**
     * Object: 税率变更 's 公司名称 property 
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
     * Object: 税率变更 's 生效期间 property 
     */
    public com.kingdee.eas.basedata.assistant.PeriodInfo getEffectPeriod()
    {
        return (com.kingdee.eas.basedata.assistant.PeriodInfo)get("effectPeriod");
    }
    public void setEffectPeriod(com.kingdee.eas.basedata.assistant.PeriodInfo item)
    {
        put("effectPeriod", item);
    }
    /**
     * Object: 税率变更 's 合同号 property 
     */
    public com.kingdee.eas.custom.businessbills.TenantContractInfo getContractNo()
    {
        return (com.kingdee.eas.custom.businessbills.TenantContractInfo)get("contractNo");
    }
    public void setContractNo(com.kingdee.eas.custom.businessbills.TenantContractInfo item)
    {
        put("contractNo", item);
    }
    /**
     * Object:税率变更's 来源系统property 
     */
    public String getSourceSys()
    {
        return getString("sourceSys");
    }
    public void setSourceSys(String item)
    {
        setString("sourceSys", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("C6EDC2B4");
    }
}