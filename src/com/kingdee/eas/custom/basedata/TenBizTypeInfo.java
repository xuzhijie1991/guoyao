package com.kingdee.eas.custom.basedata;

import java.io.Serializable;

public class TenBizTypeInfo extends AbstractTenBizTypeInfo implements Serializable 
{
    public TenBizTypeInfo()
    {
        super();
    }
    protected TenBizTypeInfo(String pkField)
    {
        super(pkField);
    }
}