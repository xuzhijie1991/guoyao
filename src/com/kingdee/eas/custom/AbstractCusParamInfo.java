package com.kingdee.eas.custom;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractCusParamInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractCusParamInfo()
    {
        this("id");
    }
    protected AbstractCusParamInfo(String pkField)
    {
        super(pkField);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("984B6C11");
    }
}