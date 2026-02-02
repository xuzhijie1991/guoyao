package com.kingdee.eas.custom.budgetmanaement.basicdata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractCostAddRateInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractCostAddRateInfo()
    {
        this("id");
    }
    protected AbstractCostAddRateInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 成本增值税率 's 部门 property 
     */
    public com.kingdee.eas.custom.basedata.DepartmentInfo getDep()
    {
        return (com.kingdee.eas.custom.basedata.DepartmentInfo)get("dep");
    }
    public void setDep(com.kingdee.eas.custom.basedata.DepartmentInfo item)
    {
        put("dep", item);
    }
    /**
     * Object: 成本增值税率 's 业务类型 property 
     */
    public com.kingdee.eas.custom.basedata.BizTypeInfo getTenantBizType()
    {
        return (com.kingdee.eas.custom.basedata.BizTypeInfo)get("tenantBizType");
    }
    public void setTenantBizType(com.kingdee.eas.custom.basedata.BizTypeInfo item)
    {
        put("tenantBizType", item);
    }
    /**
     * Object:成本增值税率's 增值税率property 
     */
    public java.math.BigDecimal getCostAddRateNumber()
    {
        return getBigDecimal("costAddRateNumber");
    }
    public void setCostAddRateNumber(java.math.BigDecimal item)
    {
        setBigDecimal("costAddRateNumber", item);
    }
    /**
     * Object:成本增值税率's 是否启用property 
     */
    public boolean isIsStart()
    {
        return getBoolean("isStart");
    }
    public void setIsStart(boolean item)
    {
        setBoolean("isStart", item);
    }
    /**
     * Object:成本增值税率's 生效日期property 
     */
    public java.util.Date getStartTime()
    {
        return getDate("startTime");
    }
    public void setStartTime(java.util.Date item)
    {
        setDate("startTime", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("F40D22A2");
    }
}