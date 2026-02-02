package com.kingdee.eas.custom.gl.dei.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractParamsConfigInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractParamsConfigInfo()
    {
        this("id");
    }
    protected AbstractParamsConfigInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:参数配置's 是否禁用property 
     */
    public boolean isDisable()
    {
        return getBoolean("disable");
    }
    public void setDisable(boolean item)
    {
        setBoolean("disable", item);
    }
    /**
     * Object:参数配置's JSONproperty 
     */
    public String getJson()
    {
        return getString("json");
    }
    public void setJson(String item)
    {
        setString("json", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("F8F32911");
    }
}