package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractTenantContractAssEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractTenantContractAssEntryInfo()
    {
        this("id");
    }
    protected AbstractTenantContractAssEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 收付情况分录 's null property 
     */
    public com.kingdee.eas.custom.businessbills.TenantContractInfo getParent()
    {
        return (com.kingdee.eas.custom.businessbills.TenantContractInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.businessbills.TenantContractInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:收付情况分录's 收付方向property 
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
     * Object: 收付情况分录 's 收付对象 property 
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
     * Object:收付情况分录's 计划日期property 
     */
    public java.util.Date getPlanDate()
    {
        return getDate("planDate");
    }
    public void setPlanDate(java.util.Date item)
    {
        setDate("planDate", item);
    }
    /**
     * Object:收付情况分录's 含税金额property 
     */
    public java.math.BigDecimal getTaxAmount()
    {
        return getBigDecimal("taxAmount");
    }
    public void setTaxAmount(java.math.BigDecimal item)
    {
        setBigDecimal("taxAmount", item);
    }
    /**
     * Object:收付情况分录's 实际日期property 
     */
    public java.util.Date getActualDate()
    {
        return getDate("actualDate");
    }
    public void setActualDate(java.util.Date item)
    {
        setDate("actualDate", item);
    }
    /**
     * Object:收付情况分录's 实际收付金额property 
     */
    public java.math.BigDecimal getActualAmount()
    {
        return getBigDecimal("actualAmount");
    }
    public void setActualAmount(java.math.BigDecimal item)
    {
        setBigDecimal("actualAmount", item);
    }
    /**
     * Object:收付情况分录's 收付款账户property 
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
     * Object:收付情况分录's eleasingIdproperty 
     */
    public String getEleasingId()
    {
        return getString("eleasingId");
    }
    public void setEleasingId(String item)
    {
        setString("eleasingId", item);
    }
    /**
     * Object:收付情况分录's 核销金额property 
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
     * Object:收付情况分录's 未核销金额property 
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
     * Object:收付情况分录's 网银编码property 
     */
    public String getEbankNumber()
    {
        return getString("ebankNumber");
    }
    public void setEbankNumber(String item)
    {
        setString("ebankNumber", item);
    }
    /**
     * Object:收付情况分录's 银行日期property 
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
     * Object:收付情况分录's 发票信息property 
     */
    public String getTaxInfo()
    {
        return getString("taxInfo");
    }
    public void setTaxInfo(String item)
    {
        setString("taxInfo", item);
    }
    /**
     * Object: 收付情况分录 's 费用类型 property 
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
     * Object: 收付情况分录 's 税率% property 
     */
    public com.kingdee.eas.custom.bills.TaxRateInfo getTaxRate()
    {
        return (com.kingdee.eas.custom.bills.TaxRateInfo)get("taxRate");
    }
    public void setTaxRate(com.kingdee.eas.custom.bills.TaxRateInfo item)
    {
        put("taxRate", item);
    }
    /**
     * Object:收付情况分录's 父数据IDproperty 
     */
    public String getSuperId()
    {
        return getString("superId");
    }
    public void setSuperId(String item)
    {
        setString("superId", item);
    }
    /**
     * Object:收付情况分录's 税率%property 
     */
    public java.math.BigDecimal getTaxRateStr()
    {
        return getBigDecimal("taxRateStr");
    }
    public void setTaxRateStr(java.math.BigDecimal item)
    {
        setBigDecimal("taxRateStr", item);
    }
    /**
     * Object:收付情况分录's 期初/期末property 
     */
    public com.kingdee.eas.custom.businessbills.beforeOrAfterEnum getBeginEnd()
    {
        return com.kingdee.eas.custom.businessbills.beforeOrAfterEnum.getEnum(getString("beginEnd"));
    }
    public void setBeginEnd(com.kingdee.eas.custom.businessbills.beforeOrAfterEnum item)
    {
		if (item != null) {
        setString("beginEnd", item.getValue());
		}
    }
    /**
     * Object:收付情况分录's 保证金抵扣property 
     */
    public java.math.BigDecimal getMarginAmount()
    {
        return getBigDecimal("marginAmount");
    }
    public void setMarginAmount(java.math.BigDecimal item)
    {
        setBigDecimal("marginAmount", item);
    }
    /**
     * Object:收付情况分录's 座扣金额property 
     */
    public java.math.BigDecimal getPutPayAmount()
    {
        return getBigDecimal("putPayAmount");
    }
    public void setPutPayAmount(java.math.BigDecimal item)
    {
        setBigDecimal("putPayAmount", item);
    }
    /**
     * Object:收付情况分录's 是否预收property 
     */
    public boolean isIsPre()
    {
        return getBoolean("isPre");
    }
    public void setIsPre(boolean item)
    {
        setBoolean("isPre", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("9C78EE94");
    }
}