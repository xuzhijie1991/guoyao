package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractPaymentManagementEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractPaymentManagementEntryInfo()
    {
        this("id");
    }
    protected AbstractPaymentManagementEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 分录 's 单据头 property 
     */
    public com.kingdee.eas.custom.bills.PaymentManagementInfo getParent()
    {
        return (com.kingdee.eas.custom.bills.PaymentManagementInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.bills.PaymentManagementInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:分录's 网银编码property 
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
     * Object:分录's 银行日期property 
     */
    public java.util.Date getBankDate()
    {
        return getDate("bankDate");
    }
    public void setBankDate(java.util.Date item)
    {
        setDate("bankDate", item);
    }
    /**
     * Object:分录's 收付金额property 
     */
    public java.math.BigDecimal getPayAmount()
    {
        return getBigDecimal("payAmount");
    }
    public void setPayAmount(java.math.BigDecimal item)
    {
        setBigDecimal("payAmount", item);
    }
    /**
     * Object:分录's 银行账户property 
     */
    public String getBankAccount()
    {
        return getString("bankAccount");
    }
    public void setBankAccount(String item)
    {
        setString("bankAccount", item);
    }
    /**
     * Object:分录's 收款网银编码property 
     */
    public String getRecEbankNumber()
    {
        return getString("recEbankNumber");
    }
    public void setRecEbankNumber(String item)
    {
        setString("recEbankNumber", item);
    }
    /**
     * Object: 分录 's 业务编号 property 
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
     * Object: 分录 's 款项类型 property 
     */
    public com.kingdee.eas.custom.basedata.CostTypeInfo getCostType()
    {
        return (com.kingdee.eas.custom.basedata.CostTypeInfo)get("costType");
    }
    public void setCostType(com.kingdee.eas.custom.basedata.CostTypeInfo item)
    {
        put("costType", item);
    }
    /**
     * Object:分录's 收款记录IDproperty 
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
     * Object:分录's 是否红冲property 
     */
    public boolean isIsRed()
    {
        return getBoolean("isRed");
    }
    public void setIsRed(boolean item)
    {
        setBoolean("isRed", item);
    }
    /**
     * Object:分录's 关联的收付款记录IDproperty 
     */
    public String getRelativeRevId()
    {
        return getString("relativeRevId");
    }
    public void setRelativeRevId(String item)
    {
        setString("relativeRevId", item);
    }
    /**
     * Object: 分录 's 收付对象 property 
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
     * Object:分录's 来源系统property 
     */
    public String getSourceSys()
    {
        return getString("sourceSys");
    }
    public void setSourceSys(String item)
    {
        setString("sourceSys", item);
    }
    /**
     * Object:分录's 核销期间property 
     */
    public String getVerPeriod()
    {
        return getString("verPeriod");
    }
    public void setVerPeriod(String item)
    {
        setString("verPeriod", item);
    }
    /**
     * Object:分录's 关账期间property 
     */
    public String getCloPeriod()
    {
        return getString("cloPeriod");
    }
    public void setCloPeriod(String item)
    {
        setString("cloPeriod", item);
    }
    /**
     * Object:分录's EAS资金计划IDproperty 
     */
    public String getAppId()
    {
        return getString("appId");
    }
    public void setAppId(String item)
    {
        setString("appId", item);
    }
    /**
     * Object: 分录 's 付款类型 property 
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
     * Object: 分录 's 银行账户 property 
     */
    public com.kingdee.eas.custom.basedata.BankAccountInfo getBankAccountName()
    {
        return (com.kingdee.eas.custom.basedata.BankAccountInfo)get("bankAccountName");
    }
    public void setBankAccountName(com.kingdee.eas.custom.basedata.BankAccountInfo item)
    {
        put("bankAccountName", item);
    }
    /**
     * Object:分录's 预收单IDproperty 
     */
    public String getAdvId()
    {
        return getString("advId");
    }
    public void setAdvId(String item)
    {
        setString("advId", item);
    }
    /**
     * Object:分录's 出表日property 
     */
    public java.util.Date getExportDate()
    {
        return getDate("exportDate");
    }
    public void setExportDate(java.util.Date item)
    {
        setDate("exportDate", item);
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
     * Object:分录's 已核销property 
     */
    public boolean isIsVerification()
    {
        return getBoolean("isVerification");
    }
    public void setIsVerification(boolean item)
    {
        setBoolean("isVerification", item);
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
     * Object:分录's 无需生成凭证（抵扣、座扣）property 
     */
    public boolean isNoToVoucher()
    {
        return getBoolean("noToVoucher");
    }
    public void setNoToVoucher(boolean item)
    {
        setBoolean("noToVoucher", item);
    }
    /**
     * Object:分录's 业务合同状态property 
     */
    public com.kingdee.eas.custom.businessbills.tenantStatus getStatus()
    {
        return com.kingdee.eas.custom.businessbills.tenantStatus.getEnum(getString("status"));
    }
    public void setStatus(com.kingdee.eas.custom.businessbills.tenantStatus item)
    {
		if (item != null) {
        setString("status", item.getValue());
		}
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
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("6D7E8F70");
    }
}