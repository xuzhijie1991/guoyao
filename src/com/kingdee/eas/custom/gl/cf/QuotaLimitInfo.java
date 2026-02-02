package com.kingdee.eas.custom.gl.cf;

import java.io.Serializable;

public class QuotaLimitInfo extends AbstractQuotaLimitInfo implements Serializable 
{
    public QuotaLimitInfo()
    {
        super();
    }
    protected QuotaLimitInfo(String pkField)
    {
        super(pkField);
    }
}