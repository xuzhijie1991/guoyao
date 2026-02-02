package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;

public class TenantContractInfo extends AbstractTenantContractInfo implements Serializable 
{
    public TenantContractInfo()
    {
        super();
    }
    protected TenantContractInfo(String pkField)
    {
        super(pkField);
    }
}