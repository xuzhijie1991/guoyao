package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractRevVerifyRedInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractRevVerifyRedInfo()
    {
        this("id");
    }
    protected AbstractRevVerifyRedInfo(String pkField)
    {
        super(pkField);
        put("entrys", new com.kingdee.eas.custom.bills.RevVerifyRedEntryCollection());
    }
    /**
     * Object: 收款核销红冲 's 分录 property 
     */
    public com.kingdee.eas.custom.bills.RevVerifyRedEntryCollection getEntrys()
    {
        return (com.kingdee.eas.custom.bills.RevVerifyRedEntryCollection)get("entrys");
    }
    /**
     * Object:收款核销红冲's 是否生成凭证property 
     */
    public boolean isFivouchered()
    {
        return getBoolean("Fivouchered");
    }
    public void setFivouchered(boolean item)
    {
        setBoolean("Fivouchered", item);
    }
    /**
     * Object:收款核销红冲's 网银编码property 
     */
    public String getENumber()
    {
        return getString("eNumber");
    }
    public void setENumber(String item)
    {
        setString("eNumber", item);
    }
    /**
     * Object:收款核销红冲's 银行日期property 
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
     * Object: 收款核销红冲 's 银行账户 property 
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
     * Object:收款核销红冲's 业务场景property 
     */
    public com.kingdee.eas.custom.businessbills.BusinessScenariosEnum getBusinessScenarios()
    {
        return com.kingdee.eas.custom.businessbills.BusinessScenariosEnum.getEnum(getString("businessScenarios"));
    }
    public void setBusinessScenarios(com.kingdee.eas.custom.businessbills.BusinessScenariosEnum item)
    {
		if (item != null) {
        setString("businessScenarios", item.getValue());
		}
    }
    /**
     * Object:收款核销红冲's 收款金额property 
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
     * Object:收款核销红冲's 网银认领合计金额property 
     */
    public java.math.BigDecimal getSumClaimAmount()
    {
        return getBigDecimal("sumClaimAmount");
    }
    public void setSumClaimAmount(java.math.BigDecimal item)
    {
        setBigDecimal("sumClaimAmount", item);
    }
    /**
     * Object:收款核销红冲's 不含税金额合计property 
     */
    public java.math.BigDecimal getSumNoTaxAmount()
    {
        return getBigDecimal("sumNoTaxAmount");
    }
    public void setSumNoTaxAmount(java.math.BigDecimal item)
    {
        setBigDecimal("sumNoTaxAmount", item);
    }
    /**
     * Object:收款核销红冲's 税金合计property 
     */
    public java.math.BigDecimal getSumTax()
    {
        return getBigDecimal("sumTax");
    }
    public void setSumTax(java.math.BigDecimal item)
    {
        setBigDecimal("sumTax", item);
    }
    /**
     * Object:收款核销红冲's 是否红冲property 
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
     * Object:收款核销红冲's 日志IDproperty 
     */
    public String getLogId()
    {
        return getString("logId");
    }
    public void setLogId(String item)
    {
        setString("logId", item);
    }
    /**
     * Object:收款核销红冲's 凭证信息property 
     */
    public String getErrorMsg4Voucher()
    {
        return getString("errorMsg4Voucher");
    }
    public void setErrorMsg4Voucher(String item)
    {
        setString("errorMsg4Voucher", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("027AF11C");
    }
}