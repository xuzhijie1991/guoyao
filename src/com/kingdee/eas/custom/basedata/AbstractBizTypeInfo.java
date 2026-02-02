package com.kingdee.eas.custom.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractBizTypeInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractBizTypeInfo()
    {
        this("id");
    }
    protected AbstractBizTypeInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 业务类型 's 金蝶业务类型 property 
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
     * Object:业务类型's 编码property 
     */
    public String getEasNumber()
    {
        return getString("easNumber");
    }
    public void setEasNumber(String item)
    {
        setString("easNumber", item);
    }
    /**
     * Object:业务类型's 名称property 
     */
    public String getEasName()
    {
        return getString("easName");
    }
    public void setEasName(String item)
    {
        setString("easName", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("C2244885");
    }
}