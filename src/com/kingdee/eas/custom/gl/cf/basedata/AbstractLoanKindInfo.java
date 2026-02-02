package com.kingdee.eas.custom.gl.cf.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractLoanKindInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractLoanKindInfo()
    {
        this("id");
    }
    protected AbstractLoanKindInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:借款品种's 是否禁用property 
     */
    public boolean isIsEnable()
    {
        return getBoolean("isEnable");
    }
    public void setIsEnable(boolean item)
    {
        setBoolean("isEnable", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("BD313DAA");
    }
}