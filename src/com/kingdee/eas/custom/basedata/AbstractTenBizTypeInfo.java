package com.kingdee.eas.custom.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractTenBizTypeInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractTenBizTypeInfo()
    {
        this("id");
    }
    protected AbstractTenBizTypeInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 业务类型 's 税收分类 property 
     */
    public com.kingdee.eas.tm.im.TaxClassificationCodeInfo getTaxClass()
    {
        return (com.kingdee.eas.tm.im.TaxClassificationCodeInfo)get("taxClass");
    }
    public void setTaxClass(com.kingdee.eas.tm.im.TaxClassificationCodeInfo item)
    {
        put("taxClass", item);
    }
    /**
     * Object:业务类型's 增值税率property 
     */
    public java.math.BigDecimal getTaxRate()
    {
        return getBigDecimal("taxRate");
    }
    public void setTaxRate(java.math.BigDecimal item)
    {
        setBigDecimal("taxRate", item);
    }
    /**
     * Object:业务类型's 租赁系统名称：property 
     */
    public String getEleasingName()
    {
        return getString("eleasingName");
    }
    public void setEleasingName(String item)
    {
        setString("eleasingName", item);
    }
    /**
     * Object: 业务类型 's 金蝶业务类型 property 
     */
    public com.kingdee.eas.custom.basedata.BizTypeInfo getBizType()
    {
        return (com.kingdee.eas.custom.basedata.BizTypeInfo)get("bizType");
    }
    public void setBizType(com.kingdee.eas.custom.basedata.BizTypeInfo item)
    {
        put("bizType", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("A6E69B78");
    }
}