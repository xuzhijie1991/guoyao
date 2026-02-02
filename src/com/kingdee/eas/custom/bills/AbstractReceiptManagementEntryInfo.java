package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractReceiptManagementEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractReceiptManagementEntryInfo()
    {
        this("id");
    }
    protected AbstractReceiptManagementEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 分录 's 单据头 property 
     */
    public com.kingdee.eas.custom.bills.ReceiptManagementInfo getParent()
    {
        return (com.kingdee.eas.custom.bills.ReceiptManagementInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.bills.ReceiptManagementInfo item)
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
     * Object:分录's 收款金额property 
     */
    public java.math.BigDecimal getReceiptAmount()
    {
        return getBigDecimal("receiptAmount");
    }
    public void setReceiptAmount(java.math.BigDecimal item)
    {
        setBigDecimal("receiptAmount", item);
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
     * Object:分录's 期次property 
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
     * Object:分录's 认领金额property 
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
     * Object:分录's 网银未认领金额property 
     */
    public java.math.BigDecimal getENoClaimAmount()
    {
        return getBigDecimal("eNoClaimAmount");
    }
    public void setENoClaimAmount(java.math.BigDecimal item)
    {
        setBigDecimal("eNoClaimAmount", item);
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
    /**
     * Object:分录's 实收罚息property 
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
     * Object:分录's 资金计划IDproperty 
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
     * Object:分录's 租金计划IDproperty 
     */
    public String getRentPlanId()
    {
        return getString("rentPlanId");
    }
    public void setRentPlanId(String item)
    {
        setString("rentPlanId", item);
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
     * Object:分录's EAS租金计划IDproperty 
     */
    public String getRentAppId()
    {
        return getString("rentAppId");
    }
    public void setRentAppId(String item)
    {
        setString("rentAppId", item);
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
     * Object:分录's 关联预收IDproperty 
     */
    public String getPreId()
    {
        return getString("preId");
    }
    public void setPreId(String item)
    {
        setString("preId", item);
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
     * Object: 分录 's 供应商 property 
     */
    public com.kingdee.eas.basedata.master.cssp.SupplierInfo getSupplier()
    {
        return (com.kingdee.eas.basedata.master.cssp.SupplierInfo)get("supplier");
    }
    public void setSupplier(com.kingdee.eas.basedata.master.cssp.SupplierInfo item)
    {
        put("supplier", item);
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
     * Object:分录's 未收金额property 
     */
    public java.math.BigDecimal getNotCancelAmount()
    {
        return getBigDecimal("notCancelAmount");
    }
    public void setNotCancelAmount(java.math.BigDecimal item)
    {
        setBigDecimal("notCancelAmount", item);
    }
    /**
     * Object:分录's 预收单idproperty 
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
     * Object:分录's 无需生成凭证（来自坐扣、抵扣）property 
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
     * Object:分录's 合同业务状态property 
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
        return new BOSObjectType("0B4DA4FE");
    }
}