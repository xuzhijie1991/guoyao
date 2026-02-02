package com.kingdee.eas.custom.budgetmanaement.basicdata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractCostTypesInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractCostTypesInfo()
    {
        this("id");
    }
    protected AbstractCostTypesInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 成本类型 's 部门 property 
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
     * Object:成本类型's 成本率property 
     */
    public java.math.BigDecimal getCostRate()
    {
        return getBigDecimal("costRate");
    }
    public void setCostRate(java.math.BigDecimal item)
    {
        setBigDecimal("costRate", item);
    }
    /**
     * Object:成本类型's 是否启用property 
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
     * Object:成本类型's 生效日期property 
     */
    public java.util.Date getStartDate()
    {
        return getDate("startDate");
    }
    public void setStartDate(java.util.Date item)
    {
        setDate("startDate", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("190BE63A");
    }
}