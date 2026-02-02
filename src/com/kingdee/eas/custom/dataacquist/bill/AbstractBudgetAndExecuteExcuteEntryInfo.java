package com.kingdee.eas.custom.dataacquist.bill;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractBudgetAndExecuteExcuteEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractBudgetAndExecuteExcuteEntryInfo()
    {
        this("id");
    }
    protected AbstractBudgetAndExecuteExcuteEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 执行情况 's null property 
     */
    public com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteInfo getParent()
    {
        return (com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:执行情况's 填报期间property 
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
     * Object:执行情况's 是否决算property 
     */
    public boolean isFinalAccount()
    {
        return getBoolean("finalAccount");
    }
    public void setFinalAccount(boolean item)
    {
        setBoolean("finalAccount", item);
    }
    /**
     * Object:执行情况's 决算日期property 
     */
    public java.util.Date getFinalAccountDate()
    {
        return getDate("finalAccountDate");
    }
    public void setFinalAccountDate(java.util.Date item)
    {
        setDate("finalAccountDate", item);
    }
    /**
     * Object:执行情况's 决算金额property 
     */
    public java.math.BigDecimal getFinalAccountAmt()
    {
        return getBigDecimal("finalAccountAmt");
    }
    public void setFinalAccountAmt(java.math.BigDecimal item)
    {
        setBigDecimal("finalAccountAmt", item);
    }
    /**
     * Object:执行情况's 合同累计签约金额property 
     */
    public java.math.BigDecimal getCtAmt()
    {
        return getBigDecimal("ctAmt");
    }
    public void setCtAmt(java.math.BigDecimal item)
    {
        setBigDecimal("ctAmt", item);
    }
    /**
     * Object:执行情况's 项目累计支付金额property 
     */
    public java.math.BigDecimal getPayAmt()
    {
        return getBigDecimal("payAmt");
    }
    public void setPayAmt(java.math.BigDecimal item)
    {
        setBigDecimal("payAmt", item);
    }
    /**
     * Object: 执行情况 's 期间 property 
     */
    public com.kingdee.eas.basedata.assistant.PeriodInfo getPeriodInfo()
    {
        return (com.kingdee.eas.basedata.assistant.PeriodInfo)get("periodInfo");
    }
    public void setPeriodInfo(com.kingdee.eas.basedata.assistant.PeriodInfo item)
    {
        put("periodInfo", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("930E14B1");
    }
}