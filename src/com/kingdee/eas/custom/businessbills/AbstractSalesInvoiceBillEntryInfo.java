package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractSalesInvoiceBillEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractSalesInvoiceBillEntryInfo()
    {
        this("id");
    }
    protected AbstractSalesInvoiceBillEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 明细 's null property 
     */
    public com.kingdee.eas.custom.businessbills.SalesInvoiceBillInfo getParent()
    {
        return (com.kingdee.eas.custom.businessbills.SalesInvoiceBillInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.businessbills.SalesInvoiceBillInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:明细's 金额合计property 
     */
    public java.math.BigDecimal getTotalAmount()
    {
        return getBigDecimal("totalAmount");
    }
    public void setTotalAmount(java.math.BigDecimal item)
    {
        setBigDecimal("totalAmount", item);
    }
    /**
     * Object:明细's 税额合计property 
     */
    public java.math.BigDecimal getTotalTaxAmount()
    {
        return getBigDecimal("totalTaxAmount");
    }
    public void setTotalTaxAmount(java.math.BigDecimal item)
    {
        setBigDecimal("totalTaxAmount", item);
    }
    /**
     * Object:明细's 价税合计property 
     */
    public java.math.BigDecimal getTotalAdValorem()
    {
        return getBigDecimal("totalAdValorem");
    }
    public void setTotalAdValorem(java.math.BigDecimal item)
    {
        setBigDecimal("totalAdValorem", item);
    }
    /**
     * Object: 明细 's 款项类型 property 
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
     * Object:明细's 期次property 
     */
    public java.math.BigDecimal getPeriodNumber()
    {
        return getBigDecimal("periodNumber");
    }
    public void setPeriodNumber(java.math.BigDecimal item)
    {
        setBigDecimal("periodNumber", item);
    }
    /**
     * Object:明细's 摘要property 
     */
    public String getDescripiton()
    {
        return getString("descripiton");
    }
    public void setDescripiton(String item)
    {
        setString("descripiton", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("54E7C823");
    }
}