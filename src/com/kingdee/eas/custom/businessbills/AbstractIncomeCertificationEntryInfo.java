package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractIncomeCertificationEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractIncomeCertificationEntryInfo()
    {
        this("id");
    }
    protected AbstractIncomeCertificationEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 发票明细 's null property 
     */
    public com.kingdee.eas.custom.businessbills.IncomeCertificationInfo getParent()
    {
        return (com.kingdee.eas.custom.businessbills.IncomeCertificationInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.businessbills.IncomeCertificationInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:发票明细's 金额property 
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
     * Object:发票明细's 税额property 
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
     * Object:发票明细's 价税合计property 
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
     * Object: 发票明细 's 款项类型 property 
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
     * Object:发票明细's 期次property 
     */
    public String getPeriodNumber()
    {
        return getString("periodNumber");
    }
    public void setPeriodNumber(String item)
    {
        setString("periodNumber", item);
    }
    /**
     * Object:发票明细's 备注property 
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
        return new BOSObjectType("39DBEBC8");
    }
}