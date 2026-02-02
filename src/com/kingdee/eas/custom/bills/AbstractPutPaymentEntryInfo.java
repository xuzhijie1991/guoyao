package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractPutPaymentEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractPutPaymentEntryInfo()
    {
        this("id");
    }
    protected AbstractPutPaymentEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 分录 's 单据头 property 
     */
    public com.kingdee.eas.custom.bills.PutPaymentInfo getParent()
    {
        return (com.kingdee.eas.custom.bills.PutPaymentInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.bills.PutPaymentInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:分录's 网银流水号property 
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
     * Object: 分录 's 结算方式 property 
     */
    public com.kingdee.eas.custom.basedata.PayFundInfo getPayType()
    {
        return (com.kingdee.eas.custom.basedata.PayFundInfo)get("payType");
    }
    public void setPayType(com.kingdee.eas.custom.basedata.PayFundInfo item)
    {
        put("payType", item);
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
     * Object:分录's ele资金计划IDproperty 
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
     * Object:分录's 收/付property 
     */
    public com.kingdee.eas.custom.businessbills.RevDirectionEnum getPayWay()
    {
        return com.kingdee.eas.custom.businessbills.RevDirectionEnum.getEnum(getString("payWay"));
    }
    public void setPayWay(com.kingdee.eas.custom.businessbills.RevDirectionEnum item)
    {
		if (item != null) {
        setString("payWay", item.getValue());
		}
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
     * Object: 分录 's 对照款项 property 
     */
    public com.kingdee.eas.custom.basedata.CostTypeInfo getMappCostType()
    {
        return (com.kingdee.eas.custom.basedata.CostTypeInfo)get("mappCostType");
    }
    public void setMappCostType(com.kingdee.eas.custom.basedata.CostTypeInfo item)
    {
        put("mappCostType", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("35D97434");
    }
}