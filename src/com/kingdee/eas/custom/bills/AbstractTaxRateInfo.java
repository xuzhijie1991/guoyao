package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractTaxRateInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractTaxRateInfo()
    {
        this("id");
    }
    protected AbstractTaxRateInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 税率维护 's 款项类型 property 
     */
    public com.kingdee.eas.custom.basedata.MoneyTypeInfo getMoneyType()
    {
        return (com.kingdee.eas.custom.basedata.MoneyTypeInfo)get("moneyType");
    }
    public void setMoneyType(com.kingdee.eas.custom.basedata.MoneyTypeInfo item)
    {
        put("moneyType", item);
    }
    /**
     * Object: 税率维护 's 业务类型 property 
     */
    public com.kingdee.eas.custom.basedata.TenBizTypeInfo getBizType()
    {
        return (com.kingdee.eas.custom.basedata.TenBizTypeInfo)get("bizType");
    }
    public void setBizType(com.kingdee.eas.custom.basedata.TenBizTypeInfo item)
    {
        put("bizType", item);
    }
    /**
     * Object:税率维护's 税率%property 
     */
    public java.math.BigDecimal getTax()
    {
        return getBigDecimal("tax");
    }
    public void setTax(java.math.BigDecimal item)
    {
        setBigDecimal("tax", item);
    }
    /**
     * Object: 税率维护 's 费用类型（弃用） property 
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
     * Object:税率维护's 启用property 
     */
    public boolean isStartUsing()
    {
        return getBoolean("startUsing");
    }
    public void setStartUsing(boolean item)
    {
        setBoolean("startUsing", item);
    }
    /**
     * Object: 税率维护 's 税收分类 property 
     */
    public com.kingdee.eas.tm.im.TaxClassificationCodeInfo getTaxClassificationCode()
    {
        return (com.kingdee.eas.tm.im.TaxClassificationCodeInfo)get("TaxClassificationCode");
    }
    public void setTaxClassificationCode(com.kingdee.eas.tm.im.TaxClassificationCodeInfo item)
    {
        put("TaxClassificationCode", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("BB1F8DA4");
    }
}