package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractMarginDeductionEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractMarginDeductionEntryInfo()
    {
        this("id");
    }
    protected AbstractMarginDeductionEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 分录 's 单据头 property 
     */
    public com.kingdee.eas.custom.bills.MarginDeductionInfo getParent()
    {
        return (com.kingdee.eas.custom.bills.MarginDeductionInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.bills.MarginDeductionInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:分录's 交易流水号property 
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
     * Object: 分录 's 银行账号 property 
     */
    public com.kingdee.eas.custom.basedata.BankAccountInfo getBankAccount()
    {
        return (com.kingdee.eas.custom.basedata.BankAccountInfo)get("bankAccount");
    }
    public void setBankAccount(com.kingdee.eas.custom.basedata.BankAccountInfo item)
    {
        put("bankAccount", item);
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
     * Object:分录's 租金金额property 
     */
    public java.math.BigDecimal getRentAmount()
    {
        return getBigDecimal("rentAmount");
    }
    public void setRentAmount(java.math.BigDecimal item)
    {
        setBigDecimal("rentAmount", item);
    }
    /**
     * Object:分录's 抵扣金额property 
     */
    public java.math.BigDecimal getCancelAmount()
    {
        return getBigDecimal("cancelAmount");
    }
    public void setCancelAmount(java.math.BigDecimal item)
    {
        setBigDecimal("cancelAmount", item);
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
     * Object: 分录 's 结算方式 property 
     */
    public com.kingdee.eas.custom.basedata.PayFundInfo getPayfun()
    {
        return (com.kingdee.eas.custom.basedata.PayFundInfo)get("payfun");
    }
    public void setPayfun(com.kingdee.eas.custom.basedata.PayFundInfo item)
    {
        put("payfun", item);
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
     * Object:分录's EAS租金IDproperty 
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
     * Object:分录's ele付款IDproperty 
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
     * Object:分录's EAS资金IDproperty 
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
     * Object:分录's ele关联IDproperty 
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
     * Object:分录's 抵扣本金property 
     */
    public java.math.BigDecimal getDkPrincipal()
    {
        return getBigDecimal("dkPrincipal");
    }
    public void setDkPrincipal(java.math.BigDecimal item)
    {
        setBigDecimal("dkPrincipal", item);
    }
    /**
     * Object:分录's 抵扣利息property 
     */
    public java.math.BigDecimal getDkInterest()
    {
        return getBigDecimal("dkInterest");
    }
    public void setDkInterest(java.math.BigDecimal item)
    {
        setBigDecimal("dkInterest", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("04366A82");
    }
}