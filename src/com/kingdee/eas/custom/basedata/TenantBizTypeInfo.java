package com.kingdee.eas.custom.basedata;

import java.io.Serializable;

public class TenantBizTypeInfo extends AbstractTenantBizTypeInfo implements Serializable 
{
    public TenantBizTypeInfo()
    {
        super();
    }
    protected TenantBizTypeInfo(String pkField)
    {
        super(pkField);
    }
}