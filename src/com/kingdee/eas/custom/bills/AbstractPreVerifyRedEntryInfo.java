package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractPreVerifyRedEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractPreVerifyRedEntryInfo()
    {
        this("id");
    }
    protected AbstractPreVerifyRedEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 分录 's 单据头 property 
     */
    public com.kingdee.eas.custom.bills.PreVerifyRedInfo getParent()
    {
        return (com.kingdee.eas.custom.bills.PreVerifyRedInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.bills.PreVerifyRedInfo item)
    {
        put("parent", item);
    }
    /**
     * Object: 分录 's 款项类型 property 
     */
    public com.kingdee.eas.custom.basedata.CostTypeInfo getCostTyoe()
    {
        return (com.kingdee.eas.custom.basedata.CostTypeInfo)get("costTyoe");
    }
    public void setCostTyoe(com.kingdee.eas.custom.basedata.CostTypeInfo item)
    {
        put("costTyoe", item);
    }
    /**
     * Object: 分录 's 结算方式 property 
     */
    public com.kingdee.eas.custom.basedata.PayFundInfo getPayFund()
    {
        return (com.kingdee.eas.custom.basedata.PayFundInfo)get("payFund");
    }
    public void setPayFund(com.kingdee.eas.custom.basedata.PayFundInfo item)
    {
        put("payFund", item);
    }
    /**
     * Object: 分录 's 业务合同编号 property 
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
     * Object:分录's 期数property 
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
     * Object:分录's 核销金额property 
     */
    public java.math.BigDecimal getClaimAmount()
    {
        return getBigDecimal("claimAmount");
    }
    public void setClaimAmount(java.math.BigDecimal item)
    {
        setBigDecimal("claimAmount", item);
    }
    /**
     * Object:分录's 不含税金额property 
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
     * Object:分录's 税金property 
     */
    public java.math.BigDecimal getTax()
    {
        return getBigDecimal("Tax");
    }
    public void setTax(java.math.BigDecimal item)
    {
        setBigDecimal("Tax", item);
    }
    /**
     * Object: 分录 's 供应商 property 
     */
    public com.kingdee.eas.basedata.master.cssp.SupplierInfo getRevObject()
    {
        return (com.kingdee.eas.basedata.master.cssp.SupplierInfo)get("revObject");
    }
    public void setRevObject(com.kingdee.eas.basedata.master.cssp.SupplierInfo item)
    {
        put("revObject", item);
    }
    /**
     * Object: 分录 's 公司 property 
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
     * Object:分录's 计划IDproperty 
     */
    public String getPlanId()
    {
        return getString("planId");
    }
    public void setPlanId(String item)
    {
        setString("planId", item);
    }
    /**
     * Object:分录's 收付款记录IDproperty 
     */
    public String getRevId()
    {
        return getString("revId");
    }
    public void setRevId(String item)
    {
        setString("revId", item);
    }
    /**
     * Object:分录's 是否封包property 
     */
    public boolean isIsPackage()
    {
        return getBoolean("isPackage");
    }
    public void setIsPackage(boolean item)
    {
        setBoolean("isPackage", item);
    }
    /**
     * Object:分录's 是否出表property 
     */
    public boolean isIsExport()
    {
        return getBoolean("isExport");
    }
    public void setIsExport(boolean item)
    {
        setBoolean("isExport", item);
    }
    /**
     * Object:分录's 是否起租property 
     */
    public boolean isIsStart()
    {
        return getBoolean("isStart");
    }
    public void setIsStart(boolean item)
    {
        setBoolean("isStart", item);
    }
    /**
     * Object:分录's 接收日期property 
     */
    public java.util.Date getReceDate()
    {
        return getDate("receDate");
    }
    public void setReceDate(java.util.Date item)
    {
        setDate("receDate", item);
    }
    /**
     * Object:分录's 实收本金property 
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
     * Object:分录's 实收利息property 
     */
    public java.math.BigDecimal getRevInterest()
    {
        return getBigDecimal("revInterest");
    }
    public void setRevInterest(java.math.BigDecimal item)
    {
        setBigDecimal("revInterest", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("C8FDF2B6");
    }
}