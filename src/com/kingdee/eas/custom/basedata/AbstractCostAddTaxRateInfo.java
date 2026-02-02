package com.kingdee.eas.custom.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractCostAddTaxRateInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractCostAddTaxRateInfo()
    {
        this("id");
    }
    protected AbstractCostAddTaxRateInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 成本增值税率 's 业务类型 property 
     */
    public com.kingdee.eas.custom.basedata.TenBizTypeInfo getTenBizType()
    {
        return (com.kingdee.eas.custom.basedata.TenBizTypeInfo)get("tenBizType");
    }
    public void setTenBizType(com.kingdee.eas.custom.basedata.TenBizTypeInfo item)
    {
        put("tenBizType", item);
    }
    /**
     * Object:成本增值税率's 成本增值税率property 
     */
    public int getCostAddRate()
    {
        return getInt("costAddRate");
    }
    public void setCostAddRate(int item)
    {
        setInt("costAddRate", item);
    }
    /**
     * Object:成本增值税率's 生效日期property 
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
     * Object:成本增值税率's 部门property 
     */
    public String getDepartment()
    {
        return getString("department");
    }
    public void setDepartment(String item)
    {
        setString("department", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("B64DF65F");
    }
}