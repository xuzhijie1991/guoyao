package com.kingdee.eas.custom.bizinterface;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractBizInterfaceConfigEntry4FilterInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractBizInterfaceConfigEntry4FilterInfo()
    {
        this("id");
    }
    protected AbstractBizInterfaceConfigEntry4FilterInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 过滤条件 's null property 
     */
    public com.kingdee.eas.custom.bizinterface.BizInterfaceConfigInfo getParent()
    {
        return (com.kingdee.eas.custom.bizinterface.BizInterfaceConfigInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.bizinterface.BizInterfaceConfigInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:过滤条件's 过滤属性property 
     */
    public String getFilterField()
    {
        return getString("filterField");
    }
    public void setFilterField(String item)
    {
        setString("filterField", item);
    }
    /**
     * Object:过滤条件's 过滤值property 
     */
    public String getFilterValue()
    {
        return getString("filterValue");
    }
    public void setFilterValue(String item)
    {
        setString("filterValue", item);
    }
    /**
     * Object:过滤条件's 过滤条件property 
     */
    public com.kingdee.eas.custom.businessbills.FilterConditionEnum getFilterCondition()
    {
        return com.kingdee.eas.custom.businessbills.FilterConditionEnum.getEnum(getString("filterCondition"));
    }
    public void setFilterCondition(com.kingdee.eas.custom.businessbills.FilterConditionEnum item)
    {
		if (item != null) {
        setString("filterCondition", item.getValue());
		}
    }
    /**
     * Object:过滤条件's 过滤条件关联property 
     */
    public com.kingdee.eas.custom.businessbills.FilterRelationEnum getFilterRelation()
    {
        return com.kingdee.eas.custom.businessbills.FilterRelationEnum.getEnum(getString("filterRelation"));
    }
    public void setFilterRelation(com.kingdee.eas.custom.businessbills.FilterRelationEnum item)
    {
		if (item != null) {
        setString("filterRelation", item.getValue());
		}
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("5EF3107F");
    }
}