package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractPayComfirmEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractPayComfirmEntryInfo()
    {
        this("id");
    }
    protected AbstractPayComfirmEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 分录 's 单据头 property 
     */
    public com.kingdee.eas.custom.bills.PayComfirmInfo getParent()
    {
        return (com.kingdee.eas.custom.bills.PayComfirmInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.bills.PayComfirmInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:分录's 付款记录IDproperty 
     */
    public String getPayId()
    {
        return getString("payId");
    }
    public void setPayId(String item)
    {
        setString("payId", item);
    }
    /**
     * Object:分录's 付款计划IDproperty 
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
     * Object:分录's 关联付款记录IDproperty 
     */
    public String getRelativePayId()
    {
        return getString("relativePayId");
    }
    public void setRelativePayId(String item)
    {
        setString("relativePayId", item);
    }
    /**
     * Object:分录's 付款日期property 
     */
    public java.util.Date getRevDate()
    {
        return getDate("revDate");
    }
    public void setRevDate(java.util.Date item)
    {
        setDate("revDate", item);
    }
    /**
     * Object:分录's 业务合同号property 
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
     * Object: 分录 's 费用类型 property 
     */
    public com.kingdee.eas.custom.basedata.CostTypeInfo getFeeType()
    {
        return (com.kingdee.eas.custom.basedata.CostTypeInfo)get("feeType");
    }
    public void setFeeType(com.kingdee.eas.custom.basedata.CostTypeInfo item)
    {
        put("feeType", item);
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
     * Object:分录's 本方银行property 
     */
    public String getRevBank()
    {
        return getString("revBank");
    }
    public void setRevBank(String item)
    {
        setString("revBank", item);
    }
    /**
     * Object:分录's 本方账户property 
     */
    public String getRevAccount()
    {
        return getString("revAccount");
    }
    public void setRevAccount(String item)
    {
        setString("revAccount", item);
    }
    /**
     * Object:分录's 本方账号property 
     */
    public String getRevAccountNumber()
    {
        return getString("revAccountNumber");
    }
    public void setRevAccountNumber(String item)
    {
        setString("revAccountNumber", item);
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
     * Object:分录's 银行账号property 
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
     * Object: 分录 's 银行账号 property 
     */
    public com.kingdee.eas.custom.basedata.BankAccountInfo getBankAccountName()
    {
        return (com.kingdee.eas.custom.basedata.BankAccountInfo)get("bankAccountName");
    }
    public void setBankAccountName(com.kingdee.eas.custom.basedata.BankAccountInfo item)
    {
        put("bankAccountName", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("DF6C92B4");
    }
}