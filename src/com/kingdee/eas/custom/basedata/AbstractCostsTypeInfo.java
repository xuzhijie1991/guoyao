package com.kingdee.eas.custom.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractCostsTypeInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractCostsTypeInfo()
    {
        this("id");
    }
    protected AbstractCostsTypeInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:成本类型's 业务类型(弃用)property 
     */
    public com.kingdee.eas.custom.businessbills.businessType getBizType()
    {
        return com.kingdee.eas.custom.businessbills.businessType.getEnum(getString("bizType"));
    }
    public void setBizType(com.kingdee.eas.custom.businessbills.businessType item)
    {
		if (item != null) {
        setString("bizType", item.getValue());
		}
    }
    /**
     * Object:成本类型's 部门property 
     */
    public String getDepartment()
    {
        return getString("department");
    }
    public void setDepartment(String item)
    {
        setString("department", item);
    }
    /**
     * Object:成本类型's 成本率property 
     */
    public java.math.BigDecimal getCostsRate()
    {
        return getBigDecimal("costsRate");
    }
    public void setCostsRate(java.math.BigDecimal item)
    {
        setBigDecimal("costsRate", item);
    }
    /**
     * Object:成本类型's 生效日期property 
     */
    public java.util.Date getActDate()
    {
        return getDate("actDate");
    }
    public void setActDate(java.util.Date item)
    {
        setDate("actDate", item);
    }
    /**
     * Object: 成本类型 's 业务类型 property 
     */
    public com.kingdee.eas.custom.basedata.TenBizTypeInfo getBizTypes()
    {
        return (com.kingdee.eas.custom.basedata.TenBizTypeInfo)get("bizTypes");
    }
    public void setBizTypes(com.kingdee.eas.custom.basedata.TenBizTypeInfo item)
    {
        put("bizTypes", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("91AE3E38");
    }
}