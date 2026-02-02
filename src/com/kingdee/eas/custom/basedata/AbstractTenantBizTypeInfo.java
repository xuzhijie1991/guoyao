package com.kingdee.eas.custom.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractTenantBizTypeInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractTenantBizTypeInfo()
    {
        this("id");
    }
    protected AbstractTenantBizTypeInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:租赁业务类型's 增值税率property 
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
     * Object:租赁业务类型's 内部成本率property 
     */
    public java.math.BigDecimal getInnerCostRate()
    {
        return getBigDecimal("innerCostRate");
    }
    public void setInnerCostRate(java.math.BigDecimal item)
    {
        setBigDecimal("innerCostRate", item);
    }
    /**
     * Object:租赁业务类型's 生效日期property 
     */
    public java.util.Date getEffectDate()
    {
        return getDate("effectDate");
    }
    public void setEffectDate(java.util.Date item)
    {
        setDate("effectDate", item);
    }
    /**
     * Object:租赁业务类型's 禁用日期property 
     */
    public java.util.Date getForbidDate()
    {
        return getDate("forbidDate");
    }
    public void setForbidDate(java.util.Date item)
    {
        setDate("forbidDate", item);
    }
    /**
     * Object:租赁业务类型's 已启用property 
     */
    public boolean isIsEffect()
    {
        return getBoolean("isEffect");
    }
    public void setIsEffect(boolean item)
    {
        setBoolean("isEffect", item);
    }
    /**
     * Object: 租赁业务类型 's 审核人 property 
     */
    public com.kingdee.eas.base.ssc.UserInfo getAuditor()
    {
        return (com.kingdee.eas.base.ssc.UserInfo)get("auditor");
    }
    public void setAuditor(com.kingdee.eas.base.ssc.UserInfo item)
    {
        put("auditor", item);
    }
    /**
     * Object:租赁业务类型's 审核日期property 
     */
    public java.util.Date getAuditDate()
    {
        return getDate("auditDate");
    }
    public void setAuditDate(java.util.Date item)
    {
        setDate("auditDate", item);
    }
    /**
     * Object:租赁业务类型's 状态property 
     */
    public com.kingdee.eas.basedata.assistant.BillStateEnum getBizState()
    {
        return com.kingdee.eas.basedata.assistant.BillStateEnum.getEnum(getInt("bizState"));
    }
    public void setBizState(com.kingdee.eas.basedata.assistant.BillStateEnum item)
    {
		if (item != null) {
        setInt("bizState", item.getValue());
		}
    }
    /**
     * Object: 租赁业务类型 's 税收分类 property 
     */
    public com.kingdee.eas.tm.im.TaxClassificationCodeInfo getTaxClass()
    {
        return (com.kingdee.eas.tm.im.TaxClassificationCodeInfo)get("taxClass");
    }
    public void setTaxClass(com.kingdee.eas.tm.im.TaxClassificationCodeInfo item)
    {
        put("taxClass", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("A603327B");
    }
}