package com.kingdee.eas.custom.gl.cf;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractPaymentCAPEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractPaymentCAPEntryInfo()
    {
        this("id");
    }
    protected AbstractPaymentCAPEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 第1个表体 's null property 
     */
    public com.kingdee.eas.custom.gl.cf.PaymentCAPInfo getParent()
    {
        return (com.kingdee.eas.custom.gl.cf.PaymentCAPInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.gl.cf.PaymentCAPInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:第1个表体's 付款编号property 
     */
    public String getPayNo()
    {
        return getString("payNo");
    }
    public void setPayNo(String item)
    {
        setString("payNo", item);
    }
    /**
     * Object:第1个表体's 费用类型property 
     */
    public String getExpenseType()
    {
        return getString("expenseType");
    }
    public void setExpenseType(String item)
    {
        setString("expenseType", item);
    }
    /**
     * Object:第1个表体's 支付对象property 
     */
    public String getPayObj()
    {
        return getString("payObj");
    }
    public void setPayObj(String item)
    {
        setString("payObj", item);
    }
    /**
     * Object:第1个表体's 支付日期property 
     */
    public java.util.Date getPayDate()
    {
        return getDate("payDate");
    }
    public void setPayDate(java.util.Date item)
    {
        setDate("payDate", item);
    }
    /**
     * Object:第1个表体's 付款金额property 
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
     * Object:第1个表体's 结算方式property 
     */
    public String getSettlement()
    {
        return getString("settlement");
    }
    public void setSettlement(String item)
    {
        setString("settlement", item);
    }
    /**
     * Object: 第1个表体 's 本方银行 property 
     */
    public com.kingdee.eas.basedata.assistant.BankInfo getBankOur()
    {
        return (com.kingdee.eas.basedata.assistant.BankInfo)get("bankOur");
    }
    public void setBankOur(com.kingdee.eas.basedata.assistant.BankInfo item)
    {
        put("bankOur", item);
    }
    /**
     * Object: 第1个表体 's 本方账户 property 
     */
    public com.kingdee.eas.basedata.assistant.AccountBankInfo getAccountOur()
    {
        return (com.kingdee.eas.basedata.assistant.AccountBankInfo)get("accountOur");
    }
    public void setAccountOur(com.kingdee.eas.basedata.assistant.AccountBankInfo item)
    {
        put("accountOur", item);
    }
    /**
     * Object:第1个表体's 本方账号property 
     */
    public String getAccountNumOur()
    {
        return getString("accountNumOur");
    }
    public void setAccountNumOur(String item)
    {
        setString("accountNumOur", item);
    }
    /**
     * Object: 第1个表体 's 对方银行 property 
     */
    public com.kingdee.eas.basedata.assistant.BankInfo getBankOpposite()
    {
        return (com.kingdee.eas.basedata.assistant.BankInfo)get("bankOpposite");
    }
    public void setBankOpposite(com.kingdee.eas.basedata.assistant.BankInfo item)
    {
        put("bankOpposite", item);
    }
    /**
     * Object: 第1个表体 's 对方账户 property 
     */
    public com.kingdee.eas.basedata.assistant.AccountBankInfo getAccountOpposite()
    {
        return (com.kingdee.eas.basedata.assistant.AccountBankInfo)get("accountOpposite");
    }
    public void setAccountOpposite(com.kingdee.eas.basedata.assistant.AccountBankInfo item)
    {
        put("accountOpposite", item);
    }
    /**
     * Object:第1个表体's 对方账号property 
     */
    public String getAccountNumOpposite()
    {
        return getString("accountNumOpposite");
    }
    public void setAccountNumOpposite(String item)
    {
        setString("accountNumOpposite", item);
    }
    /**
     * Object:第1个表体's 源分录IDproperty 
     */
    public String getEntryID()
    {
        return getString("entryID");
    }
    public void setEntryID(String item)
    {
        setString("entryID", item);
    }
    /**
     * Object:第1个表体's 本方银行property 
     */
    public String getBankOurTxt()
    {
        return getString("bankOurTxt");
    }
    public void setBankOurTxt(String item)
    {
        setString("bankOurTxt", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("D72ABA1F");
    }
}