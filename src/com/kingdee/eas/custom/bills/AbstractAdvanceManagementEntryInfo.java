package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractAdvanceManagementEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractAdvanceManagementEntryInfo()
    {
        this("id");
    }
    protected AbstractAdvanceManagementEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 分录 's 单据头 property 
     */
    public com.kingdee.eas.custom.bills.AdvanceManagementInfo getParent()
    {
        return (com.kingdee.eas.custom.bills.AdvanceManagementInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.bills.AdvanceManagementInfo item)
    {
        put("parent", item);
    }
    /**
     * Object: 分录 's 科目 property 
     */
    public com.kingdee.eas.basedata.master.account.AccountViewInfo getAccountView()
    {
        return (com.kingdee.eas.basedata.master.account.AccountViewInfo)get("accountView");
    }
    public void setAccountView(com.kingdee.eas.basedata.master.account.AccountViewInfo item)
    {
        put("accountView", item);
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
     * Object:分录's 金额property 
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
     * Object:分录's 业务编号property 
     */
    public String getAdvanceBizNumber()
    {
        return getString("advanceBizNumber");
    }
    public void setAdvanceBizNumber(String item)
    {
        setString("advanceBizNumber", item);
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
     * Object:分录's 金额property 
     */
    public java.math.BigDecimal getAdvanceAmount()
    {
        return getBigDecimal("advanceAmount");
    }
    public void setAdvanceAmount(java.math.BigDecimal item)
    {
        setBigDecimal("advanceAmount", item);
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
    public java.math.BigDecimal getCashAmount()
    {
        return getBigDecimal("cashAmount");
    }
    public void setCashAmount(java.math.BigDecimal item)
    {
        setBigDecimal("cashAmount", item);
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
     * Object:分录's 供应商名称property 
     */
    public String getSupplierName()
    {
        return getString("supplierName");
    }
    public void setSupplierName(String item)
    {
        setString("supplierName", item);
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
     * Object:分录's 备注property 
     */
    public String getRemark()
    {
        return getString("remark");
    }
    public void setRemark(String item)
    {
        setString("remark", item);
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
     * Object:分录's 无需生成凭证（来自收款预收）property 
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
     * Object:分录's 业务日期property 
     */
    public java.util.Date getBizDate()
    {
        return getDate("bizDate");
    }
    public void setBizDate(java.util.Date item)
    {
        setDate("bizDate", item);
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
     * Object:分录's 是否核销property 
     */
    public boolean isIsBalance()
    {
        return getBoolean("isBalance");
    }
    public void setIsBalance(boolean item)
    {
        setBoolean("isBalance", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("90D9D174");
    }
}